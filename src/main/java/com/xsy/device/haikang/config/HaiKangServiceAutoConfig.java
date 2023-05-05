package com.xsy.device.haikang.config;

import com.xsy.device.haikang.service.HaiKangCarService;
import com.xsy.device.haikang.service.HaiKangPeopleService;
import com.xsy.device.haikang.service.SimpleHaiKangCarServiceImpl;
import com.xsy.device.haikang.service.SimpleHaiKangPeopleServiceImpl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * @author Q1sj
 * @date 2023.3.15 11:10
 */
@Component
@Configuration
@EnableConfigurationProperties({HaiKangCarDeviceConfigs.class,HaiKangPeopleDeviceConfigs.class})
public class HaiKangServiceAutoConfig {
    @Bean
    @ConditionalOnMissingBean(HaiKangCarService.class)
    public HaiKangCarService haiKangCarService(){
        return new SimpleHaiKangCarServiceImpl();
    }
    @Bean
    @ConditionalOnMissingBean(HaiKangPeopleService.class)
    public HaiKangPeopleService haiKangPeopleService(){
        return new SimpleHaiKangPeopleServiceImpl();
    }
}
