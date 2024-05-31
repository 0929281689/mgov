package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.Reservation;
import com.tist.domain.ReservationStatusType;

/**
 * 民眾預約申請檔儲藏庫
 * 
 * @author Franky
 * @author Lory
 */
public interface ReservationRepository extends BaseRepository<Reservation, String> {

    @Query("SELECT MAX(t.no) FROM Reservation t WHERE t.no LIKE CONCAT( :prefix , '_____' )")
    String findLastNoByPrefix(@Param("prefix") String prefix);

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
}
