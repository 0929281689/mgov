package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.CountryCode;
import com.tist.domain.PublicServant;

public interface PublicServantRepository extends BaseRepository<PublicServant, String> {

    /**
     * 取得指定村里的公務帳號
     * 
     * @param areas
     * @return
     */
    @Query("SELECT DISTINCT t FROM PublicServant t "
        + "INNER JOIN t.adminAreas a "
        + "WHERE a = :village "
        + "AND a.type = com.tist.domain.CountryType.村里")
    List<PublicServant> findAllByAdminVillage(@Param("village") CountryCode village);

    /**
     * 取得指定鄉鎮的公務帳號
     * 
     * @param areas
     * @return
     */
    @Query("SELECT DISTINCT t FROM PublicServant t "
        + "INNER JOIN t.adminAreas a "
        + "WHERE a = :town "
        + "AND a.type = com.tist.domain.CountryType.鄉鎮區")
    List<PublicServant> findAllByAdminTown(@Param("town") CountryCode town);

    @EntityGraph("with-department-roles-adminAreas")
    PublicServant findByUserId(String userId);
}
