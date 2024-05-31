package com.tist.bean;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Component;

import com.tist.domain.HelperConfig;

@Component
public class HelperConfigVO implements Serializable {

	private static final long serialVersionUID = 1110469169430456477L;

	private int averageMonthlyConsumption;
	private int averageMonthlyLowestExpense;
	private int[] averagePersonalProperty;
	private int[] totalFamilyRealProperty;
	private static boolean loaded;

	public HelperConfigVO() {
		super();
	}

	public void load(List<HelperConfig> configs) {

		if (loaded)
			return;

		HelperConfig config;

		config = getConfig(configs, "AMC", 0);
		averageMonthlyConsumption = (null != config) ? config.getValue() : 0;
		;

		config = getConfig(configs, "AMLE", 0);
		averageMonthlyLowestExpense = (null != config) ? config.getValue() : 0;
		;

		averagePersonalProperty = new int[2];
		totalFamilyRealProperty = new int[3];
		int i;

		for (i = 0; i < 2; i++) {
			config = getConfig(configs, "APP", i + 1);
			averagePersonalProperty[i] = (null != config) ? config.getValue() : 0;
		}

		for (i = 0; i < 3; i++) {
			config = getConfig(configs, "FTRP", i + 1);
			totalFamilyRealProperty[i] = (null != config) ? config.getValue() : 0;
		}

		loaded = true;

	}

	private HelperConfig getConfig(List<HelperConfig> list, String name, int sequence) {
		HelperConfig found = null;
		for (HelperConfig item : list) {
			if ((item.getName().equals(name)) && (item.getSequence() == sequence)) {
				found = item;
				break;
			}
		}
		return found;
	}

	public int getAverageMonthlyConsumption() {
		return averageMonthlyConsumption;
	}

	public void setAverageMonthlyConsumption(int averageMonthlyConsumption) {
		this.averageMonthlyConsumption = averageMonthlyConsumption;
	}

	public int getAverageMonthlyLowestExpense() {
		return averageMonthlyLowestExpense;
	}

	public void setAverageMonthlyLowestExpense(int averageMonthlyLowestExpense) {
		this.averageMonthlyLowestExpense = averageMonthlyLowestExpense;
	}

	public int[] getAveragePersonalProperty() {
		return averagePersonalProperty;
	}

	public void setAveragePersonalProperty(int[] averagePersonalProperty) {
		this.averagePersonalProperty = averagePersonalProperty;
	}

	public int[] getTotalFamilyRealProperty() {
		return totalFamilyRealProperty;
	}

	public void setTotalFamilyRealProperty(int[] totalFamilyRealProperty) {
		this.totalFamilyRealProperty = totalFamilyRealProperty;
	}

}
