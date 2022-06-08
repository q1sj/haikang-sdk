package com.xsy.device.haikang.people.sign;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @author Q1sj
 * @date 2021.6.9 9:53
 */
@Data
public class ResultEntity {

    @JSONField(name = "ResultStatus")
    @JsonProperty("ResultStatus")
    private String resultStatus;

    @JSONField(name = "resultCode")
    @JsonProperty("resultCode")
    private String resultCode;

    @JSONField(name = "resultMsg")
    @JsonProperty("resultMsg")
    private String resultMsg;

    public static ResultEntity ok() {
        return ok("成功");
    }

    public static ResultEntity ok(String msg) {
        ResultEntity resultEntity = new ResultEntity();
        resultEntity.setResultStatus("S");
        resultEntity.setResultCode("0000");
        resultEntity.setResultMsg(msg);
        return resultEntity;
    }
    public static ResultEntity error(String code, String msg){
        ResultEntity resultEntity = new ResultEntity();
        resultEntity.setResultStatus("F");
        resultEntity.setResultCode(code);
        resultEntity.setResultMsg(msg);
        return resultEntity;
    }

    public ResultEntity() {
    }

    public ResultEntity(String resultStatus, String resultCode, String resultMsg) {
        this.resultStatus = resultStatus;
        this.resultCode = resultCode;
        this.resultMsg = resultMsg;
    }

    public ResultEntity(String resultCode, String resultMsg) {
        this.resultCode = resultCode;
        this.resultMsg = resultMsg;
    }
}
