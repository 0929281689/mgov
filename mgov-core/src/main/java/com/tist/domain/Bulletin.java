package com.tist.domain;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

/**
 * 公佈欄
 * 
 * @author Franky
 */
@Entity
@Table(name = "bulletin_")
@DiscriminatorValue("bulletin")
public class Bulletin extends AppForm {

    private static final long serialVersionUID = -8139329337802039482L;

    /** 公告單位 */
    private Department depart;

    /** 夾帶附件 */
    private List<FileAttach> attachs;

    @ManyToOne
    @JoinColumn(name = "depart_id_")
    public Department getDepart() {
        return depart;
    }

    public void setDepart(Department depart) {
        this.depart = depart;
    }

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "bulletin_attach_",
        joinColumns = { @JoinColumn(name = "bulletin_id_") },
        inverseJoinColumns = { @JoinColumn(name = "attach_id_") },
        uniqueConstraints = @UniqueConstraint(columnNames = { "bulletin_id_", "attach_id_" }))
    public List<FileAttach> getAttachs() {
        return attachs;
    }

    public void setAttachs(List<FileAttach> attachs) {
        this.attachs = attachs;
    }

}
