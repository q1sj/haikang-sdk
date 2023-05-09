package com.xsy.device.haikang.config;

import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.config.car.CarDevicePosition;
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
public class HaiKangCarDeviceConfig extends HaiKangBaseDeviceConfig {
    /**
     * 位置 入口 出口
     *
     * @see CarDevicePosition#name()
     */
    private String position;
    /**
     * 布防句柄
     * 无需手动设置 调用{@link com.xsy.device.haikang.service.HaiKangCarService#login(HaiKangCarDeviceConfig)}设置
     */
    @EqualsAndHashCode.Exclude
    private Integer armedHandle;

    public HaiKangCarDeviceConfig() {
        this.type = DeviceTypeEnum.car;
    }
}
