package com.xsy.device.haikang.people.push.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.xsy.device.haikang.people.config.Direction;
import com.xsy.device.haikang.people.sign.SignatureUtils;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.time.DateUtils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Q1sj
 * @date 2021.8.9 16:15
 */
@Data
@NoArgsConstructor
public class PeopleFlowVO {
    @JSONField(name = "RestId")
    private String RestId;
    @JSONField(name = "RestDirection")
    private String RestDirection;
    @JSONField(name = "OutBizNo")
    private String OutBizNo;
    @JSONField(name = "BuildIngIn")
    private Integer BuildIngIn;
    @JSONField(name = "BuildIngOut")
    private Integer BuildIngOut;
    @JSONField(name = "BuildingPeopleNum")
    private Integer BuildingPeopleNum;
    @JSONField(name = "MaleToiletIn")
    private Integer MaleToiletIn;
    @JSONField(name = "MaleToiletOut")
    private Integer MaleToiletOut;
    @JSONField(name = "MaleToiletPeopleNum")
    private Integer MaleToiletPeopleNum;
    @JSONField(name = "FemaleToiletIn")
    private Integer FemaleToiletIn;
    @JSONField(name = "FemaleToiletOut")
    private Integer FemaleToiletOut;
    @JSONField(name = "FemaleToiletPeopleNum")
    private Integer FemaleToiletPeopleNum;
    @JSONField(name = "MotherInfantRoomIn")
    private Integer MotherInfantRoomIn;
    @JSONField(name = "MotherInfantRoomOut")
    private Integer MotherInfantRoomOut;
    @JSONField(name = "MotherInfantRoomPeopleNum")
    private Integer MotherInfantRoomPeopleNum;
    @JSONField(name = "SupermarketIn")
    private Integer SupermarketIn;
    @JSONField(name = "SupermarketOut")
    private Integer SupermarketOut;
    @JSONField(name = "SupermarketPeopleNum")
    private Integer SupermarketPeopleNum;
    @JSONField(name = "RestaurantIn")
    private Integer RestaurantIn;
    @JSONField(name = "RestaurantOut")
    private Integer RestaurantOut;
    @JSONField(name = "RestaurantPeopleNum")
    private Integer RestaurantPeopleNum;
    @JSONField(name = "RecordDate", format = "yyyyMMdd")
    private Date RecordDate;
    @JSONField(name = "IntervalType")
    private Integer IntervalType;

    public static PeopleFlowVO init(String restId, Direction direction) {
        PeopleFlowVO vo = new PeopleFlowVO();
        vo.setRestId(restId);
        vo.setOutBizNo(SignatureUtils.generateNonceStr());
        vo.setRestDirection(direction.code);
        Date now = new Date();
        vo.setIntervalType(getIntervalType(now));
        // 00:00上传的时23:55-24:00数据 所以recordDate需要减一天
        if (vo.getIntervalType() == 288) {
            now = DateUtils.addDays(now,-1);
        }
        vo.setRecordDate(now);
        return vo;
    }

    public static int getIntervalType(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        String format = sdf.format(date);
        String[] split = format.split(":");
        String h = split[0];
        String m = split[1];
        int intervalType = Integer.parseInt(h) * 12 + Integer.parseInt(m) / 5;
        // 1-288
        // 00:00上传的时23:55-24:00数据改为288
        return intervalType == 0 ? 288 : intervalType;
    }
}
