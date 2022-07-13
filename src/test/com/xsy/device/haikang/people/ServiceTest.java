package com.xsy.device.haikang.people;

import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.config.Direction;
import com.xsy.device.config.people.PeopleDevicePosition;
import com.xsy.device.haikang.people.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.haikang.people.service.SimpleHaiKangPeopleServiceImpl;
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
        HaiKangPeopleDeviceConfig config = new HaiKangPeopleDeviceConfig();
//        config.setUserId();
//        config.setArmedHandle();
//        config.setOnline();
        config.setChannel(0);
        config.setUsername("");
        config.setPassword("");
        config.setPosition(PeopleDevicePosition.entrance.name());
        config.setIp("");
        config.setPort(0);
        config.setType(DeviceTypeEnum.people);
        config.setDirection(Direction.UP);

        deviceConfigService.login(config);
        System.in.read();
    }
}
