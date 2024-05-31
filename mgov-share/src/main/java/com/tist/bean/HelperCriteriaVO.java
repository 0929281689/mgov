package com.tist.bean;

import java.io.Serializable;

public class HelperCriteriaVO implements Serializable {

	private static final long serialVersionUID = -8840667809995643501L;

	private boolean registered;
	private boolean disabled;
	private int disabledLevel;
	private boolean needHelpAll;
	private boolean needHelpLife;
	private boolean needHelpChildren;
	private boolean needHelpEmergency;
	private boolean needHelpEducation;
	private boolean needHelpPlacement;
	private boolean aborigine;
	private boolean veteran;
	private boolean oneParentFamily;
	private boolean livingDaysEnough;
	private boolean govermentPlacement;
	private String birthday;
	private int age;
	private String generalIdentity;
	private String welfareIdentity;
	private int familyCount;
	private int familyIncome;
	private int averageIncome;
	private int averagePersonalProperty;
	private int familyTotalRealProperty;
	private String accident;
	private String otherAccident;
	private String tax;
	private String insurance;
	private boolean hospitalized;
	private boolean nursing;
	private boolean bornIn;
	private boolean referral;
	private boolean hearingAid;
	private boolean withCancer;

	private boolean mentalRetardation;
	private int livedOverYears;
	private boolean relatedHouseSubsidy;
	private boolean midIncomeLivingSubsidy;
	private boolean midIncomeDisabledSubsidy;
	private int denture;
	private boolean helpCare;
	private boolean inJail;
	private boolean elderlyProtection;

	private boolean registeredDenizenSpouse;
	private boolean registeredSpouse;
	private String specialEncounter;

	public boolean isRegistered() {
		return registered;
	}

	public void setRegistered(boolean registered) {
		this.registered = registered;
	}

	public boolean isDisabled() {
		return disabled;
	}

	public void setDisabled(boolean disabled) {
		this.disabled = disabled;
	}

	public int getDisabledLevel() {
		return disabledLevel;
	}

	public void setDisabledLevel(int disabledLevel) {
		this.disabledLevel = disabledLevel;
	}

	public boolean isNeedHelpAll() {
		return needHelpAll;
	}

	public void setNeedHelpAll(boolean needHelpAll) {
		this.needHelpAll = needHelpAll;
	}

	public boolean isNeedHelpLife() {
		return needHelpLife;
	}

	public void setNeedHelpLife(boolean needHelpLife) {
		this.needHelpLife = needHelpLife;
	}

	public boolean isNeedHelpChildren() {
		return needHelpChildren;
	}

	public void setNeedHelpChildren(boolean needHelpChildren) {
		this.needHelpChildren = needHelpChildren;
	}

	public boolean isNeedHelpEmergency() {
		return needHelpEmergency;
	}

	public void setNeedHelpEmergency(boolean needHelpEmergency) {
		this.needHelpEmergency = needHelpEmergency;
	}

	public boolean isNeedHelpEducation() {
		return needHelpEducation;
	}

	public void setNeedHelpEducation(boolean needHelpEducation) {
		this.needHelpEducation = needHelpEducation;
	}

	public boolean isNeedHelpPlacement() {
		return needHelpPlacement;
	}

	public void setNeedHelpPlacement(boolean needHelpPlacement) {
		this.needHelpPlacement = needHelpPlacement;
	}

	public boolean isAborigine() {
		return aborigine;
	}

	public void setAborigine(boolean aborigine) {
		this.aborigine = aborigine;
	}

	public boolean isVeteran() {
		return veteran;
	}

	public void setVeteran(boolean veteran) {
		this.veteran = veteran;
	}

	public boolean isOneParentFamily() {
		return oneParentFamily;
	}

	public void setOneParentFamily(boolean oneParentFamily) {
		this.oneParentFamily = oneParentFamily;
	}

	public boolean isLivingDaysEnough() {
		return livingDaysEnough;
	}

	public void setLivingDaysEnough(boolean livingDaysEnough) {
		this.livingDaysEnough = livingDaysEnough;
	}

	public boolean isGovermentPlacement() {
		return govermentPlacement;
	}

	public void setGovermentPlacement(boolean govermentPlacement) {
		this.govermentPlacement = govermentPlacement;
	}

	public String getBirthday() {
		return birthday;
	}

	public void setBirthday(String birthday) {
		this.birthday = birthday;
	}

	public String getGeneralIdentity() {
		return generalIdentity;
	}

	public void setGeneralIdentity(String specialIdentityType) {
		this.generalIdentity = specialIdentityType;
	}

	public String getWelfareIdentity() {
		return welfareIdentity;
	}

	public void setWelfareIdentity(String welfareIdentityType) {
		this.welfareIdentity = welfareIdentityType;
	}

	public int getFamilyCount() {
		return familyCount;
	}

	public void setFamilyCount(int familyCount) {
		this.familyCount = familyCount;
	}

	public int getAverageIncome() {
		return averageIncome;
	}

	public void setAverageIncome(int familyAverageIncome) {
		this.averageIncome = familyAverageIncome;
	}

	public int getAveragePersonalProperty() {
		return averagePersonalProperty;
	}

	public void setAveragePersonalProperty(int familyAveragePersonalProperty) {
		this.averagePersonalProperty = familyAveragePersonalProperty;
	}

	public int getFamilyTotalRealProperty() {
		return familyTotalRealProperty;
	}

	public void setFamilyTotalRealProperty(int familyTotalRealProperty) {
		this.familyTotalRealProperty = familyTotalRealProperty;
	}

	public String getAccident() {
		return accident;
	}

	public void setAccident(String accident) {
		this.accident = accident;
	}

	public boolean isHospitalized() {
		return hospitalized;
	}

	public void setHospitalized(boolean hospitalized) {
		this.hospitalized = hospitalized;
	}

	public boolean isNursing() {
		return nursing;
	}

	public void setNursing(boolean nursing) {
		this.nursing = nursing;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getFamilyIncome() {
		return familyIncome;
	}

	public void setFamilyIncome(int familyIncome) {
		this.familyIncome = familyIncome;
	}

	public boolean isBornIn() {
		return bornIn;
	}

	public void setBornIn(boolean bornIn) {
		this.bornIn = bornIn;
	}

	public String getOtherAccident() {
		return otherAccident;
	}

	public void setOtherAccident(String otherAccident) {
		this.otherAccident = otherAccident;
	}

	public boolean isReferral() {
		return referral;
	}

	public void setReferral(boolean referral) {
		this.referral = referral;
	}

	public String getTax() {
		return tax;
	}

	public void setTax(String tax) {
		this.tax = tax;
	}

	public boolean isHearingAid() {
		return hearingAid;
	}

	public void setHearingAid(boolean hearingAid) {
		this.hearingAid = hearingAid;
	}

	public String getInsurance() {
		return insurance;
	}

	public void setInsurance(String insurance) {
		this.insurance = insurance;
	}

	public boolean isWithCancer() {
		return withCancer;
	}

	public void setWithCancer(boolean withCancer) {
		this.withCancer = withCancer;
	}

	public boolean isMentalRetardation() {
		return mentalRetardation;
	}

	public void setMentalRetardation(boolean mentalRetardation) {
		this.mentalRetardation = mentalRetardation;
	}

	public int getLivedOverYears() {
		return livedOverYears;
	}

	public void setLivedOverYears(int livedOverYears) {
		this.livedOverYears = livedOverYears;
	}

	public boolean isRelatedHouseSubsidy() {
		return relatedHouseSubsidy;
	}

	public void setRelatedHouseSubsidy(boolean relatedHouseSubsidy) {
		this.relatedHouseSubsidy = relatedHouseSubsidy;
	}

	public boolean isMidIncomeLivingSubsidy() {
		return midIncomeLivingSubsidy;
	}

	public void setMidIncomeLivingSubsidy(boolean midIncomeLivingSubsidy) {
		this.midIncomeLivingSubsidy = midIncomeLivingSubsidy;
	}

	public boolean isMidIncomeDisabledSubsidy() {
		return midIncomeDisabledSubsidy;
	}

	public void setMidIncomeDisabledSubsidy(boolean midIncomeDisabledSubsidy) {
		this.midIncomeDisabledSubsidy = midIncomeDisabledSubsidy;
	}

	public int getDenture() {
		return denture;
	}

	public void setDenture(int denture) {
		this.denture = denture;
	}

	public boolean isHelpCare() {
		return helpCare;
	}

	public void setHelpCare(boolean helpCare) {
		this.helpCare = helpCare;
	}

	public boolean isInJail() {
		return inJail;
	}

	public void setInJail(boolean inJail) {
		this.inJail = inJail;
	}

	public boolean isElderlyProtection() {
		return elderlyProtection;
	}

	public void setElderlyProtection(boolean elderlyProtection) {
		this.elderlyProtection = elderlyProtection;
	}

	public boolean isRegisteredDenizenSpouse() {
		return registeredDenizenSpouse;
	}

	public void setRegisteredDenizenSpouse(boolean registeredDenizenSpouse) {
		this.registeredDenizenSpouse = registeredDenizenSpouse;
	}

	public boolean isRegisteredSpouse() {
		return registeredSpouse;
	}

	public void setRegisteredSpouse(boolean registeredSpouse) {
		this.registeredSpouse = registeredSpouse;
	}

	public String getSpecialEncounter() {
		return specialEncounter;
	}

	public void setSpecialEncounter(String specialEncounter) {
		this.specialEncounter = specialEncounter;
	}

}
