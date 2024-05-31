package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 預約案件狀態
 * 
 * @author Franky
 */
public enum ReservationStatusType implements Encodable {
	提出申請("0"),
	案件接收("1"),
	結案("2");

	private ReservationStatusType(String code) {
		this.code = code;
	}

	private String code;

	@Override
	public String getCode() {
		return code;
	}

}
