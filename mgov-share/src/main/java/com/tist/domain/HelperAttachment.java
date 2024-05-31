package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 * The persistent class for the helper_attachment database table.
 * 
 */
@Entity
@Table(name = "helper_attachment_")
@NamedQuery(name = "HelperAttachment.findAll", query = "SELECT h FROM HelperAttachment h")
public class HelperAttachment extends AbstractEntity {
	private static final long serialVersionUID = 1L;

	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// private int id;

	private String description;

	private String no;

	private int status;

	private HelperWelfare welfare;

	public HelperAttachment() {
	}

	// public int getId() {
	// return this.id;
	// }
	//
	// public void setId(int id) {
	// this.id = id;
	// }

	@Column(name = "description_")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "no_")
	public String getNo() {
		return this.no;
	}

	public void setNo(String no) {
		this.no = no;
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
		return this.welfare;
	}

	public void setWelfare(HelperWelfare helperWelfare) {
		this.welfare = helperWelfare;
	}

}