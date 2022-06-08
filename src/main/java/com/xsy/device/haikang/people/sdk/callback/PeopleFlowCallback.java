package com.xsy.device.haikang.people.sdk.callback;

import com.sun.jna.Pointer;
import com.xsy.device.haikang.people.config.DeviceConfig;
import com.xsy.device.haikang.people.config.DeviceConfigs;
import com.xsy.device.haikang.people.config.DeviceLocation;
import com.xsy.device.haikang.people.config.Direction;
import com.xsy.device.haikang.people.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.people.task.PushTask;
import lombok.extern.slf4j.Slf4j;

/**
 * @author Q1sj
 */
@Slf4j
public class PeopleFlowCallback implements HCNetSDK.FMSGCallBack_V31 {

    public static final PeopleFlowCallback INSTANCE = new PeopleFlowCallback();

    private PeopleFlowCallback() {
    }

    /**
     * 海康设备回调
     *
     * @param lCommand   返回值
     * @param pAlarmer   报警类型
     * @param pAlarmInfo 事件信息缓存
     * @param dwBufLen   图片缓存
     * @param pUser      用户数据
     * @return
     */
    @Override
    public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
        //判断，只处理客流量统计报警上传信息
        if (lCommand == HCNetSDK.COMM_ALARM_PDC) {
            //通道录像参数配置
            HCNetSDK.NET_DVR_PDC_ALRAM_INFO msg = new HCNetSDK.NET_DVR_PDC_ALRAM_INFO();
            msg.write();
            Pointer pItsPlateInfo = msg.getPointer();
            pItsPlateInfo.write(0, pAlarmInfo.getByteArray(0, msg.size()), 0, msg.size());
            msg.read();
            //报警类型
            HCNetSDK.NET_DVR_PDC_ALRAM_INFO strPDCResult = new HCNetSDK.NET_DVR_PDC_ALRAM_INFO();
            strPDCResult.write();
            Pointer pPDCInfo = strPDCResult.getPointer();
            pPDCInfo.write(0, pAlarmInfo.getByteArray(0, strPDCResult.size()), 0, strPDCResult.size());
            strPDCResult.read();
            int userId = pAlarmer.lUserID;
            // 根据userId获取设备信息
            DeviceConfig deviceConfig = DeviceConfigs.get(userId);
            String ip = null;
            Integer port = null;
            Direction direction = null;
            DeviceLocation deviceLocation = null;
            if (deviceConfig != null) {
                ip = deviceConfig.getIp();
                port = deviceConfig.getPort();
                direction = deviceConfig.getDirection();
                deviceLocation = deviceConfig.getDeviceLocation();
            }
            //单帧统计结果
            if (strPDCResult.byMode == 0) {
                strPDCResult.uStatModeParam.setType(HCNetSDK.NET_DVR_STATFRAME.class);
                log.info("单帧统计结果,userId:{} {}:{} {} {} 进:{},出:{}, byMode:{}, dwRelativeTime:{}, dwAbsTime:{}",
                        userId, ip, port, direction, deviceLocation,
                        strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum, strPDCResult.byMode, strPDCResult.uStatModeParam.struStatFrame.dwRelativeTime, strPDCResult.uStatModeParam.struStatFrame.dwAbsTime);
            } else if (strPDCResult.byMode == 1) {
                //最小时间段统计结果
                strPDCResult.uStatModeParam.setType(HCNetSDK.NET_DVR_STATTIME.class);
                //开始时间
                String strtmStart = String.format("%d-%d-%d %d:%d:%d",
                        strPDCResult.uStatModeParam.struStatTime.tmStart.dwYear,
                        strPDCResult.uStatModeParam.struStatTime.tmStart.dwMonth,
                        strPDCResult.uStatModeParam.struStatTime.tmStart.dwDay,
                        strPDCResult.uStatModeParam.struStatTime.tmStart.dwHour,
                        strPDCResult.uStatModeParam.struStatTime.tmStart.dwMinute,
                        strPDCResult.uStatModeParam.struStatTime.tmStart.dwSecond
                );
                //结束时间
                String strtmEnd = String.format("%d-%d-%d %d:%d:%d",
                        strPDCResult.uStatModeParam.struStatTime.tmEnd.dwYear,
                        strPDCResult.uStatModeParam.struStatTime.tmEnd.dwMonth,
                        strPDCResult.uStatModeParam.struStatTime.tmEnd.dwDay,
                        strPDCResult.uStatModeParam.struStatTime.tmEnd.dwHour,
                        strPDCResult.uStatModeParam.struStatTime.tmEnd.dwMinute,
                        strPDCResult.uStatModeParam.struStatTime.tmEnd.dwSecond
                );
                log.info("最小时间段统计结果 userId:{} {}:{} {} {},进:{},出:{},byMode:{},统计时间{}至{}",
                        userId, ip, port, direction, deviceLocation,
                        strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum, strPDCResult.byMode,
                        strtmStart, strtmEnd);
                PushTask.cacheData(deviceConfig, strPDCResult.dwEnterNum, strPDCResult.dwLeaveNum);
            }
        }
        return true;
    }
}
