package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.DeviceException;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfigs;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import com.xsy.device.haikang.enums.*;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.sdk.lib.Module;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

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
     * @return 图片存储信息 可以是path,url,base64,fileId,根据业务自定义
     */
    public abstract String savePic(HaiKangCarDeviceConfig config, CarInfo carInfo, byte[] picBytes);

    /**
     * 保存车牌小图
     *
     * @param config
     * @param carInfo
     * @param picBytes
     * @return
     */
    public abstract String saveLicensePlatePic(HaiKangCarDeviceConfig config, CarInfo carInfo, byte[] picBytes);

    @Override
    public Class<HaiKangCarDeviceConfig> getConfigClass() {
        return HaiKangCarDeviceConfig.class;
    }

    @Override
    public void login(HaiKangCarDeviceConfig config) throws DeviceException {
        log.info("海康卡口登录:{}", config);
        if (DeviceTypeEnum.car != config.getType()) {
            throw new DeviceException("设备类型不匹配");
        }
        // 如果配置缓存中存在,且登录句柄不为空的 说明之前已经登录 需要退出旧设备
        HaiKangCarDeviceConfig oldConfig = HaiKangCarDeviceConfigs.get(config.getIp(), config.getPort());
        if (oldConfig != null && oldConfig.getUserId() != null) {
            log.warn("{}:{} 已登录,重新登陆", config.getIp(), config.getPort());
            logout(config);
        }
        HaiKangCarDeviceConfigs.add(config);
        // 注册
        String ip = config.getIp();
        Integer port = config.getPort();
        int userId = Module.register(ip, config.getUsername(), config.getPassword(), port.shortValue());
        config.setUserId(userId);
        if (userId == Module.REGISTER_FAIL_USER_ID) {
            int code = HCNetSDK.INSTANCE.NET_DVR_GetLastError();
            HaiKangErrorCodeEnum errorCodeEnum = HaiKangErrorCodeEnum.getByCode(code);
            throw new DeviceException(ip + ":" + port + "注册失败 error:" + code + " " + errorCodeEnum.desc);
        }
        // 布防
        int armedHandle = Module.setArmed(userId);
        config.setArmedHandle(armedHandle);
        config.setOnline(true);
    }

    @Override
    public void logout(HaiKangCarDeviceConfig config) throws DeviceException {
        log.info("海康卡口登出:{}", config);
        String ip = config.getIp();
        Integer port = config.getPort();
        config = HaiKangCarDeviceConfigs.get(ip, port);
        if (config == null) {
            log.warn("登出时:{}:{}配置不存在", ip, port);
            return;
        }
        // 撤防
        Module.closeArmed(config.getArmedHandle());
        config.setArmedHandle(null);
        // 登出
        Module.logout(config.getUserId());
        config.setUserId(null);
        HaiKangCarDeviceConfigs.remove(config);
    }

    @Override
    public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
        if (lCommand != HCNetSDK.COMM_ITS_PLATE_RESULT) {
            log.warn("lCommand:{}不是卡口事件", lCommand);
            return false;
        }
        HaiKangCarDeviceConfig haiKangCarDeviceConfig = HaiKangCarDeviceConfigs.get(pAlarmer.lUserID);
        if (haiKangCarDeviceConfig == null) {
            log.warn("userId:{} 未获取到设备配置信息", pAlarmer.lUserID);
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
        int vehicleType = msg.byVehicleType;
        carInfo.setCarType(HaiKangCarTypeEnum.getByCode(vehicleType));
        // 车牌颜色
        int byColor = msg.struPlateInfo.byColor;
        carInfo.setCarNoColor(HaiKangCarNoColorEnum.getByCode(byColor));
        // 车辆品牌
        carInfo.setCarBrand(HaiKangCarBrandEnum.getByCode(msg.struVehicleInfo.wVehicleLogoRecog));
        // 车身颜色
        carInfo.setCarColor(HaiKangCarColorEnum.getByCode(msg.struVehicleInfo.byColor));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            carInfo.setRecordTime(sdf.parse(msg.struSnapFirstPicTime.toString()));
        } catch (ParseException e) {
            log.error(e.getMessage(), e);
        }
        // 图片
        if (msg.dwPicNum > 0) {
            log.info("{} picNum:{}", carInfo.getCarNo(), msg.dwPicNum);
            for (HCNetSDK.NET_ITS_PICTURE_INFO picInfo : msg.struPicInfo) {
                if (picInfo == null || picInfo.dwDataLen <= 0 || picInfo.pBuffer == null) {
                    continue;
                }
                // 场景图
                if (picInfo.byType == 1 && carInfo.getPic() == null) {
                    byte[] picBytes = getPicBytes(picInfo);
                    // 车牌在图片中的位置
                    HCNetSDK.NET_VCA_RECT struPlateRecgRect = msg.struPicInfo[0].struPlateRecgRect;
                    if (struPlateRecgRect != null) {
                        LicensePlatePosition licensePlatePosition = new LicensePlatePosition((int) struPlateRecgRect.fX, (int) struPlateRecgRect.fY,
                                (int) struPlateRecgRect.fWidth, (int) struPlateRecgRect.fHeight);
                        carInfo.setLicensePlatePosition(licensePlatePosition);
                    }
                    String pic = this.savePic(haiKangCarDeviceConfig, carInfo, picBytes);
                    carInfo.setPic(pic);
                    continue;
                }
                // 车牌小图
                if (picInfo.byType == 0 && carInfo.getLicensePlatePic() == null) {
                    byte[] picBytes = getPicBytes(picInfo);
                    String pic = this.saveLicensePlatePic(haiKangCarDeviceConfig, carInfo, picBytes);
                    carInfo.setLicensePlatePic(pic);
                }
            }
        }
        this.handle(haiKangCarDeviceConfig, carInfo);
        return true;
    }

    private static byte[] getPicBytes(HCNetSDK.NET_ITS_PICTURE_INFO picInfo) {
        long offset = 0;
        ByteBuffer buffers = picInfo.pBuffer.getByteBuffer(offset, picInfo.dwDataLen);
        byte[] picBytes = new byte[picInfo.dwDataLen];
        buffers.rewind();
        buffers.get(picBytes);
        return picBytes;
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
        private HaiKangCarNoColorEnum carNoColor;
        /**
         * 车辆类型
         */
        private HaiKangCarTypeEnum carType;
        /**
         * 车辆品牌
         */
        private HaiKangCarBrandEnum carBrand;
        /**
         * 车身颜色
         */
        private HaiKangCarColorEnum carColor;
        /**
         * 记录时间
         */
        private Date recordTime;
        /**
         * 图片信息
         * {@link HaiKangCarService#savePic(HaiKangCarDeviceConfig, CarInfo, byte[])}方法的返回值
         */
        private String pic;
        /**
         * 车牌在图片中的位置
         */
        private LicensePlatePosition licensePlatePosition;
        /**
         * 车牌小图
         * {@link HaiKangCarService#saveLicensePlatePic(HaiKangCarDeviceConfig, CarInfo, byte[])}方法返回值}
         */
        private String licensePlatePic;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    protected static class LicensePlatePosition {
        /**
         * 边界框左上角点的 X 轴坐标
         */
        private Integer x;
        /**
         * 边界框左上角点的 Y 轴坐标
         */
        private Integer y;
        /**
         * 边界框的宽度
         */
        private Integer width;
        /**
         * 边界框的高度
         */
        private Integer height;
    }
}
