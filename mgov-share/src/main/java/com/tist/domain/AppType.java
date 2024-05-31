package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 申請案號編碼規則
 * 
 * @author Franky
 */
public enum AppType implements Encodable {
    預約案件("Z1", ""),
    低中低收入戶扶助("A1", ""),
    中低老人生活津貼("B1", ""),
    身心障礙者生活津貼("D1", ""),
    急難救助("E1", ""),
    智慧卡("F1", ""),
    災害補助("G1", ""),
    行旅急難救助("E2", ""),
    特境家庭生活扶助("H1", "app-swis"),
    中低兒少生活扶助("H2", "app-swis"),
    弱勢兒少緊急生活扶助("H3", "app-swis"),
    父母未就業育兒津貼("H4", "app-umemploy-parenting"),
    國民年金所得未達一定標準保費減免("I1", "app-nap"),
    身心障礙日間照顧及住宿式照顧費用補助("J1", "app-dcc"),
    低收入戶身障者租屋補助("J2", "app-ralipd"),
    中低收入老人特照津貼("J3", "app-opsca"),
    傷病醫療看護費補助("J4", "app-imcs"),
    身心障礙證明換證("K1", "app-dm"),
    身障停車證("K2", "app-dpp");

    private String code;
    private String name;

    private AppType(String code, String name) {
        this.code = code;
        this.name = name;
    }

    @Override
    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

}
