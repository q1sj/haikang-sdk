package com.xsy.device.haikang.sdk.lib;

import com.sun.jna.win32.StdCallLibrary;

/**
 * @author Q1sj
 * @date 2022.7.27 10:40
 */
public interface HCNetSDKWin extends HCNetSDK, StdCallLibrary {
    // TODO windows环境 布防失败 原因未知 NET_DVR_LOAD_HCALARM_SDK_ERROR 109 报警组件加载失败
}
