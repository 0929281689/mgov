package com.tist.domain;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * The persistent class for the helper_welfare database table.
 * 
 */
@Entity
@Table(name = "helper_welfare_")
@NamedQuery(name = "HelperWelfare.findAll", query = "SELECT h FROM HelperWelfare h")
public class HelperWelfare extends AbstractEntity {
	private static final long serialVersionUID = 1L;

	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// private int id;

	private String acceptUnit;

	private String classification;

	private String description;

	private String name;

	private String no;

	private String responsablePhone1;

	private String responsablePhone2;

	private String responsable1;

	private String responsable2;

	private int status;

	private String timeDescription;

	private int timeLimitation;

	private String applyUrl;

	private String refUrl;

	private List<HelperAttachment> attachments;

	private List<HelperCondition> conditions;

	private List<HelperPayment> payments;

	public HelperWelfare() {
	}

	// public int getId() {
	// return this.id;
	// }
	//
	// public void setId(int id) {
	// this.id = id;
	// }

	@Column(name = "accept_unit_")
	public String getAcceptUnit() {
		return this.acceptUnit;
	}

	public void setAcceptUnit(String acceptUnit) {
		this.acceptUnit = acceptUnit;
	}

	@Column(name = "classification_")
	public String getClassification() {
		return this.classification;
	}

	public void setClassification(String classification) {
		this.classification = classification;
	}

	@Column(name = "description_", columnDefinition = "text")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "name_")
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "no_")
	public String getNo() {
		return this.no;
	}

	public void setNo(String no) {
		this.no = no;
	}

	@Column(name = "responsable_phone1_")
	public String getResponsablePhone1() {
		return this.responsablePhone1;
	}

	public void setResponsablePhone1(String responsablePhone1) {
		this.responsablePhone1 = responsablePhone1;
	}

	@Column(name = "responsable_phone2_")
	public String getResponsablePhone2() {
		return this.responsablePhone2;
	}

	public void setResponsablePhone2(String responsablePhone2) {
		this.responsablePhone2 = responsablePhone2;
	}

	@Column(name = "responsable1_")
	public String getResponsable1() {
		return this.responsable1;
	}

	public void setResponsable1(String responsable1) {
		this.responsable1 = responsable1;
	}

	@Column(name = "responsable2_")
	public String getResponsable2() {
		return this.responsable2;
	}

	public void setResponsable2(String responsable2) {
		this.responsable2 = responsable2;
	}

	@Column(name = "status_")
	public int getStatus() {
		return this.status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	@Column(name = "time_description_")
	public String getTimeDescription() {
		return this.timeDescription;
	}

	public void setTimeDescription(String timeDescription) {
		this.timeDescription = timeDescription;
	}

	@Column(name = "time_limitation_")
	public int getTimeLimitation() {
		return this.timeLimitation;
	}

	public void setTimeLimitation(int timeLimitation) {
		this.timeLimitation = timeLimitation;
	}

	// @JsonManagedReference
	@JsonIgnore
	// bi-directional many-to-one association to HelperAttachment
	@OneToMany(mappedBy = "welfare")
	@OrderBy("no ASC")
	public List<HelperAttachment> getAttachments() {
		return this.attachments;
	}

	public void setAttachments(List<HelperAttachment> helperAttachments) {
		this.attachments = helperAttachments;
	}

	public HelperAttachment addHelperAttachment(HelperAttachment helperAttachment) {
		getAttachments().add(helperAttachment);
		helperAttachment.setWelfare(this);

		return helperAttachment;
	}

	public HelperAttachment removeHelperAttachment(HelperAttachment helperAttachment) {
		getAttachments().remove(helperAttachment);
		helperAttachment.setWelfare(null);

		return helperAttachment;
	}

	// @JsonManagedReference
	// bi-directional many-to-one association to HelperAttachment
	@JsonIgnore
	@OneToMany(mappedBy = "welfare")
	@OrderBy("no ASC")
	public List<HelperPayment> getPayments() {
		return payments;
	}

	public void setPayments(List<HelperPayment> helperPayments) {
		this.payments = helperPayments;
	}

	// @JsonManagedReference
	// bi-directional many-to-one association to HelperAttachment
	@JsonIgnore
	@OneToMany(mappedBy = "welfare")
	@OrderBy("no ASC")
	public List<HelperCondition> getConditions() {
		return conditions;
	}

	public void setConditions(List<HelperCondition> helperConditions) {
		this.conditions = helperConditions;
	}

	@Column(name = "apply_url_")
	public String getApplyUrl() {
		return applyUrl;
	}

	public void setApplyUrl(String applyUrl) {
		this.applyUrl = applyUrl;
	}

	@Column(name = "ref_url_", length = 500)
	public String getRefUrl() {
		return refUrl;
	}

	public void setRefUrl(String refUrl) {
		this.refUrl = refUrl;
	}

}