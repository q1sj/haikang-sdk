package com.xsy.device.push.config;

import com.xsy.device.push.sign.SignatureConfig;
import org.springframework.beans.factory.annotation.Value;

import javax.annotation.PostConstruct;

/**
 * @author Q1sj
 * @date 2022.7.13 14:28
 */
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

    @PostConstruct
    public void init(@Value("${push.restId}") String restId,
                     @Value("${push.api}") String api,
                     @Value("${push.appId}") String appId,
                     @Value("${push.key}") String key,
                     @Value("${push.restPlatformApi}") String restPlatformApi,
                     @Value("${push.roadPlatformApi:}") String roadPlatformApi) {
        SignatureConfig.setVersion("1.0.0");
        SignatureConfig.setRestId(restId);
        SignatureConfig.setApi(api);
        SignatureConfig.setAppId(appId);
        SignatureConfig.setKey(key);
        RestConfig.setRestPlatformApi(restPlatformApi);
        RestConfig.setRoadPlatformApi(roadPlatformApi);
    }
}
