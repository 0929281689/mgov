package com.tist.service.impl;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.tist.bean.gcm.Content;
import com.tist.config.GcmConfig;
import com.tist.service.GcmService;
import com.tist.util.JsonUtils;

@Service("com.tist.service.impl.GcmServiceImpl")
public class GcmServiceImpl implements GcmService {

    private static final Logger LOGGER = LoggerFactory.getLogger(GcmServiceImpl.class);

    @Resource
    private GcmConfig config;

    @Override
    public void send(Content content) {
        if (!config.isEnable()) {
            return;
        }

        try {

            String json = JsonUtils.stringify(content);
            URL url = new URL("https://android.googleapis.com/gcm/send");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "key=" + config.getApiKey());

            conn.setDoOutput(true);

            try (OutputStream writer = conn.getOutputStream()) {
                writer.write(json.getBytes("UTF-8"));
            }

            int responseCode = conn.getResponseCode();
            LOGGER.debug("\nSending 'POST' request to URL : " + url);
            LOGGER.debug("Response Code : " + responseCode);

            try (BufferedReader in = new BufferedReader(
                new InputStreamReader(conn.getInputStream()))) {

                String inputLine;
                StringBuffer response = new StringBuffer();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                LOGGER.debug("gcm response:" + response);
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

}
