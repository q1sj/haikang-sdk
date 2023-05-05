package com.xsy.device.haikang.config;

import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/**
 * @author Q1sj
 */
@Setter
@Component
@ConfigurationProperties(prefix = "device-configs.haikang.car", ignoreInvalidFields = true)
public class HaiKangCarDeviceConfigs {
    private Set<HaiKangCarDeviceConfig> set;
    public static final Map<String, HaiKangCarDeviceConfig> STATIC_MAP = new ConcurrentHashMap<>();

    public Set<HaiKangCarDeviceConfig> getSet() {
        return set;
    }

    @PostConstruct
    public void init() {
        if (set == null) {
            set = new CopyOnWriteArraySet<>();
        } else {
            set = new CopyOnWriteArraySet<>(set);
        }
        for (HaiKangCarDeviceConfig config : set) {
            STATIC_MAP.put(config.getIp() + config.getPort(), config);
        }
    }

    public static void add(HaiKangCarDeviceConfig config) {
        Objects.requireNonNull(config);
        STATIC_MAP.put(config.getIp() + config.getPort(), config);
    }

    public static void remove(HaiKangCarDeviceConfig config) {
        Objects.requireNonNull(config);
        STATIC_MAP.remove(config.getIp() + config.getPort());
    }

    public static HaiKangCarDeviceConfig get(int userId) {
        for (HaiKangCarDeviceConfig deviceConfig : STATIC_MAP.values()) {
            if (Objects.equals(deviceConfig.getUserId(), userId)) {
                return deviceConfig;
            }
        }
        return null;
    }

    public static HaiKangCarDeviceConfig get(String ip, Integer port) {
        return STATIC_MAP.get(ip + port);
    }
}
