package com.xsy.device.haikang.enums;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 车身颜色
 * @author hxh
 * @date 2021/12/8 10:40
 */
public enum VehicleColorEnum {

    Other(0,""),
    White(1,"白色"),
    Silver(2,"银色"),
    Grey(3,"灰色"),
    Black(4,"黑色"),
    Red(5,"红色"),
    DarkBlue(6,"深蓝"),
    Blue(7,"蓝色"),
    Yellow(8,"黄色"),
    Green(9,"绿色"),
    Brown(10,"棕色"),
    pink(11,"粉色"),
    Purple(12,"紫色"),
    DarkGray(13,"深灰"),
    CyanBlue(14,"青色"),
    ;

    private Integer code;
    private String name;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    VehicleColorEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }
    /**
     * 将枚举类转为map
     * @return
     */
    public static Map<Integer,String> toMap(){
        Map<Integer, String> stringMap = Arrays.stream(VehicleColorEnum.values())
                .collect(Collectors.toMap(VehicleColorEnum::getCode, VehicleColorEnum::getName, (k1, k2) -> k1));
        return stringMap;
    }
}
