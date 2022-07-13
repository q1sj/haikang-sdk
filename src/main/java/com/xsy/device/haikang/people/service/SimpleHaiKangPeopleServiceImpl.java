package com.xsy.device.haikang.people.service;

import com.xsy.device.haikang.people.config.HaiKangPeopleDeviceConfig;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Q1sj
 */
@Slf4j
public class SimpleHaiKangPeopleServiceImpl extends HaiKangPeopleService {

    @Override
    public void handle(HaiKangPeopleDeviceConfig config, int in, int out) {
        log.info("统计数据 {}:{} 进:{} 出:{}", config.getIp(), config.getPort(), in, out);
    }

    @Override
    public void handleSingleFrame(HaiKangPeopleDeviceConfig config, int in, int out) {
        log.info("单帧数据 {}:{} 进:{} 出:{}", config.getIp(), config.getPort(), in, out);
    }
}
