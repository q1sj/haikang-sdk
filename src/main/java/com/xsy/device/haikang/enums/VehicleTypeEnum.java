package com.xsy.device.haikang.enums;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 车辆类型
 * @author hxh
 * @date 2021/12/8 10:40
 */
public enum VehicleTypeEnum {

    VTR_RESULT_OTHER(0,"未知"),
    VTR_RESULT_BUS(1,"客车"),
    VTR_RESULT_TRUCK(2,"货车"),
    VTR_RESULT_CAR(3,"轿车"),
    VTR_RESULT_MINIBUS(4,"面包车"),
    VTR_RESULT_SMALLTRUCK(5,"小货车"),
    VTR_RESULT_HUMAN(6,"行人"),
    VTR_RESULT_TUMBREL(7,"二轮车"),
    VTR_RESULT_TRIKE(8,"三轮车"),
    VTR_RESULT_SUV_MPV(9,"SUV/MPV"),
    VTR_RESULT_MEDIUM_BUS(10,"中型客车"),

    VTR_RESULT_MOTOR_VEHICLE(11,"机动车"),
    VTR_RESULT_NON_MOTOR_VEHICLE(12,"非机动车"),
    VTR_RESULT_SMALLCAR(13,"小型轿车"),
    VTR_RESULT_MICROCAR(14,"微型轿车"),
    VTR_RESULT_PICKUP(15,"集装箱卡车"),
    VTR_RESULT_CONTAINER_TRUCK(16,"微卡，栏板卡"),
    VTR_RESULT_MINI_TRUCK(17,"渣土车"),
    VTR_RESULT_SLAG_CAR(18,"吊车，工程车"),
    VTR_RESULT_CRANE(19,"农用运输车"),
    VTR_RESULT_OIL_TANK_TRUCK(20,"油罐车"),

    VTR_RESULT_CONCRETE_MIXER(21,"混凝土搅拌车"),
    VTR_RESULT_PLATFORM_TRAILER(22,"平板拖车"),
    VTR_RESULT_HATCHBACK(23,"两厢轿车"),
    VTR_RESULT_SALOON(24,"三厢轿车"),
    VTR_RESULT_SPORT_SEDAN(25,"轿跑"),
    VTR_RESULT_SMALL_BUS(26,"小型客车"),
    ;

    private Integer code;
    private String name;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    VehicleTypeEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }
    /**
     * 将枚举类转为map
     * @return
     */
    public static Map<Integer,String> toMap(){
        Map<Integer, String> stringMap = Arrays.stream(VehicleTypeEnum.values())
                .collect(Collectors.toMap(VehicleTypeEnum::getCode, VehicleTypeEnum::getName, (k1, k2) -> k1));
        return stringMap;
    }
}
