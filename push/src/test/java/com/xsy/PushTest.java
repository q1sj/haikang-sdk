package com.xsy;

import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.Direction;
import com.xsy.device.config.people.PeopleDevicePosition;
import com.xsy.device.haikang.people.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.haikang.people.service.HaiKangPeopleService;
import com.xsy.device.haikang.people.service.PushHaiKangPeopleServiceImpl;
import com.xsy.device.push.config.RestConfig;
import com.xsy.device.push.sign.SignatureConfig;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * @author Q1sj
 * @date 2022.7.13 15:27
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class PushTest {
    @Autowired
    private DeviceConfigService<HaiKangPeopleDeviceConfig> deviceConfigService;
    @Autowired
    private HaiKangPeopleService haiKangPeopleService;
    @Autowired
    private PushHaiKangPeopleServiceImpl service;

    public void init() {
        SignatureConfig.setVersion("1.0.0");
        SignatureConfig.setRestId("");
        SignatureConfig.setApi("");
        SignatureConfig.setAppId("");
        SignatureConfig.setKey("");
        RestConfig.setRestPlatformApi("http://192.168.2.24:8089/api");
    }

    @Test
    public void push() {
        init();
        HaiKangPeopleDeviceConfig config = new HaiKangPeopleDeviceConfig();
        config.setDirection(Direction.UP);
        config.setPosition(PeopleDevicePosition.entrance.name());
        service.handleSingleFrame(config, 10, 10);
        service.push();
    }
}
