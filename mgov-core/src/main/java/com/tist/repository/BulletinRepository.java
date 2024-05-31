package com.tist.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Bulletin;

/**
 * 公告訊息 Repository
 * 
 * @author Andy
 */
public interface BulletinRepository extends BaseRepository<Bulletin, String> {

    /**
     * 取得指定單位代碼與是否停用分頁公告資訊
     * 
     * @param departId
     *            單位代碼
     * @param disabled
     *            是否停用
     * @param pageable
     *            分頁資訊
     * @return
     */
    Page<Bulletin> findByDepartIdAndDisabled(
        String departId,
        boolean disabled,
        Pageable pageable);

    /**
     * 取得是否停用的分頁公告資訊
     * 
     * @param disabled
     *            是否停用
     * @param pageable
     *            分頁資訊
     * @return
     */
    Page<Bulletin> findByDisabled(boolean disabled, Pageable pageable);

    Page<Bulletin> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable);

    Page<Bulletin> findByDisabledAndTitleLike(
        boolean disabled,
        String keyword,
        Pageable pageable);
}
