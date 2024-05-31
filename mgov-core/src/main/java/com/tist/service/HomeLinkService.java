package com.tist.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.HomeLink;
import com.tist.domain.HomeLinkType;

public interface HomeLinkService extends CrudService<HomeLink, String> {

    Page<HomeLink> findByTypeAndDisabled(HomeLinkType type, boolean disabled, Pageable pageable);

}
