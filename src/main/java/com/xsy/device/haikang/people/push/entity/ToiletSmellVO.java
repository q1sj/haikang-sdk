package com.xsy.device.haikang.people.push.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.xsy.device.haikang.people.sign.SignatureConfig;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

/**
 * 5.2.15卫生间异味值上传接口
 * @author Q1sj
 * @date 2021.10.26 15:51
 */
@Data
public class ToiletSmellVO {
    @JSONField(name = "RestId")
    private String restId;
    @JSONField(name = "RestDirection")
    private String restDirection;
    /**
     * 第几卫生间
     */
    @JSONField(name = "NumberToilet")
    private String numberToilet;

    @JSONField(name = "OutBizNo")
    private String outBizNo;
    @JSONField(name = "MaleH2S")
    private Double maleH2S;
    @JSONField(name = "FemaleH2S")
    private Double femaleH2S;
    @JSONField(name = "MaleNH3")
    private Double maleNH3;
    @JSONField(name = "FemaleNH3")
    private Double femaleNH3;
    @JSONField(name = "RecordTime",format = "yyyyMMddHHmmss")
    private Date recordTime;

    public static ToiletSmellVO init(boolean isUp, String numberToilet, double maleH2S, double femaleH2S, double maleNH3, double femaleNH3){
        ToiletSmellVO vo = new ToiletSmellVO();
        vo.setRestId(SignatureConfig.getRestId());
        vo.setRestDirection(isUp ? "01" : "02");
        vo.setNumberToilet(numberToilet);
        vo.setOutBizNo(UUID.randomUUID().toString());
        vo.setMaleH2S(maleH2S);
        vo.setFemaleH2S(femaleH2S);
        vo.setMaleNH3(maleNH3);
        vo.setFemaleNH3(femaleNH3);
        vo.setRecordTime(new Date());
        return vo;
    }
}
