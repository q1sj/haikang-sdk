package com.xsy;

import com.xsy.device.push.config.RestConfig;
import com.xsy.device.push.sign.SignatureConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author Q1sj
 * @date 2022.7.13 14:21
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SignatureConfig.setVersion("1.0.0");
        SignatureConfig.setRestId("");
        SignatureConfig.setApi("");
        SignatureConfig.setAppId("");
        SignatureConfig.setKey("");
        RestConfig.setRestPlatformApi("http://192.168.2.24:8089/api");
        SpringApplication.run(com.xsy.device.haikang.people.App.class, args);
    }
}
