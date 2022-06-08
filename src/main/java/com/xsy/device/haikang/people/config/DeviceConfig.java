package com.xsy.device.haikang.people.config;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *
 * @author Q1sj
 */
@Data
public class DeviceConfig {
    /**
     * 设备ip
     */
    private String ip;
    /**
     * 端口
     */
    private Integer port;
    /**
     * 用户名
     */
    private String username;
    /**
     * 密码
     */
    private String password;
    /**
     * 设备所在位置
     */
    private DeviceLocation deviceLocation;
    /**
     * 所在服务区方向
     */
    private Direction direction;
    /**
     * 设备是否在线 离线的设备 改位置人流量推送null
     */
    @EqualsAndHashCode.Exclude
    private boolean online;
    /**
     * 登陆后设置
     */
    private Integer userId;
}