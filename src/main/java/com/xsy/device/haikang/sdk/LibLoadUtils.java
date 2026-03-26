package com.xsy.device.haikang.sdk;

import com.sun.jna.Native;
import com.xsy.device.config.DeviceException;
import com.xsy.device.haikang.sdk.lib.HCNetSDK;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/**
 * @author Q1sj
 * @date 2022.7.22 9:39
 */
@Slf4j
public class LibLoadUtils {
    private static final String RESOURCES_LINUX_64_LIBS_PATH_PREFIX = "/linux64";
    private static final String RESOURCES_LINUX_ARM_64_LIBS_PATH_PREFIX = "/linux-arm64";
    private static final String COPY_TO_LINUX_64_LIBS_PATH_PREFIX = "/usr/lib64";
    private static final String[] LINUX_64_LIBS_PATH = {
            "/HCNetSDKCom/libanalyzedata.so",
            "/HCNetSDKCom/libAudioIntercom.so",
            "/HCNetSDKCom/libAudioProcess.so",
            "/HCNetSDKCom/libAudioRender.so",
            "/HCNetSDKCom/libHCAlarm.so",
            "/HCNetSDKCom/libHCCoreDevCfg.so",
            "/HCNetSDKCom/libHCDisplay.so",
            "/HCNetSDKCom/libHCGeneralCfgMgr.so",
            "/HCNetSDKCom/libHCIndustry.so",
            "/HCNetSDKCom/libHCPlayBack.so",
            "/HCNetSDKCom/libHCPreview.so",
            "/HCNetSDKCom/libHCVoiceTalk.so",
            "/HCNetSDKCom/libiconv.so.2",
            "/HCNetSDKCom/libiconv2.so",
            "/HCNetSDKCom/libopenal.so",
            "/HCNetSDKCom/libStreamTransClient.so",
            "/HCNetSDKCom/libSuperRender.so",
            "/HCNetSDKCom/libSystemTransform.so",
            "/HCNetSDK_Log_Switch.xml",
            "/libAudioProcess.so",
            "/libAudioRender.so",
            "/libColorSpace.so",
            "/libcrypto.so",
            "/libcrypto.so.1.0.0",
            "/libcrypto.so.3",
            "/libHCCore.so",
            "/libhcnetsdk.so",
            "/libhpr.so",
            "/libHXVA.so",
            "/libNPQos.so",
            "/libopenal.so.1",
            "/libPlayCtrl.so",
            "/libssl.so",
            "/libssl.so.3",
            "/libSuperRender.so",
            "/libz.so",
    };

    private static final String RESOURCES_WIN_64_LIBS_PATH_PREFIX = "/win32-x86-64";
    private static final String COPY_TO_WIN_64_LIBS_PATH_PREFIX = System.getProperty("java.io.tmpdir") + "win32-x86-64";
    private static final String[] LINUX_64_ARM_LIBS_PATH = {
            "/HCNetSDKCom/libanalyzedata.so",
            "/HCNetSDKCom/libAudioIntercom.so",
            "/HCNetSDKCom/libAudioProcess.so",
            "/HCNetSDKCom/libAudioRender.so",
            "/HCNetSDKCom/libHCAlarm.so",
            "/HCNetSDKCom/libHCCoreDevCfg.so",
            "/HCNetSDKCom/libHCDisplay.so",
            "/HCNetSDKCom/libHCGeneralCfgMgr.so",
            "/HCNetSDKCom/libHCIndustry.so",
            "/HCNetSDKCom/libHCPlayBack.so",
            "/HCNetSDKCom/libHCPreview.so",
            "/HCNetSDKCom/libHCVoiceTalk.so",
            "/HCNetSDKCom/libiconv.so.2",
            "/HCNetSDKCom/libopenal.so",
            "/HCNetSDKCom/libStreamTransClient.so",
            "/HCNetSDKCom/libSystemTransform.so",
            "/HCNetSDK_Log_Switch.xml",
            "/libAudioProcess.so",
            "/libAudioRender.so",
            "/libColorSpace.so",
            "/libcrypto.so",
            "/libcrypto.so.1.1",
            "/libcrypto.so.3",
            "/libHCCore.so",
            "/libhcnetsdk.so",
            "/libhpr.so",
            "/libHXVA.so",
            "/libNPQos.so",
            "/libopenal.so",
            "/libopenal.so.1",
            "/libPlayCtrl.so",
            "/libssl.so",
            "/libssl.so.1.1",
            "/libssl.so.3",
            "/libSuperRender.so",
            "/libz.so",

};
    private static final String[] WIN_64_LIBS_PATH = {
            "/AudioProcess.dll",
            "/AudioRender.dll",
            "/ClientDemo.exe",
            "/ClientDemoDll/calib.dll",
            "/ClientDemoDll/iconv.dll",
            "/ClientDemoDll/libcrypto-1_1-x64.dll",
            "/ClientDemoDll/libssl-1_1-x64.dll",
            "/ClientDemoDll/libxml2.dll",
            "/ClientDemoDll/ReadMe.txt",
            "/ClientDemoDll/zlib1.dll",
            "/DemoLocalCfg.json",
            "/DeviceCfg.json",
            "/GdiPlus.dll",
            "/GdiPlus.lib",
            "/HCCore.dll",
            "/HCCore.lib",
            "/HCNetSDK.dll",
            "/HCNetSDK.lib",
            "/HCNetSDKCom/AnalyzeData.dll",
            "/HCNetSDKCom/AudioIntercom.dll",
            "/HCNetSDKCom/AudioProcess.dll",
            "/HCNetSDKCom/AudioRender.dll",
            "/HCNetSDKCom/HCAlarm.dll",
            "/HCNetSDKCom/HCAlarm.lib",
            "/HCNetSDKCom/HCCoreDevCfg.dll",
            "/HCNetSDKCom/HCDisplay.dll",
            "/HCNetSDKCom/HCGeneralCfgMgr.dll",
            "/HCNetSDKCom/HCGeneralCfgMgr.lib",
            "/HCNetSDKCom/HCIndustry.dll",
            "/HCNetSDKCom/HCPlayBack.dll",
            "/HCNetSDKCom/HCPreview.dll",
            "/HCNetSDKCom/HCPreview.lib",
            "/HCNetSDKCom/HCVoiceTalk.dll",
            "/HCNetSDKCom/libiconv2.dll",
            "/HCNetSDKCom/OpenAL32.dll",
            "/HCNetSDKCom/StreamTransClient.dll",
            "/HCNetSDKCom/SystemTransform.dll",
            "/hlog.dll",
            "/HmMerge.dll",
            "/hpr.dll",
            "/HXVA.dll",
            "/libcrypto-3-x64.dll",
            "/libeay32.dll",
            "/libmmd.dll",
            "/libssl-3-x64.dll",
            "/LocalSensorAdd.dat",
            "/LocalXml.zip",
            "/MP_Render.dll",
            "/NPQos.dll",
            "/OpenAL32.dll",
            "/PlayCtrl.dll",
            "/PlayCtrl.lib",
            "/ssleay32.dll",
            "/SuperRender.dll",
            "/YUVProcess.dll",
            "/zlib1.dll",
    };

    /*public static void main(String[] args) {
        HCNetSDK sdk = load();
        Module.init();
        Module.setSDKLocalCfg();
    }*/

    public static HCNetSDK load() {
        String osName = System.getProperty("os.name").toLowerCase();
        String osArch = System.getProperty("os.arch");
        log.info("os.name:{} os.arch:{}", osName, osArch);
        if (osName.startsWith("win")) {
            for (String path : WIN_64_LIBS_PATH) {
                try {
                    copyLib(COPY_TO_WIN_64_LIBS_PATH_PREFIX + path, RESOURCES_WIN_64_LIBS_PATH_PREFIX + path);
                } catch (IOException e) {
                    throw new DeviceException("sdk" + path + "拷贝失败", e);
                }
            }
            // class.getResourceAsStream方法只支持 / 分隔符,Native.loadLibrary只支持 \\ 分隔符
            String name = COPY_TO_WIN_64_LIBS_PATH_PREFIX.replace("/", "\\") + "\\HCNetSDK";
            return (HCNetSDK) Native.loadLibrary(name, HCNetSDK.class);
        } else if (osName.startsWith("linux")) {
            if (osArch.contains("x86_64") || osArch.contains("amd64")) {
                for (String path : LINUX_64_LIBS_PATH) {
                    try {
                        copyLib(COPY_TO_LINUX_64_LIBS_PATH_PREFIX + path, RESOURCES_LINUX_64_LIBS_PATH_PREFIX + path);
                    } catch (IOException e) {
                        throw new DeviceException("sdk" + path + "拷贝失败", e);
                    }
                }
            } else if (osArch.contains("aarch64")) {
                for (String path : LINUX_64_ARM_LIBS_PATH) {
                    try {
                        copyLib(COPY_TO_LINUX_64_LIBS_PATH_PREFIX + path, RESOURCES_LINUX_ARM_64_LIBS_PATH_PREFIX + path);
                    } catch (IOException e) {
                        throw new DeviceException("sdk" + path + "拷贝失败", e);
                    }
                }
            } else {
                throw new DeviceException("不支持的操作系统:" + osName + osArch);
            }
            return (HCNetSDK) Native.loadLibrary("hcnetsdk", HCNetSDK.class);
        }
        throw new DeviceException("不支持的操作系统:" + osName + osArch);
    }

    public static File copyLib(String fileName, String sourcePath) throws IOException {
        InputStream in = LibLoadUtils.class.getResourceAsStream(sourcePath);
        byte[] buffer = new byte[1024];
        File temp = new File(fileName);
        // 文件已存在 不用拷贝
        if (temp.exists() && temp.length() == in.available()) {
            log.debug("{}已存在 不拷贝", fileName);
            return temp;
        }
        log.debug("resources:{} 拷贝到 {}", sourcePath, fileName);
        // 父目录是否存在
        if (!temp.getParentFile().exists()) {
            temp.getParentFile().mkdirs();
        }
        FileOutputStream fos = new FileOutputStream(temp);
        int read = -1;
        while ((read = in.read(buffer)) != -1) {
            fos.write(buffer, 0, read);
        }
        fos.close();
        in.close();
        return temp;
    }
}
