package com.tist.domain;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * 前台連結
 * 
 * @author Franky
 *
 */
@Entity
@Table(name = "home_link_")
public class HomeLink extends AbstractEntity {

    private static final long serialVersionUID = -4062751413975449792L;

    /** 連結類型 */
    private HomeLinkType type;

    /** 圖檔 */
    private FileAttach attach;

    /** 標題 */
    private String title;

    /** 連結網址 */
    private String url;

    /** 所屬單位 */
    private Department depart;

    @Column(name = "type_", length = 10)
    public HomeLinkType getType() {
        return type;
    }

    public void setType(HomeLinkType type) {
        this.type = type;
    }

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "attach_id_")
    public FileAttach getAttach() {
        return attach;
    }

    public void setAttach(FileAttach attach) {
        this.attach = attach;
    }

    @Column(name = "title_")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "url_")
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @ManyToOne
    @JoinColumn(name = "depart_id_")
    public Department getDepart() {
        return depart;
    }

    public void setDepart(Department depart) {
        this.depart = depart;
    }

}
