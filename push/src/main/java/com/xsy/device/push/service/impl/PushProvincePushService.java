package com.xsy.device.push.service.impl;

import com.alibaba.fastjson.JSON;

import com.xsy.device.push.enums.PushTypeEnum;
import com.xsy.device.push.service.BasePushService;
import com.xsy.device.push.sign.ApiConstant;
import com.xsy.device.push.sign.SignatureConfig;
import com.xsy.device.push.sign.SignatureHttpMessageBuilder;
import com.xsy.device.push.sign.SignatureRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * @author Q1sj
 * @date 2021.12.31 9:42
 */
@Slf4j
@Service
public class PushProvincePushService extends BasePushService {
    @Autowired
    private RestTemplate restTemplate;

    @Override
    public boolean isPush(PushTypeEnum pushTypeEnum) {
        switch (pushTypeEnum) {
            case temperatureAndHumidity:
                return false;
            default:
                boolean push = StringUtils.isNotBlank(SignatureConfig.getAPI());
                if (!push) {
                    log.warn("provincialApi为空");
                }
                return push;
        }
    }

    @Override
    public void push(PushTypeEnum pushTypeEnum, Object pushVo) {
        switch (pushTypeEnum) {
            case peopleflow:
                sendProvince("api.restarea.dynamic.peopleflow", pushVo);
                break;
            case toiletSmell:
                sendProvince("api.restarea.dynamic.toilet.smell", pushVo);
                break;
            case toiletEmpty:
                sendProvince("api.restarea.dynamic.toilet.empty", pushVo);
                break;
            default:
                break;
        }
    }

    /**
     * 推送省级
     *
     * @param function
     * @param data
     */
    private void sendProvince(String function, Object data) {
        SignatureRequest request = SignatureHttpMessageBuilder.body(function, data).buildRequest();
        String body = JSON.toJSONString(request);

        HttpHeaders headers = new HttpHeaders();
        //定义请求参数类型，这里用json所以是MediaType.APPLICATION_JSON
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> req = new HttpEntity<>(body, headers);
        log.info("推送省级平台 function:{} request url:{},body:{}", function, ApiConstant.getApiPath(), body);
        try {
            String resp = restTemplate.postForObject(ApiConstant.getApiPath(), req, String.class);
            log.info("推送省级平台 function:{} response url:{},resp:{}", function, ApiConstant.getApiPath(), resp);
        } catch (Exception e) {
            log.error("推送省级平台 function:{} error url:{},outBizNo:{}", function, ApiConstant.getApiPath(), request.getRequest().getBody().get("OutBizNo"));
            log.error(e.getMessage(), e);
        }
    }
}
