package com.xsy.device.haikang.service;

import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Q1sj
 * @date 2022.7.15 10:05
 */
@Slf4j
public class SimpleHaiKangCarServiceImpl extends HaiKangCarService {
    @Override
    public void handle(HaiKangCarDeviceConfig haiKangCarDeviceConfig, CarInfo carInfo) {
        log.info("{}:{} 卡口数据:{}", haiKangCarDeviceConfig.getIp(), haiKangCarDeviceConfig.getPort(), carInfo);
    }

    @Override
    public String savePic(byte[] picBytes) {
        /// 本地存储参考代码
//        String dayPath = "/";
//        String imagePath = new Date().getTime() + ".jpg";
//        FileOutputStream fout = new FileOutputStream(dayPath + imagePath);
        //将字节写入文件
//        fout.write(bytes);
//        fout.close();
        return null;
    }
}
