package com.xsy.device.haikang.people.push.service;


import com.xsy.device.haikang.people.push.enums.PushTypeEnum;

/**
 * @author Q1sj
 * @date 2021.12.31 9:41
 */
public abstract class BasePushService {
    /**
     * 该事件类型是否推送
     *
     * @param pushTypeEnum
     * @return
     */
    public abstract boolean isPush(PushTypeEnum pushTypeEnum);

    public abstract void push(PushTypeEnum pushTypeEnum, Object pushVo);
}
