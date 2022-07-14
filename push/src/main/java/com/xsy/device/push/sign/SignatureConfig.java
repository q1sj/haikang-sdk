package com.xsy.device.push.sign;

import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Properties;

/**
 * @author Q1sj
 * @date 2021.5.28 8:54
 */
@Slf4j
public class SignatureConfig {
    private static String APP_ID;
    private static String KEY;
    private static String VERSION;
    private static String API;
    private static String RESTID;

    static {
        Properties prop = new Properties();
        try {
            prop.load(SignatureConfig.class.getClassLoader().getResourceAsStream("app.properties"));
            APP_ID = prop.get("appid").toString();
            KEY = prop.get("key").toString();
            VERSION = prop.get("version").toString();
            API = prop.get("api").toString();
            RESTID = prop.get("restid").toString();
        } catch (Exception e) {
            log.warn("app.properties配置文件未找到");
        }
    }

    public static String getAppId() {
        return APP_ID;
    }

    public static String getKey() {
        return KEY;
    }

    public static String getVersion() {
        return VERSION;
    }

    public static String getAPI() {
        return API;
    }

    public static String getRestId() {
        return RESTID;
    }

    public static void setAppId(String appId) {
        APP_ID = appId;
    }

    public static void setKey(String KEY) {
        SignatureConfig.KEY = KEY;
    }

    public static void setVersion(String VERSION) {
        SignatureConfig.VERSION = VERSION;
    }

    public static void setApi(String API) {
        SignatureConfig.API = API;
    }

    public static void setRestId(String RESTID) {
        SignatureConfig.RESTID = RESTID;
    }
}
