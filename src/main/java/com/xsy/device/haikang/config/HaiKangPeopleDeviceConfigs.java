package com.xsy.device.haikang.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * @author Q1sj
 */
@Data
@Component
@ConfigurationProperties(prefix = "device-configs.haikang.people", ignoreInvalidFields = true)
public class HaiKangPeopleDeviceConfigs {
    private Set<HaiKangPeopleDeviceConfig> set;
    public static Set<HaiKangPeopleDeviceConfig> staticSet;

    @PostConstruct
    public void init() {
        if (set == null) {
            set = new CopyOnWriteArraySet<>();
        } else {
            set = new CopyOnWriteArraySet<>(set);
        }
        staticSet = set;
    }

    public static HaiKangPeopleDeviceConfig get(int userId) {
        for (HaiKangPeopleDeviceConfig deviceConfig : staticSet) {
            if (Objects.equals(deviceConfig.getUserId(), userId)) {
                return deviceConfig;
            }
        }
        return null;
    }

    public static HaiKangPeopleDeviceConfig get(String ip, Integer port) {
        for (HaiKangPeopleDeviceConfig config : staticSet) {
            if (config.getIp().equals(ip) && config.getPort().equals(port)) {
                return config;
            }
        }
        return null;
    }
}
