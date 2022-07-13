package com.xsy.device.haikang.people.sdk.module;

import com.xsy.device.haikang.people.sdk.lib.HCNetSDK;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PeopleFlowModule {

    public static final int REGISTER_FAIL_USER_ID = -1;

    private static final HCNetSDK hCNetSDK = HCNetSDK.INSTANCE;

    /**
     * 1.初始化SDK
     */
    public static void init() {
        // 初始化SDK
        hCNetSDK.NET_DVR_Init();
        //设置连接时间与重连时间
        hCNetSDK.NET_DVR_SetConnectTime(2000, 1);
        hCNetSDK.NET_DVR_SetReconnect(10000, true);
    }

    /**
     * 2.用户注册
     *
     * @param ip   设备ip地址
     * @param user 设备用户名
     * @param pass 设备密码
     * @param port 设备端口
     * @return userId
     */
    public static int register(String ip, String user, String pass, Short port) {
        //注册
        HCNetSDK.NET_DVR_USER_LOGIN_INFO m_strLoginInfo = new HCNetSDK.NET_DVR_USER_LOGIN_INFO();//设备登录信息

        m_strLoginInfo.sDeviceAddress = new byte[HCNetSDK.NET_DVR_DEV_ADDRESS_MAX_LEN];
        System.arraycopy(ip.getBytes(), 0, m_strLoginInfo.sDeviceAddress, 0, ip.length());

        m_strLoginInfo.sUserName = new byte[HCNetSDK.NET_DVR_LOGIN_USERNAME_MAX_LEN];
        System.arraycopy(user.getBytes(), 0, m_strLoginInfo.sUserName, 0, user.length());

        m_strLoginInfo.sPassword = new byte[HCNetSDK.NET_DVR_LOGIN_PASSWD_MAX_LEN];
        System.arraycopy(pass.getBytes(), 0, m_strLoginInfo.sPassword, 0, pass.length());

        m_strLoginInfo.wPort = port;
        m_strLoginInfo.bUseAsynLogin = false; //是否异步登录：0- 否，1- 是
        m_strLoginInfo.write();
        HCNetSDK.NET_DVR_DEVICEINFO_V40 m_strDeviceInfo = new HCNetSDK.NET_DVR_DEVICEINFO_V40();//设备信息
        int lUserID = hCNetSDK.NET_DVR_Login_V40(m_strLoginInfo, m_strDeviceInfo);
        if (lUserID == REGISTER_FAIL_USER_ID) {
            log.error("{}:{} 注册失败,错误码:{}", ip, port, hCNetSDK.NET_DVR_GetLastError());
        } else {
            log.info("{}:{} 注册成功 userId:{}", ip, port, lUserID);
        }
        return lUserID;
    }

    /**
     * 3.设置报警回调函数
     *
     * @param callback
     * @return
     */
    public static boolean setMessCallback(HCNetSDK.FMSGCallBack_V31 callback) {
        return hCNetSDK.NET_DVR_SetDVRMessageCallBack_V31(callback, null);
    }

    /**
     * 设置SDK心跳
     */
    public static boolean setSDKLocalCfg() {
        HCNetSDK.NET_DVR_LOCAL_CHECK_DEV checkDev = new HCNetSDK.NET_DVR_LOCAL_CHECK_DEV();
        checkDev.dwCheckOnlineTimeout = 3 * 60 * 1000;

        //设置报警回调函数
        boolean b = hCNetSDK.NET_DVR_SetSDKLocalCfg(10, checkDev.getPointer());
        log.info("设置SDK心跳:{}", b);
        return b;
    }

    /**
     * 设置异常回调函数
     *
     * @param callBack
     * @return
     */
    public static boolean setExceptionCallback(HCNetSDK.FExceptionCallBack callBack) {
        return hCNetSDK.NET_DVR_SetExceptionCallBack_V30(0, 0, callBack, null);
    }

    /**
     * 4.设置布防
     *
     * @param lUserID
     */
    public static int setArmed(int lUserID) {
        //布防参数
        HCNetSDK.NET_DVR_SETUPALARM_PARAM struAlarmParam = new HCNetSDK.NET_DVR_SETUPALARM_PARAM();
        struAlarmParam.dwSize = 0;
        struAlarmParam.byLevel = 1;//布防优先级：0- 一等级（高），1- 二等级（中）
        struAlarmParam.byAlarmInfoType = 1;//上传报警信息类型: 0- 老报警信息(NET_DVR_PLATE_RESULT), 1- 新报警信息(NET_ITS_PLATE_RESULT)

        int lHandle = hCNetSDK.NET_DVR_SetupAlarmChan_V41(lUserID, struAlarmParam);
        if (lHandle < 0) {
            log.info("NET_DVR_SetupAlarmChan_V41 error:{}", hCNetSDK.NET_DVR_GetLastError());
            hCNetSDK.NET_DVR_Logout(lUserID);
//            hCNetSDK.NET_DVR_Cleanup();
        } else {
            log.info("用户句柄:{} 设置布防成功", lUserID);
        }
        return lHandle;
    }

    /**
     * 取消布防
     *
     * @param armedHandle
     * @return
     */
    public static boolean closeArmed(int armedHandle) {
        return hCNetSDK.NET_DVR_CloseAlarmChan_V30(armedHandle);
    }

    public static boolean logout(int userId) {
        return hCNetSDK.NET_DVR_Logout(userId);
    }
}
