package com.xsy.device.haikang.service;

import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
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
    public void savePic(HCNetSDK.NET_ITS_PLATE_RESULT msg) {
        //                String dayPath = "path.getSaveTrafficImagePath()";
//                String imagePath = new Date().getTime() + ".jpg";
//
//                FileOutputStream fout = new FileOutputStream(dayPath + imagePath);
//                //将字节写入文件
//                long offset = 0;
//                ByteBuffer buffers = msg.struPicInfo[0].pBuffer.getByteBuffer(offset, msg.struPicInfo[0].dwDataLen);
//                byte[] bytes = new byte[msg.struPicInfo[0].dwDataLen];
//                buffers.rewind();
//                buffers.get(bytes);
//                fout.write(bytes);
//                fout.close();
//            carInfo.setImage("http://" + ipPath + "/images/" + ToolKits.getDay() + "/" + imagePath);
    }
}
