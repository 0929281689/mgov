package com.tist.domain;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 影音檔
 * 
 * @author Franky
 */
@Entity
@Table(name = "movie_")
@DiscriminatorValue("movie")
public class Movie extends AppForm {

    private static final long serialVersionUID = 2791624339859924971L;

}
