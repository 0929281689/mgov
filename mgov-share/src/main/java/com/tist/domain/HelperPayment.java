package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 * The persistent class for the helper_payment database table.
 * 
 */
@Entity
@Table(name = "helper_payment_")
@NamedQuery(name = "HelperPayment.findAll", query = "SELECT h FROM HelperPayment h")
public class HelperPayment extends AbstractEntity {
	private static final long serialVersionUID = 1L;

	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// private int id;
	private int age;

	private String ageComparison;

	private int amount;

	private String base;

	private int conditionId;

	private String description;

	// private String disabled;

	private String disabledType;

	private String duration;

	private String exclusive;

	private String level;

	private String objectType;

	private int maxBase;

	private int maxDuration;

	private String no;

	private String old;

	private int percentage;

	private int status;

	private HelperWelfare welfare;

	public HelperPayment() {
	}

	// public int getId() {
	// return this.id;
	// }
	//
	// public void setId(int id) {
	// this.id = id;
	// }

	@Column(name = "age_")
	public int getAge() {
		return this.age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Column(name = "age_comparison_")
	public String getAgeComparison() {
		return this.ageComparison;
	}

	public void setAgeComparison(String ageComparison) {
		this.ageComparison = ageComparison;
	}

	@Column(name = "amount_")
	public int getAmount() {
		return this.amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	@Column(name = "base_")
	public String getBase() {
		return this.base;
	}

	public void setBase(String base) {
		this.base = base;
	}

	@Column(name = "condition_id_")
	public int getConditionId() {
		return this.conditionId;
	}

	public void setConditionId(int conditionId) {
		this.conditionId = conditionId;
	}

	@Column(name = "description_")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	// public String getDisabled() {
	// return this.disabled;
	// }

	// public void setDisabled(String disabled) {
	// this.disabled = disabled;
	// }

	@Column(name = "disabled_type_")
	public String getDisabledType() {
		return this.disabledType;
	}

	public void setDisabledType(String disabledType) {
		this.disabledType = disabledType;
	}

	@Column(name = "duration_")
	public String getDuration() {
		return this.duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	@Column(name = "exclusive_")
	public String getExclusive() {
		return this.exclusive;
	}

	public void setExclusive(String exclusive) {
		this.exclusive = exclusive;
	}

	@Column(name = "level_")
	public String getLevel() {
		return this.level;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	@Column(name = "max_base_")
	public int getMaxBase() {
		return this.maxBase;
	}

	public void setMaxBase(int maxBase) {
		this.maxBase = maxBase;
	}

	@Column(name = "max_duration_")
	public int getMaxDuration() {
		return this.maxDuration;
	}

	public void setMaxDuration(int maxDuration) {
		this.maxDuration = maxDuration;
	}

	@Column(name = "no_")
	public String getNo() {
		return this.no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	@Column(name = "old_")
	public String getOld() {
		return this.old;
	}

	public void setOld(String old) {
		this.old = old;
	}

	@Column(name = "percentage_")
	public int getPercentage() {
		return this.percentage;
	}

	public void setPercentage(int percent) {
		this.percentage = percent;
	}

	@Column(name = "status_")
	public int getStatus() {
		return this.status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	// @JsonBackReference
	// bi-directional many-to-one association to HelperWelfare
	@ManyToOne
	@JoinColumn(name = "welfare_id_")
	public HelperWelfare getWelfare() {
		return welfare;
	}

	public void setWelfare(HelperWelfare helperWelfare) {
		this.welfare = helperWelfare;
	}

	@Column(name = "object_type_")
	public String getObjectType() {
		return objectType;
	}

	public void setObjectType(String objectType) {
		this.objectType = objectType;
	}

}