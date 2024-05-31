package com.tist.domain;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 * The persistent class for the helper_condition database table.
 * 
 */
@Entity
@Table(name = "helper_condition_")
@NamedQuery(name = "HelperCondition.findAll", query = "SELECT h FROM HelperCondition h")
public class HelperCondition extends AbstractEntity {
	private static final long serialVersionUID = 1L;

	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// private int id;

	private int ageHigh;

	private String ageHighComparison;

	private int ageLow;

	private String ageLowComparison;

	private String base;

	private BigDecimal fromRate2;

	private BigDecimal toRate2;

	private String compareTo1;

	private String compareTo2;

	private String description;

	private int duration;

	private String durationUnit;

	private BigDecimal fromRate1;

	private String welfareIdentity;

	private String specialIdentity;

	private int maximum;

	private String no;

	private String groupNo;

	private BigDecimal toRate1;

	private String type;

	private String censusRegistration;

	private BigDecimal livingDays;

	private HelperWelfare welfare;

	public HelperCondition() {
	}

	// public int getId() {
	// return this.id;
	// }
	//
	// public void setId(int id) {
	// this.id = id;
	// }

	@Column(name = "age_high_")
	public int getAgeHigh() {
		return this.ageHigh;
	}

	public void setAgeHigh(int ageHigh) {
		this.ageHigh = ageHigh;
	}

	@Column(name = "age_high_comparison_")
	public String getAgeHighComparison() {
		return this.ageHighComparison;
	}

	public void setAgeHighComparison(String ageHighComparison) {
		this.ageHighComparison = ageHighComparison;
	}

	@Column(name = "age_low_")
	public int getAgeLow() {
		return this.ageLow;
	}

	public void setAgeLow(int ageLow) {
		this.ageLow = ageLow;
	}

	@Column(name = "age_low_comparison_")
	public String getAgeLowComparison() {
		return this.ageLowComparison;
	}

	public void setAgeLowComparison(String ageLowComparison) {
		this.ageLowComparison = ageLowComparison;
	}

	@Column(name = "base_")
	public String getBase() {
		return this.base;
	}

	public void setBase(String base) {
		this.base = base;
	}

	@Column(name = "to_rate2_")
	public BigDecimal getToRate2() {
		return this.toRate2;
	}

	public void setToRate2(BigDecimal compareRate2) {
		this.toRate2 = compareRate2;
	}

	@Column(name = "compare_to1_")
	public String getCompareTo1() {
		return this.compareTo1;
	}

	public void setCompareTo1(String compareTo1) {
		this.compareTo1 = compareTo1;
	}

	@Column(name = "compare_to2_")
	public String getCompareTo2() {
		return this.compareTo2;
	}

	public void setCompareTo2(String compareTo2) {
		this.compareTo2 = compareTo2;
	}

	@Column(name = "description_")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "duration_unit_")
	public String getDurationUnit() {
		return this.durationUnit;
	}

	public void setDurationUnit(String duration) {
		this.durationUnit = duration;
	}

	@Column(name = "from_rate1_")
	public BigDecimal getFromRate1() {
		return this.fromRate1;
	}

	public void setFromRate1(BigDecimal fromRate1) {
		this.fromRate1 = fromRate1;
	}

	@Column(name = "maximum_")
	public int getMaximum() {
		return this.maximum;
	}

	public void setMaximum(int maximum) {
		this.maximum = maximum;
	}

	@Column(name = "no_")
	public String getNo() {
		return this.no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	@Column(name = "to_rate1_")
	public BigDecimal getToRate1() {
		return this.toRate1;
	}

	public void setToRate1(BigDecimal toRate1) {
		this.toRate1 = toRate1;
	}

	@Column(name = "type_")
	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Column(name = "census_registration_")
	public String getCensusRegistration() {
		return this.censusRegistration;
	}

	public void setCensusRegistration(String censusRegistration) {
		this.censusRegistration = censusRegistration;
	}

	@Column(name = "living_days_")
	public BigDecimal getLivingDays() {
		return this.livingDays;
	}

	public void setLivingDays(BigDecimal livingDays) {
		this.livingDays = livingDays;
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

	@Column(name = "general_identity_")
	public String getWelfareIdentity() {
		return welfareIdentity;
	}

	public void setWelfareIdentity(String specialIdentity) {
		this.welfareIdentity = specialIdentity;
	}

	@Column(name = "duration_")
	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	@Column(name = "from_rate2_")
	public BigDecimal getFromRate2() {
		return fromRate2;
	}

	public void setFromRate2(BigDecimal fromRate2) {
		this.fromRate2 = fromRate2;
	}

	@Column(name = "special_identity_")
	public String getSpecialIdentity() {
		return specialIdentity;
	}

	public void setSpecialIdentity(String specialIdentity) {
		this.specialIdentity = specialIdentity;
	}

	@Column(name = "group_no_")
	public String getGroupNo() {
		return groupNo;
	}

	public void setGroupNo(String groupNo) {
		this.groupNo = groupNo;
	}

}