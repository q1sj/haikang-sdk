package com.xsy.device.haikang.config;

import com.xsy.device.config.BaseDeviceDockingConfig;
import com.xsy.device.config.DeviceException;
import com.xsy.device.haikang.sdk.callback.ExceptionCallback;
import com.xsy.device.haikang.sdk.lib.Module;
import com.xsy.device.haikang.service.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.Set;

/**
 * @author Q1sj
 * @date 2022.6.8 13:34
 */
@Slf4j
@Component
public class InitCommandLineRunner implements CommandLineRunner {
    private final HaiKangServiceContext haiKangServiceContext;
    @Value("${spring.profiles.active}")
    private String env;

    @Autowired
    private PeopleDeviceConfigs peopleDeviceConfigs;
    @Autowired
    private CarDeviceConfigs carDeviceConfigs;

    public InitCommandLineRunner(@Autowired(required = false) HaiKangPeopleService haiKangPeopleService,
                                 @Autowired(required = false) HaiKangCarService haiKangCarService) {
        this.haiKangServiceContext = new HaiKangServiceContext(
                haiKangPeopleService != null ? haiKangPeopleService : new SimpleHaiKangPeopleServiceImpl(),
                haiKangCarService != null ? haiKangCarService : new SimpleHaiKangCarServiceImpl()
        );
    }

    @Override
    public void run(String... args) throws Exception {
        if ("dev".equals(env)) {
            log.warn("dev环境不初始化sdk");
            return;
        }
        long start = System.currentTimeMillis();
        log.info("InitCommandLineRunner start...");
        Module.init();
        Module.setSDKLocalCfg();
        // 设置异常回调
        Module.setExceptionCallback(ExceptionCallback.INSTANCE);
        // 设置数据回调
        // sdk全局只能设置一个回调对象,所以这里使用context对象,根据userId判断设备类型 再调用具体设备类型对应回调方法
        Module.setMessCallback(haiKangServiceContext);
        Set<BaseDeviceDockingConfig> configs = HaiKangServiceContext.getConfigs();
        for (BaseDeviceDockingConfig config : configs) {
            try {
                haiKangServiceContext.login(config);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        log.info("InitCommandLineRunner end... 耗时:{}ms", System.currentTimeMillis() - start);
    }
}
