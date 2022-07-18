package com.xsy.device.haikang.config;

import com.xsy.device.config.car.CarDeviceConfig;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * @author Q1sj
 * @date 2022.7.15 8:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class HaiKangCarDeviceConfig extends CarDeviceConfig {
    /**
     * 登录句柄
     * 无需手动设置 调用{@link com.xsy.device.haikang.service.HaiKangCarService#login(HaiKangCarDeviceConfig)}设置
     */
    @EqualsAndHashCode.Exclude
    private Integer userId;
    /**
     * 布防句柄
     * 无需手动设置 调用{@link com.xsy.device.haikang.service.HaiKangCarService#login(HaiKangCarDeviceConfig)}设置
     */
    @EqualsAndHashCode.Exclude
    private Integer armedHandle;
}
