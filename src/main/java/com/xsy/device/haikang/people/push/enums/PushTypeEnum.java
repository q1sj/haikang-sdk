package com.xsy.device.haikang.people.push.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author Q1sj
 * @date 2021.12.31 9:42
 */
@Getter
@AllArgsConstructor
public enum PushTypeEnum {
    // 充电桩状态
    pilestatus,
    // 加油站拥堵
    oilStationCrowed,
    // 停车位
    parking,
    // 人流量
    peopleflow,
    // 舒适度
    saturability,
    // 告警事件
    alarmStart,
    alarmEnd,
    // 卫生间空余厕位
    toiletEmpty,
    // 卫生间排队指数
    toiletQueue,
    // 异味
    toiletSmell,
    // 温湿度
    temperatureAndHumidity,
    ;
}
