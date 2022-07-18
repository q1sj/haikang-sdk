package com.xsy.device.haikang.service;

import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Q1sj
 * @date 2022.7.15 10:05
 */
@Slf4j
public class SimpleHaiKangCarServiceImpl extends HaiKangCarService {
    @Override
    public void handle(HaiKangCarDeviceConfig config, CarInfo carInfo) {
        log.info("{}:{} 卡口数据:{}", config.getIp(), config.getPort(), carInfo);
    }

    @Override
    public String savePic(HaiKangCarDeviceConfig config, CarInfo carInfo, byte[] picBytes) {
        /// 本地存储参考代码
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        Date now = new Date();
        String dayPath = "/root/" + sdf.format(now);
        new File(dayPath).mkdirs();
        String imagePath = "/" + now.getTime() + carInfo.getCarNo() + ".jpg";
        log.info("savePic {}{} bytes len:{}", dayPath, imagePath, picBytes.length);
        FileOutputStream fout = null;
        try {
            fout = new FileOutputStream(dayPath + imagePath);
            // 将字节写入文件
            fout.write(picBytes);
            fout.close();
            return dayPath + imagePath;
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return null;
        }
    }
}
