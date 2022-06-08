package com.xsy.device.haikang.people.sign;

import com.alibaba.fastjson.JSON;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.codec.binary.Base64;

import java.util.HashMap;
import java.util.Map;

/**
 * 带签名response
 *
 * @author Q1sj
 * @date 2021.6.8 10:18
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignatureResponse {
    private HttpMessage response;
    private String signature;


    public Map<String, Object> body() {
        if (response != null && response.getBody() != null) {
            return response.getBody();
        }
        return new HashMap<>(0);
    }

    public ResultEntity respInfo() {
        Map<String, Object> body = body();

        Object respInfo = body.get("RespInfo");
        if (respInfo == null) {
            return new ResultEntity();
        }
        String jsonString = new String(Base64.decodeBase64(respInfo.toString()));
        return JSON.parseObject(jsonString, ResultEntity.class);
    }
}
