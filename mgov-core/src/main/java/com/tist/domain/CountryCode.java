package com.tist.domain;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedAttributeNode;
import javax.persistence.NamedEntityGraph;
import javax.persistence.NamedEntityGraphs;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.validator.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 行政區代碼(縣市、鄉鎮區、村里)
 * 
 * @author Franky
 */
@Entity
@Table(name = "country_code_")
@NamedEntityGraphs({
    @NamedEntityGraph(
        name = "with-children",
        attributeNodes = { @NamedAttributeNode("children") }) })
public class CountryCode extends AbstractEntity {

    private static final long serialVersionUID = 4300000260420660347L;

    /** 行政區代碼 */
    private String code;

    /** 行政區名稱 */
    private String name;

    /** 郵遞區號 */
    private String zip;

    /** 行政區類型 */
    private CountryType type;

    /** 上層行政區 */
    private CountryCode parent;

    /** 下層行政區 */
    private List<CountryCode> children;

    @NotEmpty
    @Column(name = "code_", length = 10, nullable = false, unique = true)
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @NotEmpty
    @Column(name = "name_", length = 32, nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "zip_", length = 5)
    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    @Column(name = "type_")
    public CountryType getType() {
        return type;
    }

    public void setType(CountryType type) {
        this.type = type;
    }

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "parent_")
    public CountryCode getParent() {
        return parent;
    }

    public void setParent(CountryCode parent) {
        this.parent = parent;
    }

    @JsonIgnore
    @OneToMany(mappedBy = "parent")
    public List<CountryCode> getChildren() {
        return children;
    }

    public void setChildren(List<CountryCode> children) {
        this.children = children;
    }

    @JsonIgnore
    @Transient
    public String getTypeDescription() {
        return type.toString();
    }
}
