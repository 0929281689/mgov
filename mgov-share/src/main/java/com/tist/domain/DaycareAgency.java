package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * 托育養護機構
 * 
 * @author Franky
 */
@Entity
@Table(name = "daycare_agency_")
public class DaycareAgency extends AbstractEntity {

    private static final long serialVersionUID = -896869070101962968L;

    /** 編號 */
    private String no;

    /** 名稱 */
    private String name;

    /** 機關統編 */
    private String orgId;

    /** 機構類別 */
    private SysConfig type;

    /** 機構性質 */
    private SysConfig property;

    /** 聯絡電話 */
    private String tel;

    /** 傳真 */
    private String fax;

    /** 聯絡人姓名 */
    private String conName;

    /** 機構地址 */
    private String addr;

    /** 是否已與該機構接洽過 */
    private Boolean confirmed;

    /** jxls reader設定nested 屬性有問題，所以另開屬性接值 */
    private String typeNo;

    /** jxls reader設定nested 屬性有問題，所以另開屬性接值 */
    private String propertyNo;

    @Column(name = "no_")
    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    @Column(name = "name_")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "confirmed_")
    public Boolean getConfirmed() {
        return confirmed;
    }

    public void setConfirmed(Boolean confirmed) {
        this.confirmed = confirmed;
    }

    @Column(name = "org_id_", length = 8)
    public String getOrgId() {
        return orgId;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    @ManyToOne
    @JoinColumn(name = "type_id_")
    public SysConfig getType() {
        return type;
    }

    public void setType(SysConfig type) {
        this.type = type;
    }

    @ManyToOne
    @JoinColumn(name = "property_id_")
    public SysConfig getProperty() {
        return property;
    }

    public void setProperty(SysConfig property) {
        this.property = property;
    }

    @Column(name = "tel_", length = 30)
    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    @Column(name = "fax_", length = 30)
    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    @Column(name = "con_name_")
    public String getConName() {
        return conName;
    }

    public void setConName(String conName) {
        this.conName = conName;
    }

    @Column(name = "addr_")
    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    @Transient
    public String getTypeNo() {
        return typeNo;
    }

    public void setTypeNo(String typeNo) {
        this.typeNo = typeNo;
    }

    @Transient
    public String getPropertyNo() {
        return propertyNo;
    }

    public void setPropertyNo(String propertyNo) {
        this.propertyNo = propertyNo;
    }

}
