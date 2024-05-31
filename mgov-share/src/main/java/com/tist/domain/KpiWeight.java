package com.tist.domain;

import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.MapKeyColumn;
import javax.persistence.MapKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * KPI權重
 * 
 * @author Franky
 */
@Entity
@Table(name = "kpi_weight_")
public class KpiWeight extends AbstractEntity {

    private static final long serialVersionUID = -678360688422838395L;

    /** 年度 */
    private String year;

    /** 業務類別權重 */
    private Map<AppType, Double> appTypeWeights;

    /** 鄉鎮權重 */
    private Map<CountryCode, Double> townWeights;

    private Map<String, Double> simpleTownWeights;

    private Map<String, Double> townNameWeights;

    public KpiWeight() {
        appTypeWeights = new EnumMap<>(AppType.class);
        townWeights = new LinkedHashMap<>();
        simpleTownWeights = new LinkedHashMap<>();
        townNameWeights = new LinkedHashMap<>();
    }

    @Size(min = 3, max = 3)
    @Column(name = "year_", length = 3, unique = true)
    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    @ElementCollection
    @MapKeyColumn(name = "app_type_")
    @Column(name = "weight_")
    @CollectionTable(
        name = "kpi_weight_app_",
        joinColumns = @JoinColumn(name = "kpi_weight_id_"))
    public Map<AppType, Double> getAppTypeWeights() {
        return appTypeWeights;
    }

    public void setAppTypeWeights(Map<AppType, Double> appTypeWeights) {
        this.appTypeWeights = appTypeWeights;
    }

    @JsonIgnore
    @ElementCollection
    @MapKeyJoinColumn(name = "town_id_")
    @Column(name = "weight_")
    @CollectionTable(
        name = "kpi_weight_town_",
        joinColumns = @JoinColumn(name = "kpi_weight_id_"))
    public Map<CountryCode, Double> getTownWeights() {
        return townWeights;
    }

    public void setTownWeights(Map<CountryCode, Double> townWeights) {
        this.townWeights = townWeights;
    }

    @Transient
    public Map<String, Double> getSimpleTownWeights() {
        if (simpleTownWeights.isEmpty()) {
            for (Entry<CountryCode, Double> entry : getTownWeights().entrySet()) {
                simpleTownWeights.put(entry.getKey().getId(), entry.getValue());
            }
        }
        return simpleTownWeights;
    }

    public void setSimpleTownWeights(Map<String, Double> simpleTownWeights) {
        this.simpleTownWeights = simpleTownWeights;
    }

    @Transient
    public Map<String, Double> getTownNameWeights() {
        if (townNameWeights.isEmpty()) {
            for (Entry<CountryCode, Double> entry : getTownWeights().entrySet()) {
                townNameWeights.put(entry.getKey().getName(), entry.getValue());
            }
        }
        return townNameWeights;
    }

}
