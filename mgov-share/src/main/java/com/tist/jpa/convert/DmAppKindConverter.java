package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.DmAppKind;

/**
 * 身障手冊換證申請項目轉換設定
 * 
 * @author Franky
 */
@Converter(autoApply = true)
public class DmAppKindConverter extends EncodableAttributeConverter<DmAppKind> {

    public DmAppKindConverter() {
        super(DmAppKind.class);
    }
}
