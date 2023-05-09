package com.xsy.device.haikang.sdk;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.xsy.device.config.DeviceException;
import com.xsy.device.haikang.config.HaiKangBaseDeviceConfig;
import com.xsy.device.haikang.enums.HaiKangErrorCodeEnum;
import com.xsy.device.haikang.pojo.ShowStringInfo;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.sdk.lib.Module;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.Charset;
import java.util.Objects;

/**
 * 海康sdk封装工具类
 *
 * @author Q1sj
 * @date 2023.5.9 14:06
 */
@Slf4j
public class HaiKangUtils {
    /**
     * 摄像机字符叠加设置
     *
     * @param deviceConfig   设备配置信息
     * @param showStringInfo 显示字符信息
     * @throws DeviceException 操作失败时抛出
     */
    public static void showStringInfo(HaiKangBaseDeviceConfig deviceConfig, ShowStringInfo showStringInfo) throws DeviceException {
        Objects.requireNonNull(deviceConfig);
        Objects.requireNonNull(showStringInfo);
        int stringInfoConfigNum = showStringInfo.getStringInfoConfigNum();
        if (stringInfoConfigNum > HCNetSDK.MAX_STRINGNUM_V30) {
            throw new DeviceException("StringInfoConfigNum不能大于" + HCNetSDK.MAX_STRINGNUM_V30);
        }
        log.info("修改摄像机字符叠加配置 {} {}", deviceConfig, showStringInfo);
        String ip = deviceConfig.getIp();
        short port = deviceConfig.getPort().shortValue();
        int lChannel = 1;
        // 设备登录
        int userId;
        if (deviceConfig.getUserId() != null && deviceConfig.getUserId() != Module.REGISTER_FAIL_USER_ID) {
            // 已登录
            userId = deviceConfig.getUserId();
        } else {
            userId = Module.register(ip, deviceConfig.getUsername(), deviceConfig.getPassword(), port);
        }
        if (userId == Module.REGISTER_FAIL_USER_ID) {
            int code = HCNetSDK.INSTANCE.NET_DVR_GetLastError();
            HaiKangErrorCodeEnum errorCodeEnum = HaiKangErrorCodeEnum.getByCode(code);
            throw new DeviceException(ip + ":" + port + "注册失败 error:" + errorCodeEnum);
        }
        try {
            // 获取原配置
            HCNetSDK.NET_DVR_SHOWSTRING_V30 netDvrShowStringV30 = new HCNetSDK.NET_DVR_SHOWSTRING_V30();
            IntByReference ibrBytesReturned = new IntByReference(0);
            netDvrShowStringV30.write();
            Pointer lpStringConfig = netDvrShowStringV30.getPointer();
            boolean getDVRConfigSuc = HCNetSDK.INSTANCE.NET_DVR_GetDVRConfig(userId, HCNetSDK.NET_DVR_GET_SHOWSTRING_V30,
                    lChannel, lpStringConfig, netDvrShowStringV30.size(), ibrBytesReturned);
            netDvrShowStringV30.read();
            if (!getDVRConfigSuc) {
                HaiKangErrorCodeEnum errorCodeEnum = HaiKangErrorCodeEnum.getByCode(HCNetSDK.INSTANCE.NET_DVR_GetLastError());
                throw new DeviceException(ip + ":" + port + "NET_DVR_GET_SHOWSTRING_V30失败 " + errorCodeEnum);
            }
            // 修改配置
            netDvrShowStringV30.struStringInfo[stringInfoConfigNum] = new HCNetSDK.NET_DVR_SHOWSTRINGINFO();
            netDvrShowStringV30.struStringInfo[stringInfoConfigNum].wShowString = 1;
            netDvrShowStringV30.struStringInfo[stringInfoConfigNum].sString = (showStringInfo.getText() + "\0").getBytes(Charset.forName("gbk"));
            netDvrShowStringV30.struStringInfo[stringInfoConfigNum].wShowStringTopLeftX = showStringInfo.getShowStringTopLeftX();
            netDvrShowStringV30.struStringInfo[stringInfoConfigNum].wShowStringTopLeftY = showStringInfo.getShowStringTopLeftY();
            netDvrShowStringV30.struStringInfo[stringInfoConfigNum].wStringSize = (short) netDvrShowStringV30.struStringInfo[0].sString.length;
            netDvrShowStringV30.write();
            Pointer lpShowString = netDvrShowStringV30.getPointer();
            boolean setDVRConfigSuc = HCNetSDK.INSTANCE.NET_DVR_SetDVRConfig(userId, HCNetSDK.NET_DVR_SET_SHOWSTRING_V30,
                    lChannel, lpShowString, netDvrShowStringV30.size());
            netDvrShowStringV30.read();
            if (!setDVRConfigSuc) {
                HaiKangErrorCodeEnum errorCodeEnum = HaiKangErrorCodeEnum.getByCode(HCNetSDK.INSTANCE.NET_DVR_GetLastError());
                throw new DeviceException(ip + ":" + port + "NET_DVR_SET_SHOWSTRING_V30失败 " + errorCodeEnum);
            }
        } finally {
            if (deviceConfig.getUserId() == null || deviceConfig.getUserId() == Module.REGISTER_FAIL_USER_ID) {
                Module.logout(userId);
            }
        }
    }
}
