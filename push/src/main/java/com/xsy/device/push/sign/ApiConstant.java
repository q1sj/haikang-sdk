package com.xsy.device.push.sign;

/**
 * @author Q1sj
 * @date 2021.8.9 14:58
 */
public class ApiConstant {

    public static String getGatewayPath() {
        return SignatureConfig.getAPI();
    }

    public static String getApiPath() {
        return getGatewayPath() + "/function";
    }

    public static String getFileUploadPath() {
        return getGatewayPath() + "/api.restarea.file.upload";
    }

}
