package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.AppHelpStatus;

/**
 * 福利申請狀態
 * 
 * @author Franky
 *
 */
@Converter(autoApply = true)
public class AppHelpStatusConverter extends EncodableAttributeConverter<AppHelpStatus> {

    /**
     * 設定審核狀態類別
     */
    public AppHelpStatusConverter() {
        super(AppHelpStatus.class);
    }
}
