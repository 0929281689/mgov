package com.tist.repository;

import java.util.List;

import com.tist.domain.MobileDevice;

public interface MobileDeviceRepository extends BaseRepository<MobileDevice, String> {

    /**
     * 取得指定擁有者id的所有裝置資訊
     * 
     * @param id
     * @return
     */
    List<MobileDevice> findAllByOwnerId(String id);
}
