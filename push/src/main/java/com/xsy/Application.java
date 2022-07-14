package com.xsy;

import com.xsy.device.push.config.RestConfig;
import com.xsy.device.push.sign.SignatureConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @author Q1sj
 * @date 2022.7.13 14:21
 */
@EnableScheduling
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SignatureConfig.setVersion("1.0.0");
        SignatureConfig.setRestId("33010100G25");
        SignatureConfig.setApi("http://33.64.42.101:18081/api");
        SignatureConfig.setAppId("33010100G25_prod");
        SignatureConfig.setKey("sUnEg4P0pnaQeAVXOxr9KjW4p2w41Zfu");
        RestConfig.setRestPlatformApi("http://33.64.42.101:8080/api");
        SpringApplication.run(Application.class, args);
    }
}
