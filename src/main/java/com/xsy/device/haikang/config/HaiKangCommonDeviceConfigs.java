package com.xsy.device.haikang.config;

import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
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
@Slf4j
@Setter
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
@ConfigurationProperties(prefix = "device-configs.haikang.common", ignoreInvalidFields = true)
public class HaiKangCommonDeviceConfigs {
    private Set<HaiKangBaseDeviceConfig> set;
    public static final Map<String, HaiKangBaseDeviceConfig> STATIC_MAP = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        log.debug("init common device configs {}", set);
        if (set == null) {
            set = new CopyOnWriteArraySet<>();
        } else {
            set = new CopyOnWriteArraySet<>(set);
        }
        for (HaiKangBaseDeviceConfig config : set) {
            STATIC_MAP.put(config.getIp() + config.getPort(), config);
        }
    }

    public Set<HaiKangBaseDeviceConfig> getSet() {
        return set;
    }

    public static void add(HaiKangBaseDeviceConfig config) {
        Objects.requireNonNull(config);
        STATIC_MAP.put(config.getIp() + config.getPort(), config);
    }

    public static void remove(HaiKangBaseDeviceConfig config) {
        Objects.requireNonNull(config);
        STATIC_MAP.remove(config.getIp() + config.getPort());
    }

    public static HaiKangBaseDeviceConfig get(int userId) {
        for (HaiKangBaseDeviceConfig deviceConfig : STATIC_MAP.values()) {
            if (Objects.equals(deviceConfig.getUserId(), userId)) {
                return deviceConfig;
            }
        }
        return null;
    }

    public static HaiKangBaseDeviceConfig get(String ip, Integer port) {
        return STATIC_MAP.get(ip + port);
    }
}
