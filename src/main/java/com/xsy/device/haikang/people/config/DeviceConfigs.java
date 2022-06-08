package com.xsy.device.haikang.people.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author Q1sj
 */
@Data
@Component
@ConfigurationProperties(prefix = "device-configs", ignoreInvalidFields = true)
public class DeviceConfigs {
    private List<DeviceConfig> list;
    public static List<DeviceConfig> staticList;

    @PostConstruct
    public void init() {
//        Objects.requireNonNull(list);
        staticList = list;
    }

    public static DeviceConfig get(int userId){
        for (DeviceConfig deviceConfig : staticList) {
            if (Objects.equals(deviceConfig.getUserId(),userId)) {
                return deviceConfig;
            }
        }
        return null;
    }
}
