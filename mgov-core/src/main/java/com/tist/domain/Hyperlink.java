package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.validator.constraints.NotEmpty;

/**
 * 超連結
 * 
 * @author Franky
 */
@Entity
@Table(name = "hyperlink_")
public class Hyperlink extends AbstractEntity {

    private static final long serialVersionUID = 2718644771561588877L;

    /** 標題 */
    private String title;

    /** 連結 */
    private String url;

    @NotEmpty
    @Column(name = "title_", nullable = false)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @NotEmpty
    @Column(name = "url_", nullable = false)
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

}
