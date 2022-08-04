package com.xsy.device.haikang.enums;

import lombok.AllArgsConstructor;

/**
 * @author Q1sj
 * @date 2022.7.20 11:14
 */
@AllArgsConstructor
public enum HaiKangCarNoColorEnum {
    // 海康车牌颜色
    BLUE(0, "蓝色"),
    YELLOW(1, "黄色"),
    WRITE(2, "白色"),
    BLACK(3, "黑色"),
    GREEN(4, "绿色"),
    OTHER(-1, "其他"),
    ;
    /**
     * {@link com.xsy.device.haikang.sdk.lib.HCNetSDK.NET_DVR_PLATE_INFO#byColor}
     */
    public final int code;
    public final String desc;

    public static HaiKangCarNoColorEnum getByCode(int code) {
        for (HaiKangCarNoColorEnum value : values()) {
            if (code == value.code) {
                return value;
            }
        }
        return OTHER;
    }

    @Override
    public String toString() {
        return name() + "(" + code + "," + desc + ")";
    }
}
