package com.xsy.device.haikang.people.sign;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Q1sj
 * @date 2021.6.7 9:36
 */
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class Head {
    @JSONField(name = "Version")
    @JsonProperty("Version")
    @NotNull(message = "Version不能为空", groups = {Request.class, Response.class})
    private String version;

    @JSONField(name = "Appid")
    @JsonProperty("Appid")
    @NotNull(message = "Appid不能为空", groups = {Request.class, Response.class})
    private String appid;

    @JSONField(name = "Function")
    @JsonProperty("Function")
    @NotNull(message = "Function不能为空", groups = {Request.class, Response.class})
    private String function;

    @JSONField(name = "ReqTime")
    @JsonProperty("ReqTime")
    @NotNull(message = "ReqTime不能为空", groups = Request.class)
    private String reqTime;

    @JSONField(name = "RespTime")
    @JsonProperty("RespTime")
    @NotNull(message = "RespTime不能为空", groups = Response.class)
    private String respTime;

    @JSONField(name = "ReqMsgId")
    @JsonProperty("ReqMsgId")
    @NotNull(message = "ReqMsgId不能为空", groups = {Request.class, Response.class})
    private String reqMsgId;

    @JSONField(name = "InputCharset")
    @JsonProperty("InputCharset")
    @NotNull(message = "InputCharset不能为空", groups = {Request.class, Response.class})
    private String inputCharset;

    @JSONField(name = "Reserve")
    @JsonProperty("Reserve")
    private String reserve;

    @JSONField(name = "SignType")
    @JsonProperty("SignType")
    private String signType;

    public static Head empty(){
        return new Head();
    }

    public Head(String function) {
        this(function, SignatureConfig.getAppId());
    }

    public Head(String function, String appid){
        this.version = SignatureConfig.getVersion();
        this.appid = appid;
        this.function = function;
        this.reqTime = SignatureUtils.generateTime();
        this.reqMsgId = SignatureUtils.generateNonceStr();
        this.inputCharset = "UTF-8";
        this.reserve = "";
        this.signType = "MD5";
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>(8);
        map.put("Version", version);
        map.put("Appid", appid);
        map.put("Function", function);
        map.put("ReqTime", reqTime);
        map.put("RespTime", respTime);
        map.put("ReqMsgId", reqMsgId);
        map.put("InputCharset", inputCharset);
        map.put("Reserve", reserve);
        map.put("SignType", signType);
        return map;
    }

    public interface Request {
    }

    public interface Response {
    }

}
