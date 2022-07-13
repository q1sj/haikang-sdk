package com.xsy.device.haikang.people.config;

import com.xsy.device.haikang.people.sdk.callback.ExceptionCallback;
import com.xsy.device.haikang.people.sdk.module.PeopleFlowModule;
import com.xsy.device.haikang.people.service.HaiKangPeopleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * @author Q1sj
 * @date 2022.6.8 13:34
 */
@Slf4j
@Component
public class InitCommandLineRunner implements CommandLineRunner {
    @Value("${spring.profiles.active}")
    private String env;

    @Autowired(required = false)
    private HaiKangPeopleService haiKangPeopleService;

    @Override
    public void run(String... args) throws Exception {
        if ("dev".equals(env)) {
            log.warn("dev环境不初始化sdk");
            return;
        }
        long start = System.currentTimeMillis();
        log.info("InitCommandLineRunner start...");
        PeopleFlowModule.init();

        PeopleFlowModule.setSDKLocalCfg();
        PeopleFlowModule.setExceptionCallback(ExceptionCallback.INSTANCE);
        if (haiKangPeopleService == null) {
            log.warn("HaiKangPeopleService未找到实现类 使用SimpleHaiKangPeopleServiceImpl");
            PeopleFlowModule.setMessCallback(new SimpleHaiKangPeopleServiceImpl());
        } else {
            PeopleFlowModule.setMessCallback(haiKangPeopleService);
        }
        log.info("InitCommandLineRunner end... 耗时:{}ms", System.currentTimeMillis() - start);
    }

    private static class SimpleHaiKangPeopleServiceImpl extends HaiKangPeopleService {

        @Override
        public void handle(HaiKangPeopleDeviceConfig config, int in, int out) {
            log.info("统计数据 {}:{} 进:{} 出:{}", config.getIp(), config.getPort(), in, out);
        }

        @Override
        public void handleSingleFrame(HaiKangPeopleDeviceConfig config, int in, int out) {
            log.info("单帧数据 {}:{} 进:{} 出:{}", config.getIp(), config.getPort(), in, out);
        }
    }
}
