package com.xsy.device.push.config;

import com.xsy.device.push.sign.SignatureConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @author Q1sj
 * @date 2022.7.13 14:28
 */
@Component
public class RestConfig {

    private static String restPlatformApi;
    private static String roadPlatformApi;

    public static String getRestId() {
        return SignatureConfig.getRestId();
    }

    public static void setRestId(String restId) {
        SignatureConfig.setRestId(restId);
    }

    public static String getRestPlatformApi() {
        return restPlatformApi;
    }

    public static void setRestPlatformApi(String restPlatformApi) {
        RestConfig.restPlatformApi = restPlatformApi;
    }

    public static String getRoadPlatformApi() {
        return roadPlatformApi;
    }

    public static void setRoadPlatformApi(String roadPlatformApi) {
        RestConfig.roadPlatformApi = roadPlatformApi;
    }

}
