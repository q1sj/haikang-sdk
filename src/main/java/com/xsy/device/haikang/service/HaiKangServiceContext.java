package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.config.BaseDeviceDockingConfig;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.haikang.config.CarDeviceConfigs;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import com.xsy.device.haikang.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.haikang.config.PeopleDeviceConfigs;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import lombok.extern.slf4j.Slf4j;

import java.util.HashSet;
import java.util.Set;

/**
 * 海康对接service统一调用工具
 *
 * @author Q1sj
 * @date 2022.7.15 9:54
 */
@Slf4j
public class HaiKangServiceContext implements HCNetSDK.FMSGCallBack_V31 {
    private final HaiKangPeopleService haiKangPeopleService;
    private final HaiKangCarService haiKangCarService;

    public HaiKangServiceContext(HaiKangPeopleService haiKangPeopleService, HaiKangCarService haiKangCarService) {
        this.haiKangPeopleService = haiKangPeopleService != null ? haiKangPeopleService : new SimpleHaiKangPeopleServiceImpl();
        this.haiKangCarService = haiKangCarService != null ? haiKangCarService : new SimpleHaiKangCarServiceImpl();
    }

    public static Set<BaseDeviceDockingConfig> getConfigs() {
        HashSet<BaseDeviceDockingConfig> configs = new HashSet<>();
        configs.addAll(PeopleDeviceConfigs.staticSet);
        configs.addAll(CarDeviceConfigs.staticSet);
        return configs;
    }

    public static BaseDeviceDockingConfig getDeviceConfig(int userId) {
        HaiKangPeopleDeviceConfig peopleDeviceConfig = PeopleDeviceConfigs.get(userId);
        if (peopleDeviceConfig != null) {
            return peopleDeviceConfig;
        }
        return CarDeviceConfigs.get(userId);
    }

    /**
     * 根据config的子类调用对应的service login方法
     *
     * @param config
     */
    public void login(BaseDeviceDockingConfig config) {
        if (config instanceof HaiKangPeopleDeviceConfig) {
            haiKangPeopleService.login((HaiKangPeopleDeviceConfig) config);
            return;
        }
        if (config instanceof HaiKangCarDeviceConfig) {
            haiKangCarService.login((HaiKangCarDeviceConfig) config);
        }
    }

    public void logout(BaseDeviceDockingConfig config) {
        if (config instanceof HaiKangPeopleDeviceConfig) {
            haiKangPeopleService.logout((HaiKangPeopleDeviceConfig) config);
            return;
        }
        if (config instanceof HaiKangCarDeviceConfig) {
            haiKangCarService.logout((HaiKangCarDeviceConfig) config);
        }
    }


    /**
     * 根据userId找到设备类型,再调用对应的invoke方法
     *
     * @param lCommand
     * @param pAlarmer
     * @param pAlarmInfo
     * @param dwBufLen
     * @param pUser
     * @return
     */
    @Override
    public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
        int userId = pAlarmer.lUserID;
        BaseDeviceDockingConfig deviceConfig = getDeviceConfig(userId);
        DeviceTypeEnum type = deviceConfig.getType();
        switch (type) {
            case car:
                return haiKangCarService.invoke(lCommand, pAlarmer, pAlarmInfo, dwBufLen, pUser);
            case people:
                return haiKangPeopleService.invoke(lCommand, pAlarmer, pAlarmInfo, dwBufLen, pUser);
            case toilet:
            default:
                log.warn("lUserID:{}未找到设配配置", userId);
                return false;
        }
    }
}
