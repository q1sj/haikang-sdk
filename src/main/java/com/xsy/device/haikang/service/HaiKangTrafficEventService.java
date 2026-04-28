package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.haikang.config.HaiKangBaseDeviceConfig;
import com.xsy.device.haikang.config.HaiKangCommonDeviceConfigs;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.nio.ByteBuffer;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

/**
 * 交通事件
 *
 * @author Q1sj
 * @date 2026/3/27 上午9:36
 */
@Slf4j
public abstract class HaiKangTrafficEventService extends HaiKangBaseService {

	protected abstract void handle(HaiKangBaseDeviceConfig config, EventRecord eventRecord);

	@Override
	public List<Integer> supportedCommands() {
		return Collections.singletonList(HCNetSDK.COMM_ALARM_AID_V41);
	}

	@Override
	public boolean invoke(int lCommand, HCNetSDK.NET_DVR_ALARMER pAlarmer, Pointer pAlarmInfo, int dwBufLen, Pointer pUser) {
		HaiKangBaseDeviceConfig config = HaiKangCommonDeviceConfigs.get(pAlarmer.lUserID);
		if (config == null) {
			log.warn("交通事件数据处理失败 未找到设备配置 userId:{}", pAlarmer.lUserID);
			return true;
		}
		HCNetSDK.NET_DVR_AID_ALARM_V41 eventInfo = new HCNetSDK.NET_DVR_AID_ALARM_V41();
		eventInfo.write();
		Pointer pStatisticsInfo = eventInfo.getPointer();
		pStatisticsInfo.write(0, pAlarmInfo.getByteArray(0, eventInfo.size()), 0, eventInfo.size());
		eventInfo.read();
		log.debug("交通事件数据:{}", eventInfo);
		EventRecord eventRecord = new EventRecord();
		HCNetSDK.NET_DVR_AID_INFO struAIDInfo = eventInfo.struAIDInfo;
		if (struAIDInfo == null) {
			log.error("交通事件数据处理失败 未找到交通事件信息 NET_DVR_AID_INFO");
			return false;
		}
		eventRecord.setEventType(EventType.fromValue(struAIDInfo.dwAIDType));
		eventRecord.setRecordTime(parseTime(eventInfo.dwAbsTime));
		eventRecord.setEventImage(readImage(eventInfo));
		eventRecord.setLaneNo(eventInfo.byLaneNo);
		eventRecord.setTargetType(eventInfo.byTargetType);
		eventRecord.setSpeedLimit(struAIDInfo.bySpeedLimit);
		eventRecord.setCurrentSpeed(struAIDInfo.byCurrentSpeed);
		eventRecord.setVehicleEnterState(struAIDInfo.byVehicleEnterState);
		eventRecord.setState(struAIDInfo.byState);
		handle(config, eventRecord);
		return true;
	}

	private byte[] readImage(HCNetSDK.NET_DVR_AID_ALARM_V41 eventInfo) {
		// 0-数据直接上传; 1-云存储服务器URL(3.7Ver)原先的图片数据变成URL数据，图片长度变成URL长度
		if (eventInfo.dwPicDataLen <= 0 || eventInfo.pImage == null) {
			log.warn("交通事件图片长度:{} 或 图片数据为空  未处理", eventInfo.dwPicDataLen);
			return new byte[0];
		}
		switch (eventInfo.byDataType) {
			case 0:
				long offset = 0;
				ByteBuffer buffers = eventInfo.pImage.getByteBuffer(offset, eventInfo.dwPicDataLen);
				byte[] picBytes = new byte[eventInfo.dwPicDataLen];
				buffers.rewind();
				buffers.get(picBytes);
				return picBytes;
			case 1:
				log.warn("云存储服务器URL(3.7Ver)原先的图片数据变成URL数据，图片长度变成URL长度 未实现");
			default:
				return new byte[0];
		}
	}

	private LocalDateTime parseTime(int time) {
		return LocalDateTime.of((time >> 26) + 2000, (time >> 22) & 15, (time >> 17) & 31,
				(time >> 12) & 31, (time >> 6) & 63, time & 63);
	}

	@Data
	public static class EventRecord {
		private EventType eventType;
		private LocalDateTime recordTime;
		private byte[] eventImage;
		/**
		 * 关联车道号
		 */
		private Byte laneNo;
		/**
		 * 检测的目标类型，0~未知，1~行人、2~二轮车、3~三轮车(行人检测中返回)
		 */
		private Byte targetType;
		/**
		 * 限速值，单位km/h[0,255]
		 */
		private Byte speedLimit;
		/**
		 * 当前速度值，单位km/h[0,255]
		 */
		private Byte currentSpeed;
		/**
		 * 车辆出入状态：0- 无效，1- 驶入，2- 驶出
		 */
		private Byte vehicleEnterState;
		/**
		 * 0-变化上传，1-轮巡上传
		 */
		private Byte state;
	}

	/**
	 * <a href="https://open.hikvision.com/hardware/v2/%E7%BB%93%E6%9E%84%E4%BD%93/TRAFFIC_AID_TYPE_EX.html">
	 * 事件类型枚举 TRAFFIC_AID_TYPE_EX
	 * </a>
	 */
	@Getter
	@AllArgsConstructor
	public enum EventType {
		ENUM_AID_TYPE_CONGESTION(1, "拥堵"),
		ENUM_AID_TYPE_PARKING(2, "停车"),
		ENUM_AID_TYPE_INVERSE(3, "逆行"),
		ENUM_AID_TYPE_PEDESTRIAN(4, "行人"),
		ENUM_AID_TYPE_DEBRIS(5, "遗留物 抛洒物碎片"),
		ENUM_AID_TYPE_SMOKE(6, "烟雾"),
		ENUM_AID_TYPE_OVERLINE(7, "压线"),
		ENUM_AID_TYPE_VEHICLE_CONTROL_LIST(8, "非授权名单数据"),
		ENUM_AID_TYPE_SPEED(9, "超速"),
		ENUM_AID_TYPE_LANECHANGE(10, "变道"),
		ENUM_AID_TYPE_TURNAROUND(11, "掉头"),
		ENUM_AID_TYPE_VEHICLE_OCCUPANCY_NONVEHICLE(12, "机动车占用非机动车位"),
		ENUM_AID_TYPE_GASSER(13, "加塞"),
		ENUM_AID_TYPE_ROADBLOCK(14, "路障"),
		ENUM_AID_TYPE_CONSTRUCTION(15, "施工"),
		ENUM_AID_TYPE_TRAFFIC_ACCIDENT(16, "交通事故检测（交通事故目前先做车车事故，追尾、剐蹭等算法判断车与车之间路径有交叉，其他车辆绕行则报警）"),
		ENUM_AID_TYPE_PARALLEL_PARKING(17, "侧方位停车检测"),
		ENUM_AID_TYPE_FOG_DETECTION(18, "浓雾检测"),
		ENUM_AID_TYPE_OCCUPY_EMERGENCY_LANE(19, "占用紧急车道"),
		ENUM_AID_TYPE_CONFLAGRATION(20, "火灾"),
		ENUM_AID_TYPE_TFS_MANUAL_TRIGGER(21, "手动违章取证事件"),
		ENUM_AID_TYPE_LOADING_DOCK_TRIGGER_UPLOAD(22, "月台触发上传"),
		ENUM_AID_TYPE_OCCUPY_OVERTAKING_LANE(23, "占用超车道"),
		ENUM_AID_TYPE_PROHIBITION_MARK_VIOLATION(24, "违反禁令标志"),
		ENUM_AID_TYPE_CHECK_POINT(25, "卡口"),
		ENUM_AID_TYPE_SUDDEN_SPEED_DROP(26, "速度骤降"),
		ENUM_AID_TYPE_SLOW_MOVING(27, "车辆缓行"),
		ENUM_AID_TYPE_NOT_KEEP_DISTANCE(28, "未保持车距"),
		ENUM_AID_TYPE_NOT_SLOW_ZEBRA_CROSSING(29, "斑马线未减速"),
		ENUM_AID_TYPE_OVER_TAKE_RIGHT_SIDE(30, "右侧超车"),
		ENUM_AID_TYPE_LOW_SPEED(31, "机动车低速行驶"),
		ENUM_AID_TYPE_DRAG_RACING(32, "飙车"),
		ENUM_AID_TYPE_CHANGE_LANE_CONTINUOUSLY(33, "连续变道"),
		ENUM_AID_TYPE_S_SHARP_DRIVING(34, "蛇形行驶"),
		ENUM_AID_TYPE_LARGE_VEHICLE_OCCUPY_LINE(35, "大车占道"),
		ENUM_AID_TYPE_OBSTACLE(36, "障碍物"),


		UNKNOWN(-1, "未知");

		private final int value;
		private final String desc;

		public static EventType fromValue(int value) {
			for (EventType type : EventType.values()) {
				if (type.value == value) {
					return type;
				}
			}
			log.warn("未找到事件类型 value:{}", value);
			return UNKNOWN;
		}
	}
}
