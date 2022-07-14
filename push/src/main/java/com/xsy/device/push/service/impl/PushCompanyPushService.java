package com.xsy.device.push.service.impl;

import com.alibaba.fastjson.JSON;

import com.xsy.device.push.config.RestConfig;
import com.xsy.device.push.enums.PushTypeEnum;
import com.xsy.device.push.service.BasePushService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Q1sj
 * @date 2021.12.31 9:44
 */
@Slf4j
@Service
public class PushCompanyPushService extends BasePushService {
    @Autowired
    private RestTemplate restTemplate;

    @Override
    public boolean isPush(PushTypeEnum pushTypeEnum) {
        boolean push = StringUtils.isNotBlank(RestConfig.getRestPlatformApi())
                || StringUtils.isNotBlank(RestConfig.getRoadPlatformApi());
        if (!push) {
            log.warn("RestPlatformApi RoadPlatformApi均为空");
        }
        return push;
    }

    @Override
    public void push(PushTypeEnum pushTypeEnum, Object pushVo) {
        switch (pushTypeEnum) {
            case peopleflow:
                this.sendCompany("/v1/restpeopleflowrecord/upload/peopleFlow", pushVo);
                break;
            case toiletSmell:
                this.sendCompany("/v1/resttoiletsmellrecord/upload/toiletSmell", pushVo);
                break;
            case toiletEmpty:
                break;
            case temperatureAndHumidity:
                this.sendCompany("/v1/restenvironmentalparameterrecord/upload/environmental", pushVo);
                break;
            default:
                break;
        }
    }

    /**
     * 推送路公司
     *
     * @param api
     * @param data
     */
    private void sendCompany(String api, Object data) {
        List<String> companyApiBaseUrls = new ArrayList<>();
        // 添加服务区平台推送地址
        String restPlatformApi = RestConfig.getRestPlatformApi();
        if (StringUtils.isNotBlank(restPlatformApi)) {
            companyApiBaseUrls.add(restPlatformApi);
        }
        // 添加路公司平台推送地址
        String roadPlatformApi = RestConfig.getRoadPlatformApi();
        if (StringUtils.isNotBlank(roadPlatformApi)) {
            companyApiBaseUrls.add(roadPlatformApi);
        }
        for (String companyApiBaseUrl : companyApiBaseUrls) {
            String url = companyApiBaseUrl + api;
            String body = JSON.toJSONString(data);

            HttpHeaders headers = new HttpHeaders();
            //定义请求参数类型，这里用json所以是MediaType.APPLICATION_JSON
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<String> req = new HttpEntity<>(body, headers);
            log.info("推送路公司服务区平台 request url:{},body:{}", url, body);
            try {
                String resp = restTemplate.postForObject(url, req, String.class);
                log.info("推送路公司服务区平台 response url:{},resp:{}", url, resp);
            } catch (Exception e) {
                log.error("推送路公司服务区平台 error url:{}", url);
                log.error(e.getMessage(), e);
            }
        }
    }
}
