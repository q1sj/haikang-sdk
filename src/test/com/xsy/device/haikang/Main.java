package com.xsy.device.haikang;

import com.alibaba.fastjson.JSON;
import com.xsy.device.config.BaseDeviceDockingConfig;
import com.xsy.device.config.DeviceConfigContext;
import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import com.xsy.device.haikang.service.SimpleHaiKangCarServiceImpl;
import com.xsy.device.haikang.service.SimpleHaiKangPeopleServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

/**
 * @author Q1sj
 * @date 2022.7.19 17:35
 */
@Slf4j
public class Main {

    public static void main(String[] args) throws Exception {
        /*DeviceConfigContext context = new DeviceConfigContext(Arrays.asList(new SimpleHaiKangCarServiceImpl(), new SimpleHaiKangPeopleServiceImpl()));

        try {
            // 是否属于父类
            if (BaseDeviceDockingConfig.class.isAssignableFrom(Class.forName("com.xsy.device.haikang.config.HaiKangCarDeviceConfig"))) {
                Class<BaseDeviceDockingConfig> clazz = (Class<BaseDeviceDockingConfig>) Class.forName("com.xsy.device.haikang.config.HaiKangCarDeviceConfig");
                BaseDeviceDockingConfig baseDeviceDockingConfig = JSON.parseObject("{}", clazz);
                DeviceConfigService<BaseDeviceDockingConfig> service = context.getService(clazz);
                service.login(baseDeviceDockingConfig);
                service.logout(baseDeviceDockingConfig);
                System.out.println();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }*/
    }

    public static Runnable runnable(String msg) {
        return () -> {
            try {
                TimeUnit.SECONDS.sleep(3);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            log.info(msg);
        };
    }

    @AllArgsConstructor
    enum CarTypeEnum {
        HaiKang(HaiKangCarDeviceConfig.class);
        public final Class<? extends BaseDeviceDockingConfig> configClass;
    }
}
