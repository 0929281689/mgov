package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.ReservationStatusType;

/**
 * 預約狀態轉換
 * 
 * @author Franky
 */
@Converter(autoApply = true)
public class ReservationStatusTypeConverter
    extends EncodableAttributeConverter<ReservationStatusType> {

    public ReservationStatusTypeConverter() {
        super(ReservationStatusType.class);
    }
}
