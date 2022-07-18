package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.DeviceException;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.haikang.config.CarDeviceConfigs;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import com.xsy.device.haikang.enums.VehicleBrandEnum;
import com.xsy.device.haikang.enums.VehicleColorEnum;
import com.xsy.device.haikang.enums.VehicleTypeEnum;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.sdk.lib.Module;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/**
 * 海康卡口对接
 *
 * @author Q1sj
 * @date 2022.7.15 8:46
 */
@Slf4j
public abstract class HaiKangCarService implements DeviceConfigService<HaiKangCarDeviceConfig>, HCNetSDK.FMSGCallBack_V31 {
    /**
     * sdk回调{@link #invoke(int, HCNetSDK.NET_DVR_ALARMER, Pointer, int, Pointer)}封装成carInfo对象传入本方法,根据自身业务执行具体逻辑
     *
     * @param config  卡口设备配置信息
     * @param carInfo 卡口抓拍车辆信息
     */
    public abstract void handle(HaiKangCarDeviceConfig config, CarInfo carInfo);

    /**
     * 保存图片
     *
     * @param config   卡口设备配置信息
     * @param carInfo  卡口抓拍车辆信息
     * @param picBytes 图片字节流 本地存储代码参考{@link SimpleHaiKangCarServiceImpl#savePic(HaiKangCarDeviceConfig, CarInfo, byte[])}
     * @return 图片存储信息 可以是path,url,fileId,只要是能够找到对应图片即可
     */
    public abstract String savePic(HaiKangCarDeviceConfig config, CarInfo carInfo, byte[] picBytes);

    @Override
    public Class<HaiKangCarDeviceConfig> getConfigClass() {
        return HaiKangCarDeviceConfig.class;
    }

    @Override
    public void login(HaiKangCarDeviceConfig config) throws DeviceException {
        if (DeviceTypeEnum.car != config.getType()) {
            throw new DeviceException("设备类型不匹配");
        }
        log.debug("login:{}", config);
        // 注册
        String ip = config.getIp();
        Integer port = config.getPort();
        int userId = Module.register(ip, config.getUsername(), config.getPassword(), port.shortValue());
        config.setUserId(userId);
        if (userId == Module.REGISTER_FAIL_USER_ID) {
            throw new DeviceException(ip + ":" + port + "注册失败");
        }
        // 布防
        int armedHandle = Module.setArmed(userId);
        if (armedHandle >= 0) {
            config.setArmedHandle(armedHandle);
        } else {
            throw new DeviceException(ip + ":" + port + "布防失败");
        }
        config.setOnline(true);
        CarDeviceConfigs.staticSet.add(config);
    }

    @Override
    public void logout(HaiKangCarDeviceConfig config) throws DeviceException {
        String ip = config.getIp();
        Integer port = config.getPort();
        HaiKangCarDeviceConfig deviceConfig = CarDeviceConfigs.get(ip, port);
        if (deviceConfig == null) {
            throw new DeviceException(ip + ":" + port + "不存在");
        }
        // 撤防
        boolean closeArmed = Module.closeArmed(deviceConfig.getArmedHandle());
        if (closeArmed) {
            log.info("{}:{} 撤防成功", ip, port);
        } else {
            throw new DeviceException(ip + ":" + port + "撤防失败");
        }
        // 登出
        boolean logout = Module.logout(deviceConfig.getUserId());
        if (logout) {
            log.info("{}:{} 登出成功", ip, port);
        } else {
            throw new DeviceException(ip + ":" + port + "登出失败");
        }
        CarDeviceConfigs.staticSet.remove(deviceConfig);
    }

    @Override
    public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
        if (lCommand != HCNetSDK.COMM_ITS_PLATE_RESULT) {
            log.warn("lCommand:{}不是卡口事件", lCommand);
        }
        HaiKangCarDeviceConfig haiKangCarDeviceConfig = CarDeviceConfigs.get(pAlarmer.lUserID);
        if (haiKangCarDeviceConfig == null) {
            log.warn("userId:{} 为获取到设备配置信息", pAlarmer.lUserID);
            return true;
        }

        HCNetSDK.NET_ITS_PLATE_RESULT msg = new HCNetSDK.NET_ITS_PLATE_RESULT();

        // 设备ip
        String ip = new String(pAlarmer.sDeviceIP).replaceAll("\\s*", "");

        msg.write();
        Pointer pItsPlateInfo = msg.getPointer();
        pItsPlateInfo.write(0, pAlarmInfo.getByteArray(0, msg.size()), 0, msg.size());
        msg.read();

        CarInfo carInfo = new CarInfo();
        String gbk = null;
        try {
            gbk = new String(msg.struPlateInfo.sLicense, "GBK").replaceAll("\u0000", "");
            if (gbk.contains("无")) {
                carInfo.setCarNo(gbk);
            } else {
                carInfo.setCarNo(gbk.substring(1, gbk.length()));
            }
        } catch (UnsupportedEncodingException e) {
            log.error(e.getMessage(), e);
        }
        // 车辆类型
        Map<Integer, String> typeMap = VehicleTypeEnum.toMap();
        int vehicleType = msg.byVehicleType;
        switch (vehicleType) {
            case 1:
            case 3:
            case 4:
            case 9:
            case 13:
            case 14:
            case 23:
            case 24:
            case 25:
                carInfo.setCarType("01");
                break;
            case 10:
            case 26:
                carInfo.setCarType("02");
                break;
            case 2:
            case 5:
                carInfo.setCarType("03");
                break;
            default:
                carInfo.setCarType("04");
                carInfo.setOtherCarType(typeMap.get(vehicleType) == null ? "未知" : typeMap.get(vehicleType));
                break;
        }
        // 车牌颜色
        int byColor = msg.struPlateInfo.byColor;
        switch (byColor) {
            case 0:
                carInfo.setCarNoColor("01");
                break;
            case 1:
                carInfo.setCarNoColor("03");
                break;
            case 2:
                carInfo.setCarNoColor("02");
                break;
            case 3:
                carInfo.setCarNoColor("04");
                break;
            case 4:
                carInfo.setCarNoColor("05");
                break;
            default:
                carInfo.setCarNoColor("06");
                break;
        }
        // 车辆品牌
        Map<Integer, String> carTypeMap = VehicleBrandEnum.toMap();
        carInfo.setCarBrand(carTypeMap.get((int) msg.struVehicleInfo.wVehicleLogoRecog) == null ? "" : carTypeMap.get((int) msg.struVehicleInfo.byVehicleLogoRecog));
        // 车身颜色
        Map<Integer, String> colorMap = VehicleColorEnum.toMap();
        carInfo.setCarColor(colorMap.get((int) msg.struVehicleInfo.byColor) == null ? "" : colorMap.get((int) msg.struVehicleInfo.byColor));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            carInfo.setRecordTime(sdf.parse(msg.struSnapFirstPicTime.toString()));
        } catch (ParseException e) {
            log.error(e.getMessage(), e);
        }
        // 图片
        if (msg.dwPicNum > 0 && msg.struPicInfo[0].dwDataLen > 0) {
            long offset = 0;
            ByteBuffer buffers = msg.struPicInfo[0].pBuffer.getByteBuffer(offset, msg.struPicInfo[0].dwDataLen);
            byte[] picBytes = new byte[msg.struPicInfo[0].dwDataLen];
            buffers.rewind();
            buffers.get(picBytes);

            String pic = this.savePic(haiKangCarDeviceConfig, carInfo, picBytes);
            carInfo.setPic(pic);
        }
        this.handle(haiKangCarDeviceConfig, carInfo);
        return true;
    }

    @Data
    protected static class CarInfo {
        /**
         * 车牌号
         */
        private String carNo;
        /**
         * 车牌颜色
         */
        private String carNoColor;
        /**
         * 车辆类型
         */
        private String carType;
        private String otherCarType;
        /**
         * 车辆品牌
         */
        private String carBrand;
        /**
         * 车身颜色
         */
        private String carColor;
        /**
         * 记录时间
         */
        private Date recordTime;
        /**
         * 图片信息
         * {@link HaiKangCarService#savePic(HaiKangCarDeviceConfig, CarInfo, byte[])}方法的返回值
         */
        private String pic;
    }
}
