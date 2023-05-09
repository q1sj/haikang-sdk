package com.xsy.device.haikang.pojo;

import lombok.Data;

/**
 * @author Q1sj
 * @date 2023.5.9 14:18
 */
@Data
public class ShowStringInfo {
    /**
     * 字符叠加配置编号
     * 相机可以拥有多个字符叠加配置
     * 最大{@link com.xsy.device.haikang.sdk.lib.HCNetSDK#MAX_STRINGNUM_V30}
     */
    private int stringInfoConfigNum;
    /**
     * 显示的文本
     */
    private String text;
    /**
     * 显示字符的x坐标
     */
    private short showStringTopLeftX;
    /**
     * 显示字符的y坐标
     */
    private short showStringTopLeftY;

    public ShowStringInfo(String text) {
        this.text = text;
    }
}
