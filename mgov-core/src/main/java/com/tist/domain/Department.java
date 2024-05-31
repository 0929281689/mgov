package com.tist.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import org.hibernate.validator.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 單位
 * 
 * @author Franky
 */
@Entity
@Table(
    name = "department_",
    indexes = { @Index(columnList = "left_"), @Index(columnList = "right_") })
public class Department extends AbstractEntity {

    private static final long serialVersionUID = -6757244366428698093L;

    /** 編號 */
    private String no;

    /** 名稱 */
    private String name;

    /** 階級 */
    private Integer level;

    /** 類型 */
    private List<DepartmentType> types;

    /** 開通縣市虛擬化及平台 */
    private Boolean open;

    /** 縣市按鈕圖 */
    private FileAttach photo;

    /** 上層單位 */
    private Department parent;

    /** 縣市 */
    private CountryCode city;

    /** 鄉鎮區 */
    private CountryCode town;

    /** 村里 */
    private CountryCode village;

    /** 地址 */
    private String address;

    /** tree node left number */
    private Integer left;

    /** tree node right number */
    private Integer right;

    @NotEmpty
    @Column(name = "no_", unique = true, nullable = false)
    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    @NotEmpty
    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "level_")
    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    @ElementCollection
    @CollectionTable(
        name = "department_type_",
        joinColumns = @JoinColumn(name = "department_id_"),
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "department_id_", "type_" }))
    @Column(name = "type_")
    public List<DepartmentType> getTypes() {
        if (null == types) {
            types = new ArrayList<>();
        }
        return types;
    }

    public void setTypes(List<DepartmentType> types) {
        this.types = types;
    }

    @Column(name = "open_")
    public Boolean getOpen() {
        return open;
    }

    public void setOpen(Boolean open) {
        this.open = open;
    }

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "photo_id_")
    public FileAttach getPhoto() {
        return photo;
    }

    public void setPhoto(FileAttach photo) {
        this.photo = photo;
    }

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "parent_id_")
    public Department getParent() {
        return parent;
    }

    public void setParent(Department parent) {
        this.parent = parent;
    }

    @Transient
    public String getTypeDescription() {
        if (types != null) {

            return types
                .stream()
                .map(DepartmentType::toString)
                .collect(Collectors.joining(","));
        }
        return "";
    }

    @Transient
    public String getOpenDescription() {
        return Boolean.TRUE.equals(open) ? "開通" : "未開通";
    }

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "city_id_")
    public CountryCode getCity() {
        return city;
    }

    public void setCity(CountryCode city) {
        this.city = city;
    }

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "town_id_")
    public CountryCode getTown() {
        return town;
    }

    public void setTown(CountryCode town) {
        this.town = town;
    }

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "village_id_")
    public CountryCode getVillage() {
        return village;
    }

    public void setVillage(CountryCode village) {
        this.village = village;
    }

    @Column(name = "address_")
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Column(name = "left_")
    public Integer getLeft() {
        return left;
    }

    public void setLeft(Integer left) {
        this.left = left;
    }

    @Column(name = "right_")
    public Integer getRight() {
        return right;
    }

    public void setRight(Integer right) {
        this.right = right;
    }

}
