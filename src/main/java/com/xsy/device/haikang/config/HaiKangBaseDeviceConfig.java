package com.xsy.device.haikang.config;

import com.xsy.device.config.BaseDeviceConfig;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Q1sj
 * @date 2022.7.15 8:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class HaiKangBaseDeviceConfig extends BaseDeviceConfig {
    private String username;
    private String password;
    /**
     * 登录句柄
     * 无需手动设置 调用{@link com.xsy.device.config.DeviceConfigService#login(BaseDeviceConfig)}设置
     */
    @EqualsAndHashCode.Exclude
    private Integer userId;
    /**
     * 布防句柄
     * 无需手动设置 调用{@link com.xsy.device.haikang.service.HaiKangServiceContext#login(BaseDeviceConfig)} 设置
     */
    @EqualsAndHashCode.Exclude
    private Integer armedHandle;
    /**
     * 扩展字段
     */
    private Map<String, Object> extra = new HashMap<>();
}
