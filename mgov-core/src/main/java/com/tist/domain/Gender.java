package com.tist.domain;

import org.apache.commons.lang3.StringUtils;

import com.tist.util.Encodable;

/**
 * 性別
 * 
 * @author Franky
 */
public enum Gender implements Encodable {
    男("M"),
    女("F");

    private String code;

    private Gender(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

    public static Gender findGender(String source) {
        if (StringUtils.isEmpty(source)) {
            return null;
        }

        Gender gender = Gender.男;
        if (StringUtils.equals("1", source)) {
            gender = Gender.男;
        } else if (StringUtils.equals("2", source)) {
            gender = Gender.女;
        } else if (StringUtils.equals("M", source)) {
            gender = Gender.男;
        } else if (StringUtils.equals("F", source)) {
            gender = Gender.女;
        } else {
            gender = Gender.valueOf(source);
        }

        return gender;
    }

}
