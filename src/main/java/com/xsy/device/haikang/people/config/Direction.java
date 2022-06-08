package com.xsy.device.haikang.people.config;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Q1sj
 */

@AllArgsConstructor
@Getter
public enum Direction {

    UNILATERAL("00", "无"),
    UP("01", "上行"),
    DOWN("02", "下行");

    public final String code;
    public final String name;

}
