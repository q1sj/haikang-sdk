package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.DeviceException;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.config.Direction;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfigs;
import com.xsy.device.haikang.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.haikang.config.HaiKangPeopleDeviceConfigs;
import com.xsy.device.haikang.enums.HaiKangErrorCodeEnum;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.sdk.lib.Module;
import lombok.extern.slf4j.Slf4j;

/**
 * 海康客流相机对接
 *
 * @author Q1sj
 * @date 2022.7.12 17:03
 */
@Slf4j
public abstract class HaiKangPeopleService implements DeviceConfigService<HaiKangPeopleDeviceConfig>, HCNetSDK.FMSGCallBack_V31 {
    /**
     * 处理统计数据
     * {@link #invoke(int, HCNetSDK.NET_DVR_ALARMER, Pointer, int, Pointer)}解析完数据回调此方法
     *
     * @param config
     * @param in     统计时间的段内总进人数
     * @param out    统计时间的段内总出人数
     */
    public abstract void handle(HaiKangPeopleDeviceConfig config, int in, int out);

    /**
     * 处理单帧数据
     * {@link #invoke(int, HCNetSDK.NET_DVR_ALARMER, Pointer, int, Pointer)}解析完数据回调此方法
     *
     * @param config
     * @param in     历史总进人数
     * @param out    历史总出人数
     */
    public abstract void handleSingleFrame(HaiKangPeopleDeviceConfig config, int in, int out);

    @Override
    public Class<HaiKangPeopleDeviceConfig> getConfigClass() {
        return HaiKangPeopleDeviceConfig.class;
    }

    @Override
    public void login(HaiKangPeopleDeviceConfig config) throws DeviceException {
        if (DeviceTypeEnum.people != config.getType()) {
            throw new DeviceException("设备类型不匹配");
        }
        // 如果配置缓存中存在,且登录句柄不为空的 说明之前已经登录 需要退出旧设备
        HaiKangPeopleDeviceConfig oldConfig = HaiKangPeopleDeviceConfigs.get(config.getIp(), config.getPort());
        if (oldConfig != null && oldConfig.getUserId() != null) {
            log.warn("{}:{} 已登录,重新登陆", config.getIp(), config.getPort());
            logout(config);
        }
        log.debug("login:{}", config);
        HaiKangPeopleDeviceConfigs.add(config);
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
        if (armedHandle >= 0) {
            config.setArmedHandle(armedHandle);
        } else {
            int code = HCNetSDK.INSTANCE.NET_DVR_GetLastError();
            HaiKangErrorCodeEnum errorCodeEnum = HaiKangErrorCodeEnum.getByCode(code);
            throw new DeviceException(ip + ":" + port + "布防失败 error:" + code + " " + errorCodeEnum.desc);
        }
        config.setOnline(true);
    }

    @Override
    public void logout(HaiKangPeopleDeviceConfig config) throws DeviceException {
        String ip = config.getIp();
        Integer port = config.getPort();
        config = HaiKangPeopleDeviceConfigs.get(ip, port);
        if (config == null) {
            throw new DeviceException(ip + ":" + port + "不存在");
        }
        // 撤防
        Integer armedHandle = config.getArmedHandle();
        if (armedHandle == null) {
            log.warn("{}:{}已撤防", ip, port);
        } else {
            // 撤防
            boolean closeArmed = Module.closeArmed(armedHandle);
            if (closeArmed) {
                log.info("{}:{} 撤防成功", ip, port);
                config.setArmedHandle(null);
            } else {
                throw new DeviceException(ip + ":" + port + "撤防失败");
            }
        }
        // 登出
        Integer userId = config.getUserId();
        if (userId == null || userId == Module.REGISTER_FAIL_USER_ID) {
            log.warn("{}:{} 已登出", ip, port);
        } else {
            boolean logout = Module.logout(userId);
            if (logout) {
                log.info("{}:{} 登出成功", ip, port);
                config.setUserId(null);
            } else {
                throw new DeviceException(ip + ":" + port + "登出失败");
            }
        }
        HaiKangPeopleDeviceConfigs.remove(config);
    }

    /**
     * 海康设备回调
     *
     * @param lCommand   返回值
     * @param pAlarmer   报警类型
     * @param pAlarmInfo 事件信息缓存
     * @param dwBufLen   图片缓存
     * @param pUser      用户数据
     * @return
     */
    @Override
    public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
        //判断，只处理客流量统计报警上传信息
        if (lCommand != HCNetSDK.COMM_ALARM_PDC) {
            log.warn("lCommand:{} 不是客流量数据", lCommand);
            return false;
        }
        // 根据userId获取设备信息
        int userId = pAlarmer.lUserID;
        HaiKangPeopleDeviceConfig deviceConfig = HaiKangPeopleDeviceConfigs.get(userId);
        if (deviceConfig == null) {
            log.warn("userId:{} 未获取到设备配置信息", pAlarmer.lUserID);
            return true;
        }
        String ip = deviceConfig.getIp();
        Integer port = deviceConfig.getPort();
        Direction direction = deviceConfig.getDirection();
        String deviceLocation = deviceConfig.getPosition();
        //通道录像参数配置
        HCNetSDK.NET_DVR_PDC_ALRAM_INFO msg = new HCNetSDK.NET_DVR_PDC_ALRAM_INFO();
        msg.write();
        Pointer pItsPlateInfo = msg.getPointer();
        pItsPlateInfo.write(0, pAlarmInfo.getByteArray(0, msg.size()), 0, msg.size());
        msg.read();
        //报警类型
        HCNetSDK.NET_DVR_PDC_ALRAM_INFO strPDCResult = new HCNetSDK.NET_DVR_PDC_ALRAM_INFO();
        strPDCResult.write();
        Pointer pPDCInfo = strPDCResult.getPointer();
        pPDCInfo.write(0, pAlarmInfo.getByteArray(0, strPDCResult.size()), 0, strPDCResult.size());
        strPDCResult.read();
        //单帧统计结果
        if (strPDCResult.byMode == 0) {
            strPDCResult.uStatModeParam.setType(HCNetSDK.NET_DVR_STATFRAME.class);
            log.info("单帧统计结果,userId:{} {}:{} {} {} 进:{},出:{}, byMode:{}, dwRelativeTime:{}, dwAbsTime:{}",
                    userId, ip, port, direction, deviceLocation,
                    strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum, strPDCResult.byMode, strPDCResult.uStatModeParam.struStatFrame.dwRelativeTime, strPDCResult.uStatModeParam.struStatFrame.dwAbsTime);
            this.handleSingleFrame(deviceConfig, strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum);
        } else if (strPDCResult.byMode == 1) {
            //最小时间段统计结果
            strPDCResult.uStatModeParam.setType(HCNetSDK.NET_DVR_STATTIME.class);
            //开始时间
            String strtmStart = String.format("%d-%d-%d %d:%d:%d",
                    strPDCResult.uStatModeParam.struStatTime.tmStart.dwYear,
                    strPDCResult.uStatModeParam.struStatTime.tmStart.dwMonth,
                    strPDCResult.uStatModeParam.struStatTime.tmStart.dwDay,
                    strPDCResult.uStatModeParam.struStatTime.tmStart.dwHour,
                    strPDCResult.uStatModeParam.struStatTime.tmStart.dwMinute,
                    strPDCResult.uStatModeParam.struStatTime.tmStart.dwSecond
            );
            //结束时间
            String strtmEnd = String.format("%d-%d-%d %d:%d:%d",
                    strPDCResult.uStatModeParam.struStatTime.tmEnd.dwYear,
                    strPDCResult.uStatModeParam.struStatTime.tmEnd.dwMonth,
                    strPDCResult.uStatModeParam.struStatTime.tmEnd.dwDay,
                    strPDCResult.uStatModeParam.struStatTime.tmEnd.dwHour,
                    strPDCResult.uStatModeParam.struStatTime.tmEnd.dwMinute,
                    strPDCResult.uStatModeParam.struStatTime.tmEnd.dwSecond
            );
            log.info("最小时间段统计结果 userId:{} {}:{} {} {},进:{},出:{},byMode:{},统计时间{}至{}",
                    userId, ip, port, direction, deviceLocation,
                    strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum, strPDCResult.byMode,
                    strtmStart, strtmEnd);
            // 推送
            this.handle(deviceConfig, strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum);
        }

        return true;
    }
}
