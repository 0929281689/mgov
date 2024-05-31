package com.tist.domain;

import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

/**
 * 國民年金所得未達一定標準保費減免申請檔
 * 
 * @author Franky
 */
@SuppressWarnings("serial")
@Entity
@Table(name = "app_nap_")
@DiscriminatorValue("nap")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppNap extends AppHelp {

    public AppNap() {
        setAppType(AppType.國民年金所得未達一定標準保費減免);
    }
}