package com.tist.bean;

import java.util.ArrayList;
import java.util.List;

import com.tist.domain.HelperWelfare;

public class HelperWelfareVO extends HelperWelfare {

	private static final long serialVersionUID = -318275124742299552L;

	private boolean checked;
	private List<HelperConditionVO> conditionVOs;

	public boolean isChecked() {
		return checked;
	}

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	public void addConditionVO(HelperConditionVO vo) {
		if (null == conditionVOs) {
			conditionVOs = new ArrayList<HelperConditionVO>();
		}
		conditionVOs.add(vo);
	}

	public void removeConditionVO(HelperConditionVO vo) {
		if (null != conditionVOs) {
			conditionVOs.remove(vo);
		}
	}

	public List<HelperConditionVO> getConditionVOs() {
		return conditionVOs;
	}

	public void setConditionVOs(List<HelperConditionVO> conditionVOs) {
		this.conditionVOs = conditionVOs;
	}

}
