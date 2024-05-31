package com.tist.domain;

import org.apache.commons.lang3.StringUtils;

import com.tist.util.Encodable;
import com.tist.util.EnumUtils;

/**
 * 障礙等級
 * 
 * @author Franky
 */
public enum CripLevelType implements Encodable {
    輕度("1"),
    中度("2"),
    重度("3"),
    極重度("4");

    private CripLevelType(String code) {
        this.code = code;
    }

    private String code;

    @Override
    public String getCode() {
        return code;
    }

    public static CripLevelType findCripLevel(String source) {
        if (StringUtils.isEmpty(source)) {
            return null;
        }

        CripLevelType target = null;
        for (CripLevelType type : CripLevelType.values()) {
            if (StringUtils.equals(type.toString(), source)) {
                target = type;
                break;
            }
        }
        if (null == target) {
            target = EnumUtils.getValueOf(CripLevelType.class, source);
        }
        return target;
    }

}
