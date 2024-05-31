package com.tist.domain;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

/**
 * 父母未就業家庭育兒津貼
 * 
 * @author Franky
 */
@SuppressWarnings("serial")
@Entity
@Table(name = "app_umemploy_parenting_")
@DiscriminatorValue("umemploy")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppUnemployParenting extends AppHelp {

    public AppUnemployParenting() {
        setAppType(AppType.父母未就業育兒津貼);
    }

    private AppHelpPerson father;
    private AppHelpPerson mother;
    private List<AppHelpPerson> children;
    private Boolean appPersonObtainEmployment;
    private Boolean fatherObtainEmployment;
    private Boolean motherObtainEmployment;

    /**
     * 父親資料
     * 
     * @return
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "father_id_")
    public AppHelpPerson getFather() {
        return father;
    }

    public void setFather(AppHelpPerson father) {
        this.father = father;
    }

    /**
     * 母親資料
     * 
     * @return
     */
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "mother_id_")
    public AppHelpPerson getMother() {
        return mother;
    }

    public void setMother(AppHelpPerson mother) {
        this.mother = mother;
    }

    /**
     * 小孩資料
     * 
     * @return
     */
    @ManyToMany(cascade = { CascadeType.ALL })
    @JoinTable(
        name = "app_umemploy_parenting_child_",
        joinColumns = { @JoinColumn(name = "umemploy_parenting_id_") },
        inverseJoinColumns = { @JoinColumn(name = "child_id_") })
    public List<AppHelpPerson> getChildren() {
        return children;
    }

    public void setChildren(List<AppHelpPerson> children) {
        this.children = children;
    }

    /**
     * 申請人是否就業
     * 
     * @return
     */
    @Column(name = "app_person_obtain_employment_")
    public Boolean getAppPersonObtainEmployment() {
        return appPersonObtainEmployment;
    }

    public void setAppPersonObtainEmployment(Boolean appPersonObtainEmployment) {
        this.appPersonObtainEmployment = appPersonObtainEmployment;
    }

    /**
     * 父親是否就業
     * 
     * @return
     */
    @Column(name = "father_obtain_employment_")
    public Boolean getFatherObtainEmployment() {
        return fatherObtainEmployment;
    }

    public void setFatherObtainEmployment(Boolean fatherObtainEmployment) {
        this.fatherObtainEmployment = fatherObtainEmployment;
    }

    /**
     * 母親是否就業
     * 
     * @return
     */
    @Column(name = "mother_obtain_employment_")
    public Boolean getMotherObtainEmployment() {
        return motherObtainEmployment;
    }

    public void setMotherObtainEmployment(Boolean motherObtainEmployment) {
        this.motherObtainEmployment = motherObtainEmployment;
    }
}
