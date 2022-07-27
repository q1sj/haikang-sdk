package com.xsy.device.haikang;

import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.config.Direction;
import com.xsy.device.config.people.PeopleDevicePosition;
import com.xsy.device.haikang.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.haikang.service.SimpleHaiKangPeopleServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;

/**
 * @author Q1sj
 * @date 2022.7.13 10:42
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class ServiceTest {
    DeviceConfigService<HaiKangPeopleDeviceConfig> deviceConfigService = new SimpleHaiKangPeopleServiceImpl();

    @Test
    public void login() throws IOException {
//        HaiKangPeopleDeviceConfig config = new HaiKangPeopleDeviceConfig();
////        config.setUserId();
////        config.setArmedHandle();
////        config.setOnline();
////        config.setChannel(0);
//        config.setUsername("admin");
//        config.setPassword("tl123456");
//        config.setPosition(PeopleDevicePosition.entrance.name());
//        config.setIp("44.45.0.30");
//        config.setPort(18097);
//        config.setType(DeviceTypeEnum.people);
//        config.setDirection(Direction.UP);

//        deviceConfigService.login(config);
        System.in.read();
    }
}
