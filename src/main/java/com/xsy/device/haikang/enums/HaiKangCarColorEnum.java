package com.xsy.device.haikang.enums;

import lombok.AllArgsConstructor;

/**
 * 车身颜色
 *
 * @author Q1sj
 * @date 2022.7.20 11:14
 */
@AllArgsConstructor
public enum HaiKangCarColorEnum {
    //
    Other(0, ""),
    White(1, "白色"),
    Silver(2, "银色"),
    Grey(3, "灰色"),
    Black(4, "黑色"),
    Red(5, "红色"),
    DarkBlue(6, "深蓝"),
    Blue(7, "蓝色"),
    Yellow(8, "黄色"),
    Green(9, "绿色"),
    Brown(10, "棕色"),
    pink(11, "粉色"),
    Purple(12, "紫色"),
    DarkGray(13, "深灰"),
    CyanBlue(14, "青色"),
    ;
    /**
     * {@link com.xsy.device.haikang.sdk.lib.HCNetSDK.NET_DVR_VEHICLE_INFO#byColor}
     */
    public final int code;
    public final String desc;

    public static HaiKangCarColorEnum getByCode(int code) {
        for (HaiKangCarColorEnum value : values()) {
            if (code == value.code) {
                return value;
            }
        }
        return Other;
    }

    @Override
    public String toString() {
        return name() + "(" + code + "," + desc + ")";
    }
}
