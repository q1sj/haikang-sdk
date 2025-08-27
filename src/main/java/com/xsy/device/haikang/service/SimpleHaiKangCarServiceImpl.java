package com.xsy.device.haikang.service;

import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.tomcat.util.http.fileupload.FileUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author Q1sj
 * @date 2022.7.15 10:05
 */
@Slf4j
public class SimpleHaiKangCarServiceImpl extends HaiKangCarService {
    private final String basePath = System.getProperty("user.dir") + File.separator + "haikang_car" + File.separator;

    private final ThreadPoolExecutor threadPool = new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS,
            new LinkedBlockingQueue<>(1),
            r -> new Thread(r, "clear-thread"),
            (r, executor) -> log.debug("work queue满"));

    @Override
    public void handle(HaiKangCarDeviceConfig config, CarInfo carInfo) {
        log.info("{}:{} {} {} 卡口数据:{}", config.getIp(), config.getPort(), config.getDirection(), config.getPosition(), carInfo);
    }

    @Override
    public String savePic(HaiKangCarDeviceConfig config, CarInfo carInfo, byte[] picBytes) {
        threadPool.execute(this::clearYesterdayPic);
        /// 本地存储参考代码
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        Date now = new Date();
        String dayPath = basePath + sdf.format(now);
        new File(dayPath).mkdirs();
        String imagePath = "/" + now.getTime() + carInfo.getCarNo() + ".jpg";
        log.info("savePic {}{} bytes len:{}", dayPath, imagePath, picBytes.length);
        try (FileOutputStream fout = new FileOutputStream(dayPath + imagePath)) {
            // 将字节写入文件
            fout.write(picBytes);
            return dayPath + imagePath;
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            return null;
        }
    }

    @Override
    public String saveLicensePlatePic(HaiKangCarDeviceConfig config, CarInfo carInfo, byte[] picBytes) {
        // 参考savePic方法
        return null;
    }

    public void clearYesterdayPic() {
        Date yesterday = DateUtils.addDays(new Date(), -1);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String yesterdayPicDir = basePath + sdf.format(yesterday);
        File directory = new File(yesterdayPicDir);
        if (directory.exists()) {
            long start = System.currentTimeMillis();
            log.info("开始清理昨日图片:{}", yesterdayPicDir);
            try {
                FileUtils.deleteDirectory(directory);
            } catch (IOException e) {
                log.error(e.getMessage(), e);
            }
            log.info("结束清理昨日图片:{} 耗时:{}ms", yesterdayPicDir, System.currentTimeMillis() - start);
        }
    }
}
