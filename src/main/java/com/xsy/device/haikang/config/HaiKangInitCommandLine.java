package com.xsy.device.haikang.config;

import com.xsy.device.config.BaseDeviceConfig;
import com.xsy.device.haikang.sdk.callback.ExceptionCallback;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.sdk.lib.Module;
import com.xsy.device.haikang.service.HaiKangBaseService;
import com.xsy.device.haikang.service.HaiKangCarService;
import com.xsy.device.haikang.service.HaiKangPeopleService;
import com.xsy.device.haikang.service.HaiKangServiceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.DependsOn;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Set;

/**
 * @author Q1sj
 * @date 2022.6.8 13:34
 */
@Slf4j
@Order(Ordered.LOWEST_PRECEDENCE - 2)
@Component
@DependsOn({"haiKangCommonDeviceConfigs", "haiKangCarDeviceConfigs", "haiKangPeopleDeviceConfigs"})
public class HaiKangInitCommandLine implements DisposableBean {
    private final HaiKangServiceContext haiKangServiceContext;

    public HaiKangInitCommandLine(@Autowired(required = false) HaiKangPeopleService haiKangPeopleService,
                                  @Autowired(required = false) HaiKangCarService haiKangCarService,
                                  @Autowired(required = false) List<HaiKangBaseService> haiKangBaseServices) {
        this.haiKangServiceContext = new HaiKangServiceContext(haiKangPeopleService, haiKangCarService, haiKangBaseServices);
    }

    @PostConstruct
    public void run() {
        long start = System.currentTimeMillis();
        log.info("海康sdk初始化 start...");
        Module.init();
        Module.setSDKLocalCfg();
        // 设置异常回调
        Module.setExceptionCallback(ExceptionCallback.INSTANCE);
        // 设置数据回调
        // sdk全局只能设置一个回调对象,所以这里使用context对象,根据userId判断设备类型 再调用具体设备类型对应回调方法
        Module.setMessCallback(haiKangServiceContext);
        // 启动时读取配置文件中设备配置,后续也可以通过 DeviceConfigService的login,logout方法动态调整设备
        Set<BaseDeviceConfig> configs = HaiKangServiceContext.getConfigs();
        log.debug("login configs:{}", configs);
        for (BaseDeviceConfig config : configs) {
            try {
                haiKangServiceContext.login(config);
            } catch (Exception e) {
                log.error(e.getMessage(), e);
            }
        }
        log.info("海康sdk初始化 end... 耗时:{}ms", System.currentTimeMillis() - start);
    }

    @Override
    public void destroy() throws Exception {
        Set<BaseDeviceConfig> configs = HaiKangServiceContext.getConfigs();
        log.debug("logout configs:{}", configs);
        for (BaseDeviceConfig config : configs) {
            try {
                haiKangServiceContext.logout(config);
            } catch (Exception e) {
                log.warn("登出失败:{}", config, e);
            }
        }
        HCNetSDK.INSTANCE.NET_DVR_Cleanup();
    }
}
