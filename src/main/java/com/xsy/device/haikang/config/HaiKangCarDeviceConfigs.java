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
@ConfigurationProperties(prefix = "device-configs.haikang.car", ignoreInvalidFields = true)
public class HaiKangCarDeviceConfigs {
    private Set<HaiKangCarDeviceConfig> set;
    public static Set<HaiKangCarDeviceConfig> staticSet;

    @PostConstruct
    public void init() {
        if (set == null) {
            set = new CopyOnWriteArraySet<>();
        } else {
            set = new CopyOnWriteArraySet<>(set);
        }
        staticSet = set;
    }

    public static HaiKangCarDeviceConfig get(int userId) {
        for (HaiKangCarDeviceConfig deviceConfig : staticSet) {
            if (Objects.equals(deviceConfig.getUserId(), userId)) {
                return deviceConfig;
            }
        }
        return null;
    }

    public static HaiKangCarDeviceConfig get(String ip, Integer port) {
        for (HaiKangCarDeviceConfig config : staticSet) {
            if (config.getIp().equals(ip) && config.getPort().equals(port)) {
                return config;
            }
        }
        return null;
    }
}
