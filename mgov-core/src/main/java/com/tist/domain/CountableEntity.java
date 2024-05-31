package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

/**
 * 可統計資料
 * 
 * @author Franky
 *
 */
@MappedSuperclass
public class CountableEntity extends AbstractEntity {

    private static final long serialVersionUID = 9167996426437491269L;

    /** 點擊次數 */
    private Long clickNumber;

    @Column(name = "click_number_")
    public Long getClickNumber() {
        return clickNumber;
    }

    public void setClickNumber(Long clickNumber) {
        this.clickNumber = clickNumber;
    }
}
