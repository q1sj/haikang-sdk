package com.xsy.device.haikang.enums;

import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import lombok.AllArgsConstructor;

import java.util.HashMap;
import java.util.Map;

/**
 * @author Q1sj
 * @date 2022.8.4 11:23
 */
@AllArgsConstructor
public enum HaiKangErrorCodeEnum {
    //
    NET_DVR_NOERROR(0, "没有错误"),
    NET_DVR_PASSWORD_ERROR(1, "用户名密码错误注册时输入的用户名或者密码错误"),
    NET_DVR_NOENOUGHPRI(2, "权限不足该注册用户没有权限执行当前对设备的操作，可以与远程用户参数配置做对比"),
    NET_DVR_NOINIT(3, "SDK 未初始化"),
    NET_DVR_CHANNEL_ERROR(4, "通道号错误设备没有对应的通道号"),
    NET_DVR_OVER_MAXLINK(5, "连接到设备的用户个数超过最大"),
    NET_DVR_VERSIONNOMATCH(6, "版本不匹配 SDK和设备的版本不匹配"),
    NET_DVR_NETWORK_FAIL_CONNECT(7, "连接设备失败设备不在线或网络原因引起的连接超时等"),
    NET_DVR_NETWORK_SEND_ERROR(8, "向设备发送失败"),
    NET_DVR_NETWORK_RECV_ERROR(9, "从设备接收数据失败"),
    NET_DVR_NETWORK_RECV_TIMEOUT(10, "从设备接收数据超时"),
    NET_DVR_NETWORK_ERRORDATA(11, "传送的数据有误发送给设备或者从设备接收到的数据错误，如远程参数配置时输入设备不支持的值"),
    NET_DVR_ORDER_ERROR(12, "调用次序错误"),
    NET_DVR_OPERNOPERMIT(13, "无此权限"),
    NET_DVR_COMMANDTIMEOUT(14, "设备命令执行超时"),
    NET_DVR_ERRORSERIALPORT(15, "串口号错误指定的设备串口号不存在"),
    NET_DVR_ERRORALARMPORT(16, "报警端口错误指定的设备报警输出端口不存在"),
    NET_DVR_PARAMETER_ERROR(17, "参数错误 SDK接口中给入的输入或输出参数为空"),
    NET_DVR_CHAN_EXCEPTION(18, "设备通道处于错误状态"),
    NET_DVR_NODISK(19, "设备无硬盘当设备无硬盘时，对设备的录像文件、 硬盘配置等操作失败"),
    NET_DVR_ERRORDISKNUM(20, "硬盘号错误当对设备进行硬盘管理操作时，指定的硬盘号不存在时返回该错误"),
    NET_DVR_DISK_FULL(21, "设备硬盘满"),
    NET_DVR_DISK_ERROR(22, "设备硬盘出错"),
    NET_DVR_NOSUPPORT(23, "设备不支持"),
    NET_DVR_BUSY(24, "设备忙"),
    NET_DVR_MODIFY_FAIL(25, "设备修改不成功"),
    NET_DVR_PASSWORD_FORMAT_ERROR(26, "密码输入格式不正确"),
    NET_DVR_DISK_FORMATING(27, "硬盘正在格式化，不能启动操作"),
    NET_DVR_DVRNORESOURCE(28, "设备资源不足"),
    NET_DVR_DVROPRATEFAILED(29, "设备操作失败"),
    NET_DVR_OPENHOSTSOUND_FAIL(30, "语音对讲、语音广播操作中采集本地音频或打开音频输出失败"),
    NET_DVR_DVRVOICEOPENED(31, " 设备语音对讲被占用"),
    NET_DVR_TIMEINPUTERROR(32, "时间输入不正确"),
    NET_DVR_NOSPECFILE(33, " 回放时设备没有指定的文件"),
    NET_DVR_CREATEFILE_ERROR(34, "创建文件出错本地录像、保存图片、获取配置文件和远程下载录像时创建文件失败"),
    NET_DVR_FILEOPENFAIL(35, " 打开文件出错设置配置文件、设备升级、上传审讯文件时打开文件失败"),
    NET_DVR_OPERNOTFINISH(36, " 上次的操作还没有完成"),
    NET_DVR_GETPLAYTIMEFAIL(37, " 获取当前播放的时间出错"),
    NET_DVR_PLAYFAIL(38, " 播放出错"),
    NET_DVR_FILEFORMAT_ERROR(39, "文件格式不正确"),
    NET_DVR_DIR_ERROR(40, "路径错误"),
    NET_DVR_ALLOC_RESOURCE_ERROR(41, "SDK 资源分配错误"),
    NET_DVR_AUDIO_MODE_ERROR(42, "声卡模式错误当前打开声音播放模式与实际设置的模式不符出错"),
    NET_DVR_NOENOUGH_BUF(43, "缓冲区太小接收设备数据的缓冲区或存放图片缓冲区不足"),
    NET_DVR_CREATESOCKET_ERROR(44, "创建 SOCKET 出错"),
    NET_DVR_SETSOCKET_ERROR(45, " 设置 SOCKET 出错"),
    NET_DVR_MAX_NUM(46, "个数达到最大分配的注册连接数、预览连接数超过SDK 支持的最大数"),
    NET_DVR_USERNOTEXIST(47, "用户不存在注册的用户 ID 已注销或不可用"),
    NET_DVR_WRITEFLASHERROR(48, "写 FLASH 出错设备升级时写 FLASH 失败"),
    NET_DVR_UPGRADEFAIL(49, " 设备升级失败网络或升级文件语言不匹配等原因升级失败"),
    NET_DVR_CARDHAVEINIT(50, " 解码卡已经初始化过"),
    NET_DVR_PLAYERFAILED(51, " 调用播放库中某个函数失败"),
    NET_DVR_MAX_USERNUM(52, " 登录设备的用户数达到最大"),
    NET_DVR_GETLOCALIPANDMACFAIL(53, "获得本地 PC 的 IP 地址或物理地址失败"),
    NET_DVR_NOENCODEING(54, "设备该通道没有启动编码"),
    NET_DVR_IPMISMATCH(55, "IP 地址不匹配"),
    NET_DVR_MACMISMATCH(56, " MAC 地址不匹配"),
    NET_DVR_UPGRADELANGMISMATCH(57, "升级文件语言不匹配"),
    NET_DVR_MAX_PLAYERPORT(58, "播放器路数达到最大"),
    NET_DVR_NOSPACEBACKUP(59, "备份设备中没有足够空间进行备份"),
    NET_DVR_NODEVICEBACKUP(60, " 没有找到指定的备份设备"),
    NET_DVR_PICTURE_BITS_ERROR(61, "图像素位数不符，限 24 色"),
    NET_DVR_PICTURE_DIMENSION_ERROR(62, "图片高*宽超限，限 128*256"),
    NET_DVR_PICTURE_SIZ_ERROR(63, " 图片大小超限，限 100K"),
    NET_DVR_LOADPLAYERSDKFAILED(64, "载入当前目录下 Player Sdk 出错"),
    NET_DVR_LOADPLAYERSDKPROC_ERROR(65, " 找不到 Player Sdk 中某个函数入口"),
    NET_DVR_LOADDSSDKFAILED(66, " 载入当前目录下 DSsdk 出错"),
    NET_DVR_LOADDSSDKPROC_ERROR(67, " 找不到 DsSdk 中某个函数入口"),
    NET_DVR_DSSDK_ERROR(68, " 调用硬解码库 DsSdk 中某个函数失败"),
    NET_DVR_VOICEMONOPOLIZE(69, "  声卡被独占"),
    NET_DVR_JOINMULTICASTFAILED(70, "  加入多播组失败"),
    NET_DVR_CREATEDIR_ERROR(71, " 建立日志文件目录失败"),
    NET_DVR_BINDSOCKET_ERROR(72, " 绑定套接字失败"),
    NET_DVR_SOCKETCLOSE_ERROR(73, " socket 连接中断，此错误通常是由于连接中断或目的地不可达"),
    NET_DVR_USERID_ISUSING(74, "  注销时用户 ID 正在进行某操作"),
    NET_DVR_SOCKETLISTEN_ERROR(75, "  监听失败"),
    NET_DVR_PROGRAM_EXCEPTION(76, "  程序异常"),
    NET_DVR_WRITEFILE_FAILED(77, "  写文件失败本地录像、远程下载录像、下载图片等操作时写文件失败"),
    NET_DVR_FORMAT_READONLY(78, "  禁止格式化只读硬盘"),
    NET_DVR_WITHSAMEUSERNAME(79, " 远程用户配置结构中存在相同的用户名"),
    NET_DVR_DEVICETYPE_ERROR(80, "  导入参数时设备型号不匹配"),
    NET_DVR_LANGUAGE_ERROR(81, "  导入参数时语言不匹配"),
    NET_DVR_PARAVERSION_ERROR(82, "  导入参数时软件版本不匹配"),
    NET_DVR_IPCHAN_NOTALIVE(83, " 预览时外接 IP 通道不在线"),
    NET_DVR_RTSP_SDK_ERROR(84, "  加载标准协议通讯库 StreamTransClient 失败"),
    NET_DVR_CONVERT_SDK_ERROR(85, "  加载转封装库失败"),
    NET_DVR_IPC_COUNT_OVERFLOW(86, " 超出最大的 IP 接入通道数"),
    NET_DVR_MAX_ADD_NUM(87, " 添加录像标签或者其他操作超出最多支持的个数"),
    NET_DVR_PARAMMODE_ERROR(88, " 图像增强仪，参数模式错误（用于硬件设置时，客户端进行软件设置时错误值"),
    NET_DVR_CODESPITTER_OFFLINE(89, " 码分器不在线"),
    NET_DVR_BACKUP_COPYING(90, " 设备正在备份"),
    NET_DVR_CHAN_NOTSUPPORT(91, "  通道不支持该操作"),
    NET_DVR_CALLINEINVALID(92, " 高度线位置太集中或长度线不够倾斜"),
    NET_DVR_CALCANCELCONFLICT(93, " 取消标定冲突，如果设置了规则及全局的实际大小尺寸过滤"),
    NET_DVR_CALPOINTOUTRANGE(94, " 标定点超出范围"),
    NET_DVR_FILTERRECTINVALID(95, " 尺寸过滤器不符合要求"),
    NET_DVR_DDNS_DEVOFFLINE(96, " 设备没有注册到 ddns 上"),
    NET_DVR_DDNS_INTER_ERROR(97, " DDNS 服务器内部错误"),
    NET_DVR_INTERCOM_SDK_ERROR(100, "  加载当前目录下的语音对讲库失败"),
    NET_DVR_NO_CURRENT_UPDATEFILE(101, "  没有正确的升级包"),
    NET_DVR_USER_NOT_SUCC_LOGIN(102, "  用户还没登录成功"),
    NET_DVR_USE_LOG_SWITCH_FILE(103, " 正在使用日志开关文件"),
    NET_DVR_POOL_PORT_EXHAUST(104, " 端口池中用于绑定的端口已耗尽"),
    NET_DVR_PACKET_TYPE_NOT_SUPPORT(105, " 码流封装格式错误"),
    NET_DVR_IPPARA_IPID_ERROR(106, " IP 接入配置时 IPID 有误"),
    NET_DVR_LOAD_HCPREVIEW_SDK_ERROR(107, " 预览组件加载失败"),
    NET_DVR_LOAD_HCVOICETALK_SDK_ERROR(108, " 语音组件加载失败"),
    NET_DVR_LOAD_HCALARM_SDK_ERROR(109, " 报警组件加载失败"),
    NET_DVR_LOAD_HCPLAYBACK_SDK_ERROR(110, "回放组件加载失败"),
    NET_DVR_LOAD_HCDISPLAY_SDK_ERROR(111, "显示组件加载失败"),
    NET_DVR_LOAD_HCINDUSTRY_SDK_ERROR(112, "行业应用组件加载失败"),
    NET_DVR_LOAD_HCGENERALCFGMGR_SDK_ERROR(113, "通用配置管理组件加载失败"),
    NET_DVR_CORE_VER_MISMATCH(121, "单独加载组件时，组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCPREVIEW(122, "预览组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCVOICETALK(123, "语音组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCALARM(124, "报警组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCPLAYBACK(125, "回放组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCDISPLAY(126, "显示组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCINDUSTRY(127, " 行业应用组件与 core 版本不匹配"),
    NET_DVR_CORE_VER_MISMATCH_HCGENERALCFGMGR(128, "通用配置管理组件与 core 版本不匹配"),
    NET_DVR_COM_VER_MISMATCH_HCPREVIEW(136, "预览组件与 HCNetSDK 版本不匹配"),
    NET_DVR_COM_VER_MISMATCH_HCVOICETALK(137, "语音组件与 HCNetSDK 版本不匹配"),
    NET_DVR_COM_VER_MISMATCH_HCALARM(138, "报警组件与 HCNetSDK 版本不匹配"),
    NET_DVR_COM_VER_MISMATCH_HCPLAYBACK(139, "回放组件与 HCNetSDK 版本不匹"),
    NET_DVR_COM_VER_MISMATCH_HCDISPLAY(140, "显示组件与 HCNetSDK 版本不匹配"),
    NET_DVR_COM_VER_MISMATCH_HCINDUSTRY(141, "行业应用组件与 HCNetSDK 版本不匹配"),
    NET_DVR_COM_VER_MISMATCH_HCGENERALCFGMGR(142, "通用配置管理组件与 HCNetSDK 版本不匹配"),
    NET_DVR_ALIAS_DUPLICATE(150, "别名重复（EasyDDNS 的配置）"),
    NET_DVR_USERNAME_NOT_EXIST(152, "用户名不存在（V5.1.7~V5.3.1 版本的 IPC、IPD 的错误码"),
    NET_ERR_USERNAME_LOCKED(153, "用户名被锁定"),
    NET_DVR_INVALID_USERID(154, "无效用户 ID"),
    NET_DVR_LOW_LOGIN_VERSION(155, "登录版本低"),
    NET_DVR_LOAD_LIBEAY32_DLL_ERROR(156, "加载 libeay32.dll 库失败"),
    NET_DVR_LOAD_SSLEAY32_DLL_ERROR(157, "加载 ssleay32.dll 库失败"),
    NET_DVR_TEST_SERVER_FAIL_CONNECT(165, "连接测试服务器失败"),
    NET_DVR_DEV_NET_OVERFLOW(800, "网络流量超过设备能力上限"),
    NET_DVR_STATUS_RECORDFILE_WRITING_NOT_LOCK(801, "录像文件在录像，无法被锁定"),
    NET_DVR_STATUS_CANT_FORMAT_LITTLE_DISK(802, "由于硬盘太小无法格式化"),
    NET_SDK_ERR_CHAN_AUDIO_BIND(821, "通道未绑定或绑定语音对讲失败"),
    NET_DVR_N_PLUS_ONE_MODE(822, "设备当前处于 N+1 模式，不支持设置云存储"),
    NET_DVR_CLOUD_STORAGE_OPENED(823, "云存储模式已开启"),
    NET_DVR_CHECK_PASSWORD_MISTAKE_ERROR(834, "校验密码错误NET_DVR_LOAD_HCPLAYBACK_SDK_ERROR 110 回放组件加载失败"),
    UNKNOWN(-1, "未收入的异常 请查阅海康sdk官方文档");
    public final int code;
    public final String desc;
    private static Map<Integer, HaiKangErrorCodeEnum> cache = new HashMap<>();

    static {
        for (HaiKangErrorCodeEnum value : values()) {
            cache.put(value.code, value);
        }
    }

    @Override
    public String toString() {
        return "HaiKangErrorCodeEnum{" +
                "code=" + code +
                ", desc='" + desc + '\'' +
                '}';
    }

    public static HaiKangErrorCodeEnum getByCode(int code) {
        return cache.getOrDefault(code, UNKNOWN);
    }
}
