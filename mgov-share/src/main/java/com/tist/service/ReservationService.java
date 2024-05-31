package com.tist.service;

import java.util.List;

import com.tist.domain.Reservation;
import com.tist.domain.ReservationStatusType;
import com.tist.service.CrudService;

public interface ReservationService extends CrudService<Reservation, String> {

    /**
     * 透過承辦id與狀態取得對應的預約案件
     * 
     * @param id
     * @param status
     * @return
     */
    List<Reservation> findAllByUnderTakerIdAndStatus(
        String id,
        ReservationStatusType status);

    /**
     * 取得最新的預約案件編號
     * 
     * @return
     */
    String getNextNo();

    /**
     * 收案
     * 
     * @param id
     * @return
     */
    Reservation takeCaseById(String id);

    /**
     * 結案
     * 
     * @param id
     * @return
     */
    Reservation closeCaseById(String id);
}
