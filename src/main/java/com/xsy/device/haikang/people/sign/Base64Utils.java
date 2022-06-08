package com.xsy.device.haikang.people.sign;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import sun.misc.BASE64Encoder;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Base64工具类
 *
 * @author yzh
 * @version 2019-8-06
 */
public class Base64Utils {

    // 文件保存目录相对路径
    private static String basePath = "upload";

    /**
     * 字符串转base64
     *
     * @param text
     * @return
     */
    public static String encoder(String text) {
        final BASE64Encoder encoder = new BASE64Encoder();
        final byte[] textByte = text.getBytes(StandardCharsets.UTF_8);
        return encoder.encode(textByte);
    }

    /**
     * 图片转为Base64字节码
     *
     * @param path 图片路径
     * @return 返回base64字节码
     */
    public static String imageToBase64(String path) {
        byte[] data = null;
        try {
            InputStream in = new FileInputStream(path);
            data = new byte[in.available()];
            in.read(data);
            in.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Base64 base64 = new Base64();
        return base64.encodeToString(data);
    }


    /**
     * base64字符串转byte流
     *
     * @param base64Str
     * @return
     */
    public static ByteArrayInputStream base64ToImageInputStream(String base64Str) {
        if (base64Str == null) {
            return null;
        }
        Base64 base64 = new Base64();
        try {
            byte[] bytes = base64.decodeBase64(base64Str);
            for (int i = 0; i < bytes.length; ++i) {
                if (bytes[i] < 0) {
                    bytes[i] += 256;
                }
            }
            ByteArrayInputStream inputStream = new ByteArrayInputStream(bytes);
            return inputStream;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    /**
     * Base64字节码转图片 默认保存为jpg格式
     *
     * @param base64Str base64字符串
     * @param path      存储绝对路径
     * @return 返回true或者false
     */
    public static String base64ToImage(String base64Str, String path) {
        if (StringUtils.isBlank(base64Str)) {
            return null;
        }
        base64Str = base64Str.replace("data:image/jpeg;base64,", "").replace("data:image/png;base64,", "");
        Base64 base64 = new Base64();
        try {
            byte[] bytes = base64.decodeBase64(base64Str);
            for (int i = 0; i < bytes.length; ++i) {
                if (bytes[i] < 0) {
                    bytes[i] += 256;
                }
            }
            // 文件保存目录路径
            File uploadedFile = new File(path);
            if (!uploadedFile.getParentFile().exists()) {
                uploadedFile.getParentFile().mkdirs();
            }
            OutputStream out = new FileOutputStream(path);
            out.write(bytes);
            out.flush();
            out.close();
            return path;
        } catch (Exception e) {
            return null;
        }
    }
}
