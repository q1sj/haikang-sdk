package com.xsy.device.haikang.people.sign;

import java.io.IOException;
import java.util.Properties;

/**
 * @author Q1sj
 * @date 2021.5.28 8:54
 */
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
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("app.properties配置文件未找到");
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
}
