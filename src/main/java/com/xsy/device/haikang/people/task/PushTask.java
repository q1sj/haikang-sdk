//package com.xsy.device.haikang.people.task;
//
//import com.xsy.device.config.Direction;
//import com.xsy.device.haikang.people.config.DeviceConfig;
//import com.xsy.device.haikang.people.config.DeviceConfigs;
//import lombok.AllArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.annotation.Scheduled;
//import org.springframework.stereotype.Component;
//
//import java.util.Map;
//import java.util.Objects;
//import java.util.concurrent.ConcurrentHashMap;
//
///**
// * @author Q1sj
// */
//@Slf4j
//@EnableScheduling
//@Component
//public class PushTask {
//    public static final Map<Integer, PeopleDataCache> DATA_CACHE = new ConcurrentHashMap<>();
//    /**
//     * 是否是单侧服务区
//     */
//    @Value("${unilateralRestArea:false}")
//    private boolean unilateralRestArea;
//    @Autowired
//    private PushContext pushContext;
//    @Value("${spring.profiles.active}")
//    private String env;
//
//    @Scheduled(cron = "${push.cron:0 */5 * * * ?}")
//    public void run() {
//        long start = System.currentTimeMillis();
//        log.info("PushTask start...");
//        if (unilateralRestArea) {
//            try {
//                run(Direction.UNILATERAL);
//            } catch (Exception e) {
//                log.error("人流量推送异常 {}", e.getMessage(), e);
//            }
//        } else {
//            try {
//                run(Direction.UP);
//            } catch (Exception e) {
//                log.error("上行人流量推送异常 {}", e.getMessage(), e);
//            }
//            try {
//                run(Direction.DOWN);
//            } catch (Exception e) {
//                log.error("下行人流量推送异常 {}", e.getMessage(), e);
//            }
//        }
//        log.info("PushTask end... 耗时:{}ms", System.currentTimeMillis() - start);
//    }
//
//    /**
//     * 缓存人流量数据
//     *
//     * @param deviceConfig
//     * @param inCount
//     * @param outCount
//     */
//    public static void cacheData(DeviceConfig deviceConfig, int inCount, int outCount) {
//        Objects.requireNonNull(deviceConfig);
//        DATA_CACHE.put(deviceConfig.getUserId(), new PeopleDataCache(deviceConfig.getDirection(), deviceConfig.getDeviceLocation(), inCount, outCount));
//    }
//
//    private void run(Direction direction) {
//        PeopleFlowVO peopleFlowVO = this.initVO(SignatureConfig.getRestId(), direction);
//        for (Map.Entry<Integer, PeopleDataCache> entry : DATA_CACHE.entrySet()) {
//            if (entry.getValue().direction != direction) {
//                continue;
//            }
//            PeopleDataCache peopleDataCache = DATA_CACHE.remove(entry.getKey());
//            int in = entry.getValue().inCount;
//            int out = entry.getValue().outCount;
//            // 驻留人数 = 进 - 出
//            int retention = Math.max(in - out, 0);
//            switch (peopleDataCache.deviceLocation) {
//                case entrance:
//                    peopleFlowVO.setBuildIngIn(sum(peopleFlowVO.getBuildIngIn(), in));
//                    peopleFlowVO.setBuildIngOut(sum(peopleFlowVO.getBuildIngOut(), out));
//                    peopleFlowVO.setBuildingPeopleNum(sum(peopleFlowVO.getBuildingPeopleNum(), retention));
//                    break;
//                case maleToilet:
//                    peopleFlowVO.setMaleToiletIn(sum(peopleFlowVO.getMaleToiletIn(), in));
//                    peopleFlowVO.setMaleToiletOut(sum(peopleFlowVO.getMaleToiletOut(), out));
//                    peopleFlowVO.setMaleToiletPeopleNum(sum(peopleFlowVO.getMaleToiletPeopleNum(), retention));
//                    break;
//                case femaleToilet:
//                    peopleFlowVO.setFemaleToiletIn(sum(peopleFlowVO.getFemaleToiletIn(), in));
//                    peopleFlowVO.setFemaleToiletOut(sum(peopleFlowVO.getFemaleToiletOut(), out));
//                    peopleFlowVO.setFemaleToiletPeopleNum(sum(peopleFlowVO.getFemaleToiletPeopleNum(), retention));
//                    break;
//                case motherRoom:
//                    peopleFlowVO.setMotherInfantRoomIn(sum(peopleFlowVO.getMotherInfantRoomIn(), in));
//                    peopleFlowVO.setMotherInfantRoomOut(sum(peopleFlowVO.getMotherInfantRoomOut(), out));
//                    peopleFlowVO.setMotherInfantRoomPeopleNum(sum(peopleFlowVO.getMotherInfantRoomPeopleNum(), retention));
//                    break;
//                default:
//                    break;
//            }
//        }
//        log.debug("推送人流量:{}", peopleFlowVO);
//        if (!"dev".equals(env)) {
//            pushContext.pushPeopleFlow(peopleFlowVO);
//        }
//    }
//
//    private int sum(Integer... integers) {
//        if (integers == null) {
//            return 0;
//        }
//        int sum = 0;
//        for (Integer integer : integers) {
//            if (integer != null) {
//                sum += integer;
//            }
//        }
//        return sum;
//    }
//
//    /**
//     * 初始化人流量推送vo 设备离线的区域进出为null 在线的初始化为0
//     *
//     * @param restId
//     * @param direction
//     * @return
//     */
//    private PeopleFlowVO initVO(String restId, Direction direction) {
//        PeopleFlowVO vo = PeopleFlowVO.init(restId, direction);
//        // 设备离线 推送null 设备在线 没数据推送0
//        for (DeviceConfig deviceConfig : DeviceConfigs.staticList) {
//            if (direction != deviceConfig.getDirection()) {
//                continue;
//            }
//            if (!deviceConfig.isOnline()) {
//                log.warn("设备离线 {} {} {}", deviceConfig.getIp(), deviceConfig.getPort(), deviceConfig.getDeviceLocation());
//                continue;
//            }
//            switch (deviceConfig.getDeviceLocation()) {
//                case entrance:
//                    vo.setBuildIngIn(0);
//                    vo.setBuildIngOut(0);
//                    vo.setBuildingPeopleNum(0);
//                    break;
//                case maleToilet:
//                    vo.setMaleToiletIn(0);
//                    vo.setMaleToiletOut(0);
//                    vo.setMaleToiletPeopleNum(0);
//                    break;
//                case femaleToilet:
//                    vo.setFemaleToiletIn(0);
//                    vo.setFemaleToiletOut(0);
//                    vo.setFemaleToiletPeopleNum(0);
//                    break;
//                case motherRoom:
//                    vo.setMotherInfantRoomIn(0);
//                    vo.setMotherInfantRoomOut(0);
//                    vo.setMotherInfantRoomPeopleNum(0);
//                    break;
//                default:
//                    break;
//            }
//        }
//        return vo;
//    }
//
//    @AllArgsConstructor
//    private static class PeopleDataCache {
//        Direction direction;
//        DeviceLocation deviceLocation;
//        int inCount;
//        int outCount;
//    }
//}
