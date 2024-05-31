package com.tist.crypt;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * AES123加解密參考<a href="http://magiclen.org/aes/">http://magiclen.org/aes/</a>
 * ，一等一科技的EIP也是 使用一樣的演算法
 * 
 * @author Franky
 */
public class Aes128Crypt {

    private static final IvParameterSpec DEFAULT_IV = new IvParameterSpec(
        new byte[] { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0 });

    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";

    private Key key;
    private IvParameterSpec iv;
    private Cipher cipher;

    /**
     * @param key
     *            金鑰
     */
    public Aes128Crypt(final String key) {
        this(key, 128);
    }

    /**
     * 
     * @param key
     *            金鑰
     * @param bit
     *            加密長度
     */
    public Aes128Crypt(final String key, final int bit) {
        this(key, bit, null);
    }

    /**
     * 
     * @param key
     *            金鑰
     * @param bit
     *            加密長度
     * @param iv
     *            IV
     */
    public Aes128Crypt(final String key, final int bit, final String iv) {
        if (bit == 256) {
            this.key = new SecretKeySpec(getHash("SHA-256", key), ALGORITHM);
        } else {
            this.key = new SecretKeySpec(getHash("MD5", key), ALGORITHM);
        }
        if (iv != null) {
            this.iv = new IvParameterSpec(getHash("MD5", iv));
        } else {
            this.iv = DEFAULT_IV;
        }

        init();
    }

    private void init() {
        try {
            cipher = Cipher.getInstance(TRANSFORMATION);
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    private static byte[] getHash(final String algorithm, final String text) {
        try {

            return getHash(algorithm, text.getBytes(StandardCharsets.UTF_8));
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    private static byte[] getHash(final String algorithm, final byte[] data) {
        try {
            final MessageDigest digest = MessageDigest.getInstance(algorithm);
            digest.update(data);
            return digest.digest();
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    /**
     * 加密
     * 
     * @param str
     *            欲加密的字串
     * @return 加密後的內容會轉成safe base64編碼的字串
     */
    public String encrypt(final String str) {
        try {
            return encrypt(str.getBytes(StandardCharsets.UTF_8));
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    /**
     * 加密
     * 
     * @param data
     *            欲加密的二進位資料
     * @return 加密後的內容會轉成safe base64編碼的字串
     */
    public String encrypt(final byte[] data) {
        try {
            cipher.init(Cipher.ENCRYPT_MODE, key, iv);
            final byte[] encryptData = cipher.doFinal(data);

            return Base64.getUrlEncoder().encodeToString(encryptData);
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    /**
     * 解密
     * 
     * @param str
     *            已加密的字串
     * @return
     */
    public String decrypt(final String str) {
        try {
            return decrypt(Base64.getUrlDecoder().decode(str));
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    /**
     * 解密
     * 
     * @param data
     *            已加密的二進位資料(已先base64 decode)
     * @return
     */
    public String decrypt(final byte[] data) {
        try {
            cipher.init(Cipher.DECRYPT_MODE, key, iv);
            final byte[] decryptData = cipher.doFinal(data);
            return new String(decryptData, StandardCharsets.UTF_8);
        } catch (final Exception ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }
}
