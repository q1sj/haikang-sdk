package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.config.BaseDeviceConfig;
import com.xsy.device.haikang.config.*;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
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
    private final List<HaiKangBaseService> haiKangBaseServices;

    public HaiKangServiceContext(HaiKangPeopleService haiKangPeopleService, HaiKangCarService haiKangCarService, List<HaiKangBaseService> haiKangBaseServices) {
        this.haiKangPeopleService = haiKangPeopleService != null ? haiKangPeopleService : new SimpleHaiKangPeopleServiceImpl();
        this.haiKangCarService = haiKangCarService != null ? haiKangCarService : new SimpleHaiKangCarServiceImpl();
        this.haiKangBaseServices = haiKangBaseServices != null ? haiKangBaseServices : Collections.emptyList();
    }

    public static Set<BaseDeviceConfig> getConfigs() {
        HashSet<BaseDeviceConfig> configs = new HashSet<>();
        configs.addAll(HaiKangPeopleDeviceConfigs.STATIC_MAP.values());
        configs.addAll(HaiKangCarDeviceConfigs.STATIC_MAP.values());
        configs.addAll(HaiKangCommonDeviceConfigs.STATIC_MAP.values());
        return configs;
    }

    public static BaseDeviceConfig getDeviceConfig(int userId) {
        HaiKangPeopleDeviceConfig peopleDeviceConfig = HaiKangPeopleDeviceConfigs.get(userId);
        if (peopleDeviceConfig != null) {
            return peopleDeviceConfig;
        }
        HaiKangCarDeviceConfig carDeviceConfig = HaiKangCarDeviceConfigs.get(userId);
        if (carDeviceConfig != null) {
            return carDeviceConfig;
        }
        return HaiKangCommonDeviceConfigs.get(userId);
    }

    /**
     * 根据config的子类调用对应的service login方法
     *
     * @param config
     */
    public void login(BaseDeviceConfig config) {
        if (config instanceof HaiKangPeopleDeviceConfig) {
            haiKangPeopleService.login((HaiKangPeopleDeviceConfig) config);
        } else if (config instanceof HaiKangCarDeviceConfig) {
            haiKangCarService.login((HaiKangCarDeviceConfig) config);
        } else if (!haiKangBaseServices.isEmpty()) {
            haiKangBaseServices.get(0).login((HaiKangBaseDeviceConfig) config);
        }
    }

    public void logout(BaseDeviceConfig config) {
        if (config instanceof HaiKangPeopleDeviceConfig) {
            haiKangPeopleService.logout((HaiKangPeopleDeviceConfig) config);
        } else if (config instanceof HaiKangCarDeviceConfig) {
            haiKangCarService.logout((HaiKangCarDeviceConfig) config);
        } else if (!haiKangBaseServices.isEmpty()){
            haiKangBaseServices.get(0).logout((HaiKangBaseDeviceConfig) config);
        }
    }


    /**
     * 根据lCommand找到具体实现类,再调用对应的invoke方法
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
        switch (lCommand) {
            case HCNetSDK.COMM_ITS_PLATE_RESULT:
                return haiKangCarService.invoke(lCommand, pAlarmer, pAlarmInfo, dwBufLen, pUser);
            case HCNetSDK.COMM_ALARM_PDC:
                return haiKangPeopleService.invoke(lCommand, pAlarmer, pAlarmInfo, dwBufLen, pUser);
            default:
                for (HaiKangBaseService haiKangBaseService : haiKangBaseServices) {
                    if (haiKangBaseService.supportedCommands().contains(lCommand)) {
                        return haiKangBaseService.invoke(lCommand, pAlarmer, pAlarmInfo, dwBufLen, pUser);
                    }
                }
                log.warn("lCommand:{} 未实现", lCommand);
                return false;
        }
    }
}
