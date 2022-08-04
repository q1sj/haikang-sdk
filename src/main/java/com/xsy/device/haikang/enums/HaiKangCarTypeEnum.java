package com.xsy.device.haikang.enums;

import lombok.AllArgsConstructor;

import java.util.HashMap;
import java.util.Map;


/**
 * 海康sdk 车辆类型
 *
 * @author Q1sj
 * @date 2022.7.20 11:14
 */
@AllArgsConstructor
public enum HaiKangCarTypeEnum {
    //
    VTR_RESULT_OTHER(0, "未知"),
    VTR_RESULT_BUS(1, "客车"),
    VTR_RESULT_TRUCK(2, "货车"),
    VTR_RESULT_CAR(3, "轿车"),
    VTR_RESULT_MINIBUS(4, "面包车"),
    VTR_RESULT_SMALLTRUCK(5, "小货车"),
    VTR_RESULT_HUMAN(6, "行人"),
    VTR_RESULT_TUMBREL(7, "二轮车"),
    VTR_RESULT_TRIKE(8, "三轮车"),
    VTR_RESULT_SUV_MPV(9, "SUV/MPV"),
    VTR_RESULT_MEDIUM_BUS(10, "中型客车"),

    VTR_RESULT_MOTOR_VEHICLE(11, "机动车"),
    VTR_RESULT_NON_MOTOR_VEHICLE(12, "非机动车"),
    VTR_RESULT_SMALLCAR(13, "小型轿车"),
    VTR_RESULT_MICROCAR(14, "微型轿车"),
    VTR_RESULT_PICKUP(15, "集装箱卡车"),
    VTR_RESULT_CONTAINER_TRUCK(16, "微卡，栏板卡"),
    VTR_RESULT_MINI_TRUCK(17, "渣土车"),
    VTR_RESULT_SLAG_CAR(18, "吊车，工程车"),
    VTR_RESULT_CRANE(19, "农用运输车"),
    VTR_RESULT_OIL_TANK_TRUCK(20, "油罐车"),

    VTR_RESULT_CONCRETE_MIXER(21, "混凝土搅拌车"),
    VTR_RESULT_PLATFORM_TRAILER(22, "平板拖车"),
    VTR_RESULT_HATCHBACK(23, "两厢轿车"),
    VTR_RESULT_SALOON(24, "三厢轿车"),
    VTR_RESULT_SPORT_SEDAN(25, "轿跑"),
    VTR_RESULT_SMALL_BUS(26, "小型客车"),
    ;

    private static final Map<Integer, HaiKangCarTypeEnum> MAP;
    /**
     * {@link com.xsy.device.haikang.sdk.lib.HCNetSDK.NET_ITS_PLATE_RESULT#byVehicleType}
     */
    public final int code;
    public final String desc;

    static {
        MAP = new HashMap<>();
        for (HaiKangCarTypeEnum value : values()) {
            MAP.put(value.code, value);
        }
    }

    public static HaiKangCarTypeEnum getByCode(int code) {
        return MAP.getOrDefault(code, VTR_RESULT_OTHER);
    }


    @Override
    public String toString() {
        return name() + "(" + code + "," + desc + ")";
    }
}
