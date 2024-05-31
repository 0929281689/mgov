package com.tist.helper.service;

import java.util.List;

import com.tist.bean.HelperCriteriaVO;
import com.tist.bean.HelperWelfareVO;
import com.tist.domain.HelperConfig;
import com.tist.domain.HelperWelfare;

public interface HelperService {

	public static final int ACTIVE_STATUS = 1;

	public List<HelperWelfare> getActiveWelfares();

	public List<HelperConfig> getConfigs();

	public List<HelperWelfareVO> getRecomendation(HelperCriteriaVO criteria);

}
