package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 * The persistent class for the helper_config database table.
 * 
 */
@Entity
@Table(name = "helper_config_")
@NamedQuery(name = "HelperConfig.findAll", query = "SELECT h FROM HelperConfig h")
public class HelperConfig extends AbstractEntity {
	private static final long serialVersionUID = 1L;

	// @Id
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	// private int id;

	private int sequence;

	private String name;

	private String no;

	private int value;

	public HelperConfig() {
	}

	// public int getId() {
	// return this.id;
	// }
	//
	// public void setId(int id) {
	// this.id = id;
	// }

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

	public void setNo(String type) {
		this.no = type;
	}

	@Column(name = "value_")
	public int getValue() {
		return this.value;
	}

	public void setValue(int value) {
		this.value = value;
	}

	@Column(name = "sequence_")
	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

}