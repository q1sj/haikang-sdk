package com.xsy.device.haikang.people.sign;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 签名http报文构建器
 *
 * @author Q1sj
 * @date 2021.6.7 9:36
 */
@Data
public class SignatureHttpMessageBuilder {

    private HttpMessage httpMessage;
    private String signature;

    private SignatureHttpMessageBuilder() {
    }

    /**
     * 构建request使用该方法
     *
     * @param function head中的function
     *                 head其他字段使用app.properties中的值 和 默认值
     * @param body
     * @return
     */
    public static SignatureHttpMessageBuilder body(String function, Object body) {
        Head head = new Head(function);
        return body(head, body);
    }

    /**
     * 构建response使用该方法
     *
     * @param head
     * @param body
     * @return
     */
    public static SignatureHttpMessageBuilder body(Head head, Object body) {
        String jsonString = JSON.toJSONString(body);
        JSONObject jsonObject = JSON.parseObject(jsonString);
        // 嵌套对象转base64
        convertObjectsToBase64(jsonObject);
        HttpMessage httpMessage = new HttpMessage(head, jsonObject);
        return body(httpMessage);
    }

    public static SignatureHttpMessageBuilder body(HttpMessage httpMessage) {
        Objects.requireNonNull(httpMessage, "request不能为空");
        Objects.requireNonNull(httpMessage.getHead(), "head不能为空");
        SignatureHttpMessageBuilder builder = new SignatureHttpMessageBuilder();
        builder.setHttpMessage(httpMessage);
        return builder;
    }

    public SignatureRequest buildRequest() {
        String key = SignatureConfig.getKey();
        return buildRequest(key);
    }

    public SignatureRequest buildRequest(String key) {
        Map<String, Object> headMap = httpMessage.getHead().toMap();
        Map<String, Object> bodyMap = httpMessage.getBody();
        headMap.putAll(bodyMap);
        signature = SignatureUtils.generateSignature(headMap, key);
        return new SignatureRequest(httpMessage, signature);
    }

    public SignatureResponse buildResponse(String key) {
        Map<String, Object> headMap = httpMessage.getHead().toMap();
        Map<String, Object> bodyMap = httpMessage.getBody();
        headMap.putAll(bodyMap);
        if (key == null || "".equals(key)) {
            return new SignatureResponse(httpMessage, "");
        }
        signature = SignatureUtils.generateSignature(headMap, key);
        return new SignatureResponse(httpMessage, signature);
    }

    /**
     * body中嵌套的对象转base64
     *
     * @param body
     */
    public static void convertObjectsToBase64(Map<String, Object> body) {
        for (Map.Entry<String, Object> entry : body.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Map || value instanceof List) {
                String jsonString = JSON.toJSONString(value);
                String base64 = Base64Utils.encoder(jsonString);
                entry.setValue(base64);
            }
        }
    }

    public HttpMessage getHttpMessage() {
        return httpMessage;
    }

    public String getSignature() {
        return signature;
    }
}
