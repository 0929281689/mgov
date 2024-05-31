package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.AppStatus;

/**
 * 申請狀態
 * 
 * @author Franky
 *
 */
@Converter(autoApply = true)
public class AppStatusConverter extends EncodableAttributeConverter<AppStatus> {

    /**
     * 設定申請狀態的類別
     */
    public AppStatusConverter() {
        super(AppStatus.class);
    }
}
