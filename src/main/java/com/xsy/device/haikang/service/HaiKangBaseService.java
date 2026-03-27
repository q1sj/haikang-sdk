package com.xsy.device.haikang.service;

import com.sun.jna.Pointer;
import com.xsy.device.config.DeviceConfigService;
import com.xsy.device.config.DeviceException;
import com.xsy.device.config.DeviceTypeEnum;
import com.xsy.device.haikang.config.HaiKangBaseDeviceConfig;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfig;
import com.xsy.device.haikang.config.HaiKangCarDeviceConfigs;
import com.xsy.device.haikang.config.HaiKangCommonDeviceConfigs;
import com.xsy.device.haikang.enums.HaiKangErrorCodeEnum;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import com.xsy.device.haikang.sdk.lib.Module;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author Q1sj
 * @date 2026/3/26 上午9:13
 */
@Slf4j
public abstract class HaiKangBaseService implements DeviceConfigService<HaiKangBaseDeviceConfig>, HCNetSDK.FMSGCallBack_V31 {
	@Override
	public Class<HaiKangBaseDeviceConfig> getConfigClass() {
		return HaiKangBaseDeviceConfig.class;
	}

	@Override
	public void login(HaiKangBaseDeviceConfig config) throws DeviceException {
		log.info("海康设备登录:{}", config);
		// 如果配置缓存中存在,且登录句柄不为空的 说明之前已经登录 需要退出旧设备
		HaiKangBaseDeviceConfig oldConfig = HaiKangCommonDeviceConfigs.get(config.getIp(), config.getPort());
		if (oldConfig != null && oldConfig.getUserId() != null) {
			log.warn("{}:{} 已登录,重新登陆", config.getIp(), config.getPort());
			logout(config);
		}
		HaiKangCommonDeviceConfigs.add(config);
		// 注册
		String ip = config.getIp();
		Integer port = config.getPort();
		int userId = Module.register(ip, config.getUsername(), config.getPassword(), port.shortValue());
		config.setUserId(userId);
		if (userId == Module.REGISTER_FAIL_USER_ID) {
			int code = HCNetSDK.INSTANCE.NET_DVR_GetLastError();
			HaiKangErrorCodeEnum errorCodeEnum = HaiKangErrorCodeEnum.getByCode(code);
			throw new DeviceException(ip + ":" + port + "注册失败 error:" + code + " " + errorCodeEnum.desc);
		}
		// 布防
		int armedHandle = Module.setArmed(userId);
		config.setArmedHandle(armedHandle);
		config.setOnline(true);
	}

	@Override
	public void logout(HaiKangBaseDeviceConfig config) throws DeviceException {
		log.info("海康设备登出:{}", config);
		String ip = config.getIp();
		Integer port = config.getPort();
		config = HaiKangCommonDeviceConfigs.get(ip, port);
		if (config == null) {
			log.warn("登出时:{}:{}配置不存在", ip, port);
			return;
		}
		// 撤防
		Module.closeArmed(config.getArmedHandle());
		config.setArmedHandle(null);
		// 登出
		Module.logout(config.getUserId());
		config.setUserId(null);
		HaiKangCommonDeviceConfigs.remove(config);
	}

	public abstract List<Integer> supportedCommands();
}
