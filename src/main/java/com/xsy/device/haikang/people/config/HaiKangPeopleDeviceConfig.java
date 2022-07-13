package com.xsy.device.haikang.people.config;

import com.xsy.device.config.people.PeopleDeviceConfig;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Q1sj
 * @date 2022.7.12 16:54
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class HaiKangPeopleDeviceConfig extends PeopleDeviceConfig {
    /**
     * 登录句柄
     */
    @EqualsAndHashCode.Exclude
    private Integer userId;
    /**
     * 布防句柄
     */
    @EqualsAndHashCode.Exclude
    private Integer armedHandle;

    @EqualsAndHashCode.Exclude
    private Boolean online;
}
