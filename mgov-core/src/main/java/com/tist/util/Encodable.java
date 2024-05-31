package com.tist.util;

/**
 * 可編碼，主要是提供給enum統一的介面作為轉換編碼到enum
 * 
 * @author Franky
 */
public interface Encodable {

    /**
     * 取得對應的代碼
     * 
     * @return
     */
    String getCode();
}
