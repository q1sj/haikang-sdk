package com.xsy.device.haikang.people.push.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * @author Q1sj
 * @date 2021.12.31 10:15
 */
@Data
@NoArgsConstructor
public class EnvironmentalParameter {
    /**
     * 服务区编号
     */
    private String restId;
    /**
     * 服务区方向(00：无;01：上行;02：下行)注意：该字段与LayoutType相关，单侧服务区选00，双侧服务区根据实际情况选择01或02
     */
    private String restDirection;
    /**
     * 室内温度
     */
    private BigDecimal temperature;
    /**
     * 室内湿度
     */
    private BigDecimal humidity;
}
