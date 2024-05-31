package com.tist.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 簡易的Bean紀錄RequestMapping對應的Controller與相關pattern
 * 
 * @author Franky
 */
public class SimpleRequestMap implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3283488637036443091L;

	/** Controller型態 */
	private String controller;

	/** 基底的網址pattern */
	private String base;

	/** 最後與method有關pattern */
	private List<String> actions;

	public String getController() {
		return controller;
	}

	public void setController(String controller) {
		this.controller = controller;
	}

	public String getBase() {
		return base;
	}

	public void setBase(String base) {
		this.base = base;
	}

	public void add(String action) {
		if (!getActions().contains(action)) {
			getActions().add(action);
		}
	}

	public List<String> getActions() {
		if (null == actions) {
			actions = new ArrayList<>();
		}
		return actions;
	}

	public void setActions(List<String> actions) {
		this.actions = actions;
	}

}
