package com.tist.helper.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.tist.domain.HelperConfig;

public interface HelperConfigRepository extends JpaRepository<HelperConfig, Integer> {

	@Query("SELECT c FROM HelperConfig c ORDER BY c.no ASC, c.sequence ASC")
	public List<HelperConfig> findConfigs();

}
