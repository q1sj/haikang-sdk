package com.xsy.device.haikang.people.sign;




import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 签名工具
 *
 * @author Q1sj
 * @date 2021.5.26 14:41
 */
public class SignatureUtils {

    private static final String SYMBOLS = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final Random RANDOM = new SecureRandom();

    /**
     * 生成签名
     *
     * @param data 请求参数
     * @param key
     * @return 加密后签名
     */
    public static String generateSignature(Map<String, Object> data, String key) {
        // 参数排序
        Set<String> keySet = data.keySet();
        String[] keyArray = keySet.toArray(new String[0]);
        Arrays.sort(keyArray);

        StringBuilder sb = new StringBuilder();
        for (String k : keyArray) {
            // 参数筛选
            String s;
            if (data.get(k) != null && (s = parameterFilter(data.get(k).toString())).length() > 0) {
                // 参数拼接
                sb.append(k).append("=").append(s).append("&");
            }
        }
        // API密钥拼接
        sb.append("key=").append(key);
        // 签名
        return md5(sb.toString());
    }

    /**
     * 验签
     *
     * @param signature
     * @param httpMessage
     * @return
     */
    public static boolean valid(String signature, String key, HttpMessage httpMessage) {
        String s = SignatureHttpMessageBuilder.body(httpMessage).buildRequest(key).getSignature();
        return s.equals(signature);
    }

    /**
     * 获取随机字符串 Nonce Str
     *
     * @return String 随机字符串
     */
    public static String generateNonceStr() {
        return generateNonceStr(32);
    }

    public static String generateNonceStr(int length) {
        char[] nonceChars = new char[length];
        for (int index = 0; index < nonceChars.length; ++index) {
            nonceChars[index] = SYMBOLS.charAt(RANDOM.nextInt(SYMBOLS.length()));
        }
        return new String(nonceChars);
    }

    /**
     * 生成报文发起时间
     *
     * @return
     */
    public static String generateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        return sdf.format(new Date());
    }

    /**
     * 生成 MD5
     *
     * @param data 待处理数据
     * @return MD5结果
     */
    public static String md5(String data) {
        MessageDigest md = null;
        try {
            md = MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        byte[] array = md.digest(data.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte item : array) {
            sb.append(Integer.toHexString((item & 0xFF) | 0x100), 1, 3);
        }
        return sb.toString().toUpperCase();
    }

    /**
     * 对于需加签业务参数的值，
     * 无须补齐位数，并截断两端空白字符。空白字符，指空格（0x20）、制表
     * (0x09)、回车(0x0d)、换行(0x0a)四个字符。如加签业务参数没有在报
     * 文中出现，或其值为全空白（即截断两端空白字符后长度为0），则拼接
     * 签名要素串时忽略该加签业务要素。
     *
     * @param str
     * @return
     */
    private static String parameterFilter(String str) {
        char[] value = str.toCharArray();
        int len = value.length;
        int st = 0;
        char[] val = value;    /* avoid getfield opcode */

        while ((st < len) && isReplace(val[st])) {
            st++;
        }
        while ((st < len) && isReplace(val[len - 1])) {
            len--;
        }
        return ((st > 0) || (len < value.length)) ? str.substring(st, len) : str;
    }

    private static boolean isReplace(char c) {
        return c == (char) 0x20 || c == (char) 0x09 || c == (char) 0x0d || c == (char) 0x0a || c == (char) 0;
    }

}
