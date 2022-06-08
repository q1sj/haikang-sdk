package com.xsy.device.haikang.people;

import com.xsy.device.haikang.people.config.DeviceConfig;
import com.xsy.device.haikang.people.config.DeviceConfigs;
import com.xsy.device.haikang.people.sdk.callback.ExceptionCallback;
import com.xsy.device.haikang.people.sdk.callback.PeopleFlowCallback;
import com.xsy.device.haikang.people.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.people.sdk.module.PeopleFlowModule;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Q1sj
 * @date 2022.6.7 15:01
 */
@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class InitTest {

    @Test
    public void init() throws Exception {
        List<Integer> userIdList = new ArrayList<>();
        PeopleFlowModule.init();
        for (DeviceConfig deviceConfig : DeviceConfigs.staticList) {
            int userId = PeopleFlowModule.register(deviceConfig.getIp(), deviceConfig.getUsername(), deviceConfig.getPassword(), deviceConfig.getPort().shortValue());
            deviceConfig.setUserId(userId);
            if (userId != PeopleFlowModule.REGISTER_FAIL_USER_ID) {
                deviceConfig.setOnline(true);
                userIdList.add(userId);
            }
        }
        PeopleFlowModule.setSDKLocalCfg();
        PeopleFlowModule.setExceptionCallback(ExceptionCallback.INSTANCE);
        PeopleFlowModule.setMessCallback(PeopleFlowCallback.INSTANCE);
        userIdList.forEach(PeopleFlowModule::setArmed);
        System.in.read();
    }
}