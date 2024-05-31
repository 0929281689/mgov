package com.tist.util;

import org.junit.Assert;
import org.junit.Test;

public class CryptUtilsTest {

    @Test
    public void testEncrypt() {

        String account = "test";
        String encode = CryptUtils.encryptWithSalt(account);
        System.err.println("encode=" + encode);
        String decode = CryptUtils.decryptWithSalt(encode);
        Assert.assertTrue(account.equals(decode));
    }
}
