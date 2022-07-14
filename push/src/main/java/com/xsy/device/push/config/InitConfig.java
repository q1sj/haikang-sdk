package com.xsy.device.push.config;

import com.xsy.device.push.sign.SignatureConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * @author Q1sj
 * @date 2022.7.14 14:20
 */
@Component
public class InitConfig implements CommandLineRunner {
    @Value("${push.restId}")
    private String restId;
    @Value("${push.api}")
    private String api;
    @Value("${push.appId}")
    private String appId;
    @Value("${push.key}")
    private String key;
    @Value("${push.restPlatformApi}")
    private String restPlatformApi;
    @Value("${push.roadPlatformApi:}")
    private String roadPlatformApi;

    @Override
    public void run(String... args) throws Exception {
        SignatureConfig.setVersion("1.0.0");
        SignatureConfig.setRestId(restId);
        SignatureConfig.setApi(api);
        SignatureConfig.setAppId(appId);
        SignatureConfig.setKey(key);
        RestConfig.setRestPlatformApi(restPlatformApi);
        RestConfig.setRoadPlatformApi(roadPlatformApi);
    }
}
