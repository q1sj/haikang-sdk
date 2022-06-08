package com.xsy.device.haikang.people.push.service.impl;

import com.alibaba.fastjson.JSON;
import com.xsy.device.haikang.people.push.enums.PushTypeEnum;
import com.xsy.device.haikang.people.push.service.BasePushService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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
    @Value("${company.api.baseUrls}")
    private List<String> companyApiBaseUrls;

    @Override
    public boolean isPush(PushTypeEnum pushTypeEnum) {
        return true;
    }

    @Override
    public void push(PushTypeEnum pushTypeEnum, Object pushVo) {
        switch (pushTypeEnum) {
            case peopleflow:
                this.sendCompany("/v1/restpeopleflowrecord/upload/peopleFlow",pushVo);
                break;
            case toiletSmell:
                this.sendCompany("/v1/resttoiletsmellrecord/upload/toiletSmell", pushVo);
                break;
            case toiletEmpty:
                this.sendCompany("/v1/resttoiletsparerecord/upload/toiletEmpty", pushVo);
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
