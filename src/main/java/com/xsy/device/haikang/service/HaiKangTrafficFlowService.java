package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.haikang.config.HaiKangBaseDeviceConfig;
import com.xsy.device.haikang.config.HaiKangCommonDeviceConfigs;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * @author Q1sj
 * @date 2026/3/26 上午9:01
 */
@Slf4j
public abstract class HaiKangTrafficFlowService extends HaiKangBaseService {
	/**
	 * 交通流量统计数据上传
	 */
	protected abstract void alarmTpsStatistics(HaiKangBaseDeviceConfig config, StatisticsData data);

	/**
	 * 交通流量实时数据上传
	 */
	protected abstract void alarmTpsRealTime(HaiKangBaseDeviceConfig config, RealTimeData data);

	@Override
	public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
		HaiKangBaseDeviceConfig config = HaiKangCommonDeviceConfigs.get(pAlarmer.lUserID);
		if (config == null) {
			log.warn("交通流量数据处理失败 未找到设备配置 userId:{}", pAlarmer.lUserID);
			return true;
		}

		switch (lCommand) {
			case HCNetSDK.COMM_ALARM_TPS_STATISTICS:
				StatisticsData statisticsData = parseStatisticsData(pAlarmInfo);
				log.debug("交通流量统计数据上传{} {}", config, statisticsData);
				alarmTpsStatistics(config, statisticsData);
				return true;
			case HCNetSDK.COMM_ALARM_TPS_REAL_TIME:
				RealTimeData realTimeData = parseRealTimeData(pAlarmInfo);
				log.debug("交通流量实时数据上传{} {}", config, realTimeData);
				alarmTpsRealTime(config, realTimeData);
				return true;
			case HCNetSDK.COMM_VCA_ALARM:
				// 忽略
				return true;
		}
		log.warn("交通流量数据处理失败 未支持的命令 lCommand:{}", lCommand);
		return false;
	}

	@Override
	public List<Integer> supportedCommands() {
		return Arrays.asList(HCNetSDK.COMM_ALARM_TPS_STATISTICS, HCNetSDK.COMM_ALARM_TPS_REAL_TIME, HCNetSDK.COMM_VCA_ALARM);
	}

	@Data
	protected static class StatisticsData {
		/**
		 * 有效车道总数
		 */
		private short totalLaneNum;
		public Date startTime;    //统计开始时间
		public int samplePeriod;    //统计时间,单位秒
		private List<LaneParam> laneParam;

	}

	@Data
	protected static class LaneParam {
		private byte lane;             // 对应车道号
		private byte speed;             // 车道过车平均速度
		private int lightVehicle;      // 小型车数量
		private int midVehicle;        // 中型车数量
		private int heavyVehicle;      // 重型车数量
		private int timeHeadway;      // 车头时距，以秒计算
		private int spaceHeadway;     // 车头间距，以米来计算
		private float spaceOccupyRation; // 空间占有率，百分比计算,浮点数*1000
		private float timeOccupyRation;  // 时间占有率，百分比计算,浮点数*1000
	}


	@Data
	protected static class RealTimeData {
		private Date recordTime;
		private byte start;          // 开始码
		private byte cmd;         // 命令号，01-进入指令，02-离开指令，03-拥堵状态指令(为03时，只有byLaneState和byQueueLen有效)，04-多线圈状态（为04时，wLoopState和wStateMask有效，表示byLane车道上多个线圈的过车状态）
		private short spaceHeadway;        //车头间距，以米来计算
		private short deviceID;      // 设备ID
		private short dataLen;       // 数据长度
		private byte lane;         // 对应车道号
		private byte speed;        // 对应车速（KM/H）
		private byte laneState;     // 车道状态；0-无状态，1-畅通，2-拥挤，3-堵塞
		private byte queueLen;       // 堵塞状态下排队长度（比如50米）
		private short loopState;         //线圈状态，第几位表示几号线圈状态。状态1-到达，0-离开，线圈编号从镜头由近到远依次增大，用户在解析时优先解析车道号，再解析线圈号，单个车道的线圈号是唯一的。
		private short stateMask;         //线圈状态掩码，掩码位为1对应wLoopState状态位有效，为0表示无效
		private int downwardFlow;     //当前车道 从上到下车流量
		private int upwardFlow;       //当前车道 从下到上车流量
		private byte jamLevel;         //拥堵等级，当byLaneState为3时有效，1-轻度，2-中度，3-重度
		private byte vehicleDirection; //0-未知，1-由上而下，2-由下而上
		private byte jamFlow;          //拥堵新增流量，每新增一辆车就上报一次累计车辆的信息
		private byte channelizationLane;         //渠化车道号（渠化表示，车道数量变化的情况，一般为路口车道的数目）
		private byte vehicleType; //车型识别：0- 未知，1- 客车(大型)，2- 货车(大型)，3- 轿车(小型)，4- 非机动车
		private short timeHeadway;        // 车头时距，以秒计算
	}

	private StatisticsData parseStatisticsData(Pointer pAlarmInfo) {
		HCNetSDK.NET_DVR_TPS_STATISTICS_INFO statisticsInfo = new HCNetSDK.NET_DVR_TPS_STATISTICS_INFO();
		statisticsInfo.write();
		Pointer pStatisticsInfo = statisticsInfo.getPointer();
		pStatisticsInfo.write(0, pAlarmInfo.getByteArray(0, statisticsInfo.size()), 0, statisticsInfo.size());
		statisticsInfo.read();
		StatisticsData statisticsData = new StatisticsData();
		HCNetSDK.NET_DVR_TPS_STATISTICS_PARAM struTPSStatisticsInfo = statisticsInfo.struTPSStatisticsInfo;
		if (struTPSStatisticsInfo == null) {
			log.warn("NET_DVR_TPS_STATISTICS_PARAM 为空");
			return statisticsData;
		}
		try {
			statisticsData.setStartTime(DateUtils.parseDate(struTPSStatisticsInfo.struStartTime.toString(), "yyyy-MM-dd HH:mm:ss"));
		} catch (ParseException e) {
			log.error(e.getMessage(), e);
		}
		statisticsData.setSamplePeriod(struTPSStatisticsInfo.dwSamplePeriod);
		statisticsData.setTotalLaneNum(struTPSStatisticsInfo.byTotalLaneNum);
		statisticsData.setLaneParam(new ArrayList<>());
		for (int i = 0; i < Math.min(struTPSStatisticsInfo.byTotalLaneNum, struTPSStatisticsInfo.struLaneParam.length); i++) {
			HCNetSDK.NET_DVR_TPS_LANE_PARAM netDvrTpsLaneParam = struTPSStatisticsInfo.struLaneParam[i];
			LaneParam laneParam = new LaneParam();
			laneParam.setLane(netDvrTpsLaneParam.byLane);
			laneParam.setSpeed(netDvrTpsLaneParam.bySpeed);
			laneParam.setLightVehicle(netDvrTpsLaneParam.dwLightVehicle);
			laneParam.setMidVehicle(netDvrTpsLaneParam.dwMidVehicle);
			laneParam.setHeavyVehicle(netDvrTpsLaneParam.dwHeavyVehicle);
			laneParam.setTimeHeadway(netDvrTpsLaneParam.dwTimeHeadway);
			laneParam.setSpaceHeadway(netDvrTpsLaneParam.dwSpaceHeadway);
			laneParam.setSpaceOccupyRation(netDvrTpsLaneParam.fSpaceOccupyRation);
			laneParam.setTimeOccupyRation(netDvrTpsLaneParam.fTimeOccupyRation);
			statisticsData.getLaneParam().add(laneParam);
		}
		return statisticsData;
	}

	private RealTimeData parseRealTimeData(Pointer pAlarmInfo) {
		HCNetSDK.NET_DVR_TPS_REAL_TIME_INFO realTimeInfo = new HCNetSDK.NET_DVR_TPS_REAL_TIME_INFO();
		realTimeInfo.write();
		Pointer pointer = realTimeInfo.getPointer();
		pointer.write(0, pAlarmInfo.getByteArray(0, realTimeInfo.size()), 0, realTimeInfo.size());
		realTimeInfo.read();
		RealTimeData realTimeData = new RealTimeData();
		try {
			realTimeData.setRecordTime(DateUtils.parseDate(realTimeInfo.struTime.toString(), "yyyy-MM-dd HH:mm:ss"));
		} catch (ParseException e) {
			log.error(e.getMessage(), e);
		}
		HCNetSDK.NET_DVR_TPS_PARAM struTPSRealTimeInfo = realTimeInfo.struTPSRealTimeInfo;
		if (struTPSRealTimeInfo == null) {
			log.warn("NET_DVR_TPS_PARAM 为空");
			return realTimeData;
		}
		realTimeData.setStart(struTPSRealTimeInfo.byStart);
		realTimeData.setCmd(struTPSRealTimeInfo.byCMD);
		realTimeData.setSpaceHeadway(struTPSRealTimeInfo.wSpaceHeadway);
		realTimeData.setDeviceID(struTPSRealTimeInfo.wDeviceID);
		realTimeData.setDataLen(struTPSRealTimeInfo.wDataLen);
		realTimeData.setLane(struTPSRealTimeInfo.byLane);
		realTimeData.setSpeed(struTPSRealTimeInfo.bySpeed);
		realTimeData.setLaneState(struTPSRealTimeInfo.byLaneState);
		realTimeData.setQueueLen(struTPSRealTimeInfo.byQueueLen);
		realTimeData.setLoopState(struTPSRealTimeInfo.wLoopState);
		realTimeData.setStateMask(struTPSRealTimeInfo.wStateMask);
		realTimeData.setDownwardFlow(struTPSRealTimeInfo.dwDownwardFlow);
		realTimeData.setUpwardFlow(struTPSRealTimeInfo.dwUpwardFlow);
		realTimeData.setJamLevel(struTPSRealTimeInfo.byJamLevel);
		realTimeData.setVehicleDirection(struTPSRealTimeInfo.byVehicleDirection);
		realTimeData.setJamFlow(struTPSRealTimeInfo.byJamFlow);
		realTimeData.setChannelizationLane(struTPSRealTimeInfo.byChannelizationLane);
		realTimeData.setVehicleType(struTPSRealTimeInfo.byVehicleType);
		realTimeData.setTimeHeadway(struTPSRealTimeInfo.wTimeHeadway);
		return realTimeData;
	}
}