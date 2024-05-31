package com.tist.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.Deputy;
import com.tist.domain.User;

/**
 * 代理人資料檔
 * 
 * @author Franky
 */
public interface DeputyRepository extends BaseRepository<Deputy, String> {

    /**
     * 查詢指定人員與日期的代理的對象
     * 
     * @param deputyUser
     *            代理人
     * @param date
     * @return
     */
    @Query("SELECT DISTINCT b FROM Deputy t "
        + "INNER JOIN TREAT(t.busyUser AS PublicServant) b "
        + "INNER JOIN FETCH b.roles r "
        + "INNER JOIN FETCH b.adminAreas a "
        + "INNER JOIN b.department d "
        + "WHERE t.deputyUser =:deputyUser "
        + "AND :date BETWEEN t.startDate AND t.stopDate")
    List<User> findUsersByDeputyUserAndDate(
        @Param("deputyUser") User deputyUser,
        @Param("date") LocalDate date);
}
