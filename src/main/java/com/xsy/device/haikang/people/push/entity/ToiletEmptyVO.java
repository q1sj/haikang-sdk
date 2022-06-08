package com.xsy.device.haikang.people.push.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Date;

/**
 * 5.2.14卫生间空余厕位上传接口
 *
 * @author Q1sj
 * @date 2021.10.13 10:39
 */
@Data
public class ToiletEmptyVO {
    @JsonProperty("RestId")
    @JSONField(name = "RestId")
    private String restId;
    @JsonProperty("RestDirection")
    @JSONField(name = "RestDirection")
    private String restDirection;
    @JsonProperty("OutBizNo")
    @JSONField(name = "OutBizNo")
    private String outBizNo;
    @JsonProperty("MaleToiletSpare")
    @JSONField(name = "MaleToiletSpare")
    private Integer maleToiletSpare;
    @JsonProperty("FemaleToiletSpare")
    @JSONField(name = "FemaleToiletSpare")
    private Integer femaleToiletSpare;
    @JsonFormat(pattern = "yyyyMMddHHmmss")
    @JsonProperty("RecordTime")
    @JSONField(name = "RecordTime",format = "yyyyMMddHHmmss")
    private Date recordTime;
    private String numberToilet;
}
