package com.tist.util;

import org.apache.commons.lang.StringUtils;

import com.tist.crypt.Aes128Crypt;
import com.tist.util.exception.EncryptedDataExpiredException;

/**
 * 系統傳遞參數給自己使用的加解密工具，不考慮singleton模式，因為不需要把這種工作集中在一個instance上，目前純粹只是要管理加解密的鑰匙
 * 
 * @author Franky
 */
public class CryptUtils {

    private static final String KEY = "台灣資服科技股份有限公司";
    private static final int KEY_SIZE = 128;
    private static final String IV = "04-37020500";

    public static final long EXPIRED_TIME = 1800000L;

    private CryptUtils() {

    }

    /**
     * 加密
     * 
     * @param data
     *            要加密的字串
     * @return
     */
    public static String encrypt(String data) {
        Aes128Crypt crypt = new Aes128Crypt(KEY, KEY_SIZE, IV);
        return crypt.encrypt(data);
    }

    /**
     * 加料加密，data 的前面加上系統時戳+,之後再加密
     * 
     * @param data
     * @return
     */
    public static String encryptWithSalt(String data) {
        String source = String.format("%d,%s", System.currentTimeMillis(), data);
        return encrypt(source);
    }

    /**
     * 解密
     * 
     * @param data
     *            要解密的內容
     * @return
     */
    public static String decrypt(String data) {
        Aes128Crypt crypt = new Aes128Crypt(KEY, KEY_SIZE, IV);
        return crypt.decrypt(data);
    }

    /**
     * 加料解密
     * 
     * @param data
     * @return
     */
    public static String decryptWithSalt(String data) {
        String decrypted = decrypt(data);
        long time = Long.parseLong(StringUtils.substringBefore(decrypted, ","));
        String decode = StringUtils.substringAfter(decrypted, ",");
        if ((System.currentTimeMillis() - time) > EXPIRED_TIME) {
            throw new EncryptedDataExpiredException("資料已過有效期");
        }
        return decode;
    }

}
