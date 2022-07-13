package com.xsy.device.push;


import com.xsy.device.push.entity.EnvironmentalParameter;
import com.xsy.device.push.entity.ToiletEmptyVO;
import com.xsy.device.push.entity.ToiletSmellVO;
import com.xsy.device.push.entity.PeopleFlowVO;
import com.xsy.device.push.enums.PushTypeEnum;
import com.xsy.device.push.service.BasePushService;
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
                } else {
                    log.warn("{} {} isPush=false", basePushService.getClass().getSimpleName(), pushTypeEnum);
                }
            } catch (Exception e) {
                log.error("{} ,{} 推送失败 {}", basePushService.getClass().getSimpleName(), pushTypeEnum.name(), e.getMessage(), e);
            }
        }
    }
}
