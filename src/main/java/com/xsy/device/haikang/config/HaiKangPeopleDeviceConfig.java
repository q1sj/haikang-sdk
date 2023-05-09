package com.xsy.device.haikang.config;

import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.config.people.PeopleDevicePosition;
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
public class HaiKangPeopleDeviceConfig extends HaiKangBaseDeviceConfig {
    /**
     * 设备所在位置
     *
     * @see PeopleDevicePosition#name()
     */
    private String position;
    /**
     * 布防句柄
     * 无需手动设置 调用{@link com.xsy.device.haikang.service.HaiKangPeopleService#login(HaiKangPeopleDeviceConfig)}设置
     */
    @EqualsAndHashCode.Exclude
    private Integer armedHandle;

    public HaiKangPeopleDeviceConfig() {
        this.type = DeviceTypeEnum.people;
    }
}
