package com.tist.helper.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tist.domain.HelperWelfare;

public interface HelperWelfareRepository extends JpaRepository<HelperWelfare, Integer> {
	public List<HelperWelfare> findByStatusOrderByNoAsc(int status);
}
