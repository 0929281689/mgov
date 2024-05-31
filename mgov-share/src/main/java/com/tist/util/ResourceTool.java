package com.tist.util;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Map;

/**
 * 資源檔工具
 * 
 * @author Franky <franky@tist.com.tw>
 * @version $Id$
 */
public class ResourceTool {

    /**
     * 取得資源檔內容
     * 
     * @param name
     *            資源檔名稱
     * @param values
     *            要取代的內容
     * 
     * @return 資源檔內容
     */
    public static String getContent(String name, Map<String, String> values) {
        String content = "";
        URL url = ResourceTool.class.getResource(name);
        try {
            File file = new File(url.toURI());
            FileInputStream in = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(in);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            byte[] buffer = new byte[1024];
            int len;
            while ((len = bis.read(buffer)) != -1) {
                baos.write(buffer, 0, len);
            }
            content = baos.toString("UTF-8");

            for (String key : values.keySet()) {
                content = content.replace(key, values.get(key));
            }
            bis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return content;
    }

    /**
     * 關閉物件
     * 
     * @param object
     */
    public static void close(Object object) {
        close(object, "close");
    }

    /**
     * 關閉物件，不管有沒有錯誤安安靜靜的關閉吧
     * @param object
     * @param closeMethodName
     */
    public static void close(Object object, String closeMethodName) {
        if (null == object) {
            return;
        }
        try {
            Method method = object.getClass().getMethod(closeMethodName, new Class<?>[] {});
            method.invoke(object, new Object[] {});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}