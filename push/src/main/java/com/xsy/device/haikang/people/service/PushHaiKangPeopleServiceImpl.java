package com.xsy.device.haikang.people.service;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.xsy.device.config.Direction;
import com.xsy.device.config.people.PeopleDevicePosition;
import com.xsy.device.haikang.people.config.HaiKangPeopleDeviceConfig;
import com.xsy.device.push.PushContext;

import com.xsy.device.push.config.RestConfig;
import com.xsy.device.push.entity.PeopleFlowVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
    }

    @Override
    public void handleSingleFrame(HaiKangPeopleDeviceConfig config, int in, int out) {
        String position = config.getPosition();
        PeopleDevicePosition peopleDevicePosition;
        try {
            peopleDevicePosition = PeopleDevicePosition.valueOf(position);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return;
        }
        PeopleFlowVO peopleFlowVO = cache.computeIfAbsent(config.getDirection(), key -> PeopleFlowVO.init(RestConfig.getRestId(), key));
        switch (peopleDevicePosition) {
            case entrance:
                peopleFlowVO.setBuildIngIn(sum(peopleFlowVO.getBuildIngIn(), in));
                peopleFlowVO.setBuildIngOut(sum(peopleFlowVO.getBuildIngOut(), out));
                break;
            case maleToilet:
                peopleFlowVO.setMaleToiletIn(sum(peopleFlowVO.getMaleToiletIn(), in));
                peopleFlowVO.setMaleToiletOut(sum(peopleFlowVO.getMaleToiletOut(), out));
                break;
            case femaleToilet:
                peopleFlowVO.setFemaleToiletIn(sum(peopleFlowVO.getFemaleToiletIn(), in));
                peopleFlowVO.setFemaleToiletOut(sum(peopleFlowVO.getFemaleToiletOut(), out));
                break;
            case motherRoom:
                peopleFlowVO.setMotherInfantRoomIn(sum(peopleFlowVO.getMotherInfantRoomIn(), in));
                peopleFlowVO.setMotherInfantRoomOut(sum(peopleFlowVO.getMotherInfantRoomOut(), out));
                break;
            default:
                break;
        }
    }

    public void push() {
        for (Direction direction : Direction.values()) {
            PeopleFlowVO vo = cache.remove(direction);
            if (vo == null) {
                log.warn("{}数据为空", direction);
                continue;
            }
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
