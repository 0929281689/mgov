package com.tist.bean;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.data.domain.Sort.Order;

/**
 * 紀錄查詢相關資訊，跳頁資訊，查詢條件
 * 
 * @author Franky
 */
public class QueryContext {

    /** 每頁筆數 */
    private int size;

    /** 頁碼 */
    private int page;

    /** 排序設定 */
    private Map<String, String> sorts;

    /**
     * 查詢條件，key的規則為
     * 運算符號-Entity屬性名稱，相關運算符號請參閱com.tist.jpa.criteria.predicate，value的部份則會設定前比對對應的屬性型態再進行轉換並與rawConditions的條件合併
     */
    private Map<String, String> conditions;

    /**
     * 查詢條件，key的規則同conditions，但是value的部份就直接帶正確的型態，不進行額外的型態轉換
     */
    private Map<String, Object> rawConditions;

    /**
     * 預設第一頁，每頁15筆
     */
    public QueryContext() {
        this(0, 15);
    }

    /**
     * 設定查詢第幾頁與每頁筆數
     * 
     * @param page
     *            頁碼，從0開始
     * @param size
     *            每頁筆數
     */
    public QueryContext(int page, int size) {
        this.page = page;
        this.size = size;
        sorts = new HashMap<>();
        conditions = new HashMap<>();
        rawConditions = new HashMap<>();
    }

    /**
     * 轉換成Sprint Data的Pageable
     * 
     * @return
     */
    public Pageable asPageable() {
        Pageable pageable;
        Sort sort = null;
        if (!sorts.isEmpty()) {
            List<Order> orders = sorts
                .entrySet()
                .stream()
                .filter(entry -> !StringUtils.isEmpty(entry.getValue()))
                .map(entry -> {
                    String direction = StringUtils.upperCase(entry.getValue());
                    return new Order(Direction.valueOf(direction), entry.getKey());
                })
                .collect(Collectors.toList());

            if (!orders.isEmpty()) {
                sort = new Sort(orders);
            }
        }
        pageable = new PageRequest(page, size, sort);
        return pageable;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Map<String, String> getSorts() {
        return sorts;
    }

    public void setSorts(Map<String, String> sorts) {
        this.sorts = sorts;
    }

    public Map<String, String> getConditions() {
        return conditions;
    }

    public void setConditions(Map<String, String> conditions) {
        this.conditions = conditions;
    }

    public Map<String, Object> getRawConditions() {
        return rawConditions;
    }

    public void setRawConditions(Map<String, Object> rawConditions) {
        this.rawConditions = rawConditions;
    }

}
