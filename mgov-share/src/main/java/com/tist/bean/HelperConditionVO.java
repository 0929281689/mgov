package com.tist.bean;

import com.tist.domain.HelperCondition;

public class HelperConditionVO extends HelperCondition {

	private static final long serialVersionUID = 3813844230264489930L;

	private boolean checked;
	private String checkedMessage;

	public boolean isChecked() {
		return checked;
	}

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	public String getCheckedMessage() {
		return checkedMessage;
	}

	public void setCheckedMessage(String checkedMessage) {
		this.checkedMessage = checkedMessage;
	}

}
