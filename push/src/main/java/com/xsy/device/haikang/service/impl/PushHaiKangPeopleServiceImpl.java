package com.xsy.device.haikang.service.impl;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.xsy.device.config.Direction;
import com.xsy.device.config.people.PeopleDevicePosition;
import com.xsy.device.haikang.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.haikang.service.HaiKangPeopleService;
import com.xsy.device.push.PushContext;

import com.xsy.device.push.config.RestConfig;
import com.xsy.device.push.entity.PeopleFlowVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * @author Q1sj
 * @date 2022.7.13 14:21
 */
@Slf4j
@Service
public class PushHaiKangPeopleServiceImpl extends HaiKangPeopleService {

    private final Map<Direction, PeopleFlowVO> cache = new ConcurrentHashMap<>();

    @Autowired
    private PushContext pushContext;

    @Override
    public void handle(HaiKangPeopleDeviceConfig config, int in, int out) {
        log.info("统计数据 {}:{} 进:{} 出:{}", config.getIp(), config.getPort(), in, out);
        String position = config.getPosition();
        PeopleDevicePosition peopleDevicePosition;
        try {
            peopleDevicePosition = PeopleDevicePosition.valueOf(position);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return;
        }
        PeopleFlowVO cachePeopleFlowVO = cache.computeIfAbsent(config.getDirection(), key -> PeopleFlowVO.init(RestConfig.getRestId(), key));
        switch (peopleDevicePosition) {
            case entrance:
                cachePeopleFlowVO.setBuildIngIn(sum(cachePeopleFlowVO.getBuildIngIn(), in));
                cachePeopleFlowVO.setBuildIngOut(sum(cachePeopleFlowVO.getBuildIngOut(), out));
                break;
            case maleToilet:
                cachePeopleFlowVO.setMaleToiletIn(sum(cachePeopleFlowVO.getMaleToiletIn(), in));
                cachePeopleFlowVO.setMaleToiletOut(sum(cachePeopleFlowVO.getMaleToiletOut(), out));
                break;
            case femaleToilet:
                cachePeopleFlowVO.setFemaleToiletIn(sum(cachePeopleFlowVO.getFemaleToiletIn(), in));
                cachePeopleFlowVO.setFemaleToiletOut(sum(cachePeopleFlowVO.getFemaleToiletOut(), out));
                break;
            case motherRoom:
                cachePeopleFlowVO.setMotherInfantRoomIn(sum(cachePeopleFlowVO.getMotherInfantRoomIn(), in));
                cachePeopleFlowVO.setMotherInfantRoomOut(sum(cachePeopleFlowVO.getMotherInfantRoomOut(), out));
                break;
            default:
                break;
        }
    }

    @Override
    public void handleSingleFrame(HaiKangPeopleDeviceConfig config, int in, int out) {
        // 桐庐没收到过单帧数据 使用统计数据
        log.info("单帧 {}:{} 进:{} 出:{}", config.getIp(), config.getPort(), in, out);
    }
    @Scheduled(cron = "${push.cron:0 */5 * * * ?}")
    public void push() {
        for (Direction direction : Direction.values()) {
            PeopleFlowVO vo = cache.remove(direction);
            if (vo == null) {
                log.warn("{}数据为空", direction);
                continue;
            }
            vo.setIntervalType(PeopleFlowVO.getIntervalType(new Date()));
            pushContext.pushPeopleFlow(vo);
        }
    }

    private int sum(Integer... integers) {
        if (integers == null) {
            return 0;
        }
        int sum = 0;
        for (Integer integer : integers) {
            if (integer != null) {
                sum += integer;
            }
        }
        return sum;
    }
}
