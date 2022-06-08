package com.xsy.device.haikang.people.push;

import com.xsy.device.haikang.people.push.entity.EnvironmentalParameter;
import com.xsy.device.haikang.people.push.entity.PeopleFlowVO;
import com.xsy.device.haikang.people.push.entity.ToiletEmptyVO;
import com.xsy.device.haikang.people.push.entity.ToiletSmellVO;
import com.xsy.device.haikang.people.push.enums.PushTypeEnum;
import com.xsy.device.haikang.people.push.service.BasePushService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author Q1sj
 * @date 2021.12.31 9:48
 */
@Slf4j
@Component
public class PushContext {
    @Autowired
    private List<BasePushService> basePushServiceList;

    public void pushPeopleFlow(PeopleFlowVO peopleFlowVO) {
        this.pushAll(PushTypeEnum.peopleflow, peopleFlowVO);
    }

    public void pushSmell(ToiletSmellVO toiletSmellVO) {
        this.pushAll(PushTypeEnum.toiletSmell, toiletSmellVO);
    }

    public void pushEmpty(ToiletEmptyVO toiletEmptyVO) {
        this.pushAll(PushTypeEnum.toiletEmpty, toiletEmptyVO);
    }

    public void pushEnvironmentalParameter(EnvironmentalParameter environmentalParameter) {
        this.pushAll(PushTypeEnum.toiletSmell, environmentalParameter);
    }

    private void pushAll(PushTypeEnum pushTypeEnum, Object vo) {
        for (BasePushService basePushService : basePushServiceList) {
            try {
                if (basePushService.isPush(pushTypeEnum)) {
                    basePushService.push(pushTypeEnum, vo);
                }
            } catch (Exception e) {
                log.error(basePushService.getClass().getSimpleName() + " " + pushTypeEnum.name() + " 推送失败", e);
            }
        }
    }
}
