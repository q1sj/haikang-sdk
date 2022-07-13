package com.xsy.device.haikang.people.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * @author Q1sj
 */
@Data
@Component
@ConfigurationProperties(prefix = "device-configs", ignoreInvalidFields = true)
public class DeviceConfigs {
    private List<HaiKangPeopleDeviceConfig> list;
    public static List<HaiKangPeopleDeviceConfig> staticList;

    @PostConstruct
    public void init() {
        if (list == null) {
            list = new CopyOnWriteArrayList<>();
        }
        staticList = list;
    }

    public static HaiKangPeopleDeviceConfig get(int userId) {
        for (HaiKangPeopleDeviceConfig deviceConfig : staticList) {
            if (Objects.equals(deviceConfig.getUserId(), userId)) {
                return deviceConfig;
            }
        }
        return null;
    }

    public static HaiKangPeopleDeviceConfig get(String ip, Integer port) {
        for (HaiKangPeopleDeviceConfig config : staticList) {
            if (config.getIp().equals(ip) && config.getPort().equals(port)) {
                return config;
            }
        }
        return null;
    }
}
