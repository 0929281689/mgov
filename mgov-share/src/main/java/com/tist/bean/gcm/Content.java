package com.tist.bean.gcm;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 紀錄要推播的訊息
 * 
 * @author Franky
 */
public class Content implements Serializable {

    private static final long serialVersionUID = 4345077400123603786L;

    @JsonProperty("registration_ids")
    private List<String> registrationIds;

    @JsonProperty("data")
    private Map<String, String> data;

    public Content() {
        registrationIds = new ArrayList<>();
        data = new LinkedHashMap<>();
    }

    public List<String> getRegistrationIds() {
        return registrationIds;
    }

    public void setRegistrationIds(List<String> registrationIds) {
        this.registrationIds = registrationIds;
    }

    public Map<String, String> getData() {
        return data;
    }

    public void setData(Map<String, String> data) {
        this.data = data;
    }

}
