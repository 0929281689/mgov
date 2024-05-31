package com.tist.repository;

import com.tist.domain.MobileApp;

public interface MobileAppRepository extends BaseRepository<MobileApp, String> {

    MobileApp findFirstByPackageNameOrderByVersionDesc(String name);
}
