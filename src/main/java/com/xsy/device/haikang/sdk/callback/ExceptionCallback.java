package com.xsy.device.haikang.sdk.callback;

import com.sun.jna.Pointer;
import com.xsy.device.config.BaseDeviceConfig;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.service.HaiKangServiceContext;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;

/**
 * 异常回调
 *
 * @author Q1sj
 */
@Slf4j
@Data
public class ExceptionCallback implements HCNetSDK.FExceptionCallBack {

    public static final ExceptionCallback INSTANCE = new ExceptionCallback();

    private static Map<Integer, ExceptionEnum> exceptionCodeMap = new HashMap<>();

    static {
        for (ExceptionEnum exceptionEnum : ExceptionEnum.values()) {
            exceptionCodeMap.put(exceptionEnum.code, exceptionEnum);
        }
    }

    private ExceptionCallback() {
    }


    @Override
    public void invoke(int dwType, int lUserID, int lHandle, Pointer pUser) {
        ExceptionEnum exceptionEnum = exceptionCodeMap.get(dwType);
        BaseDeviceConfig deviceConfig = HaiKangServiceContext.getDeviceConfig(lUserID);
        String ip = "";
        Integer port = null;
        if (deviceConfig != null) {
            ip = deviceConfig.getIp();
            port = deviceConfig.getPort();
        }

        if (exceptionEnum == null) {
            log.error("未知的异常回调 {}:{} dwType: 0x{} lUserID : {} lHandle : {} pUser : {}", ip, port, Integer.toHexString(dwType), lUserID, lHandle, pUser);
            return;
        }
        log.error("异常回调 {} {}:{} lUserID : {} lHandle : {} pUser : {}", exceptionEnum.msg, ip, port, lUserID, lHandle, pUser);
        switch (exceptionEnum) {
            case EXCEPTION_EXCHANGE:
            case EXCEPTION_ALARMRECONNECT:
                if (deviceConfig != null) {
                    deviceConfig.setOnline(false);
                }
                break;
            case PREVIEW_RECONNECTSUCCESS:
            case RESUME_EXCHANGE:
                if (deviceConfig != null) {
                    deviceConfig.setOnline(true);
                }
                break;
            default:
                break;
        }
    }

    @Getter
    @AllArgsConstructor
    private enum ExceptionEnum {
        //
        EXCEPTION_EXCHANGE(0x8000, "用户交互时异常（注册心跳超时，心跳间隔为 2 分钟）"),
        EXCEPTION_AUDIOEXCHANGE(0x8001, "语音对讲异常"),
        EXCEPTION_ALARM(0x8002, "报警异常"),
        EXCEPTION_PREVIEW(0x8003, "网络预览异常"),
        EXCEPTION_SERIAL(0x8004, "透明通道异常"),
        EXCEPTION_RECONNECT(0x8005, "预览时重连"),
        EXCEPTION_ALARMRECONNECT(0x8006, "报警时重连"),
        EXCEPTION_SERIALRECONNECT(0x8007, "透明通道重连"),
        SERIAL_RECONNECTSUCCESS(0x8008, " 透明通道重连成功"),
        EXCEPTION_PLAYBACK(0x8010, "回放异常"),
        EXCEPTION_DISKFMT(0x8011, "硬盘格式化"),
        EXCEPTION_EMAILTEST(0x8013, "邮件测试异常"),
        EXCEPTION_BACKUP(0x8014, " 备份异常"),
        PREVIEW_RECONNECTSUCCESS(0x8015, "预览时重连成功"),
        ALARM_RECONNECTSUCCESS(0x8016, "报警时重连成功"),
        RESUME_EXCHANGE(0x8017, "用户交互恢复"),
        NETWORK_FLOWTEST_EXCEPTION(0x8018, "网络流量检测异常"),
        EXCEPTION_PICPREVIEWRECONNECT(0x8019, " 图片预览重连"),
        PICPREVIEW_RECONNECTSUCCESS(0x8020, " 图片预览重连成功"),
        EXCEPTION_PICPREVIEW(0x8021, "图片预览异常"),
        EXCEPTION_MAX_ALARM_INFO(0x8022, "报警信息缓存已达上限"),
        EXCEPTION_LOST_ALARM(0x8023, "报警丢失"),
        EXCEPTION_RELOGIN(0x8040, "用户重登陆"),
        RELOGIN_SUCCESS(0x8041, "用户重登陆成功"),
        ;
        private final int code;
        private final String msg;
    }
}
