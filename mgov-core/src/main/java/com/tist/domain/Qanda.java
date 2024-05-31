package com.tist.domain;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 常見問答 Question and Answer
 * 
 * @author Franky
 */
@Entity
@Table(name = "qanda_")
@DiscriminatorValue("qanda")
public class Qanda extends AppForm {

    private static final long serialVersionUID = -7347879547232471987L;
}
