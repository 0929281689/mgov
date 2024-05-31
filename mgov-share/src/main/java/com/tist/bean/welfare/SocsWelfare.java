package com.tist.bean.welfare;

public class SocsWelfare extends SwisWelfare {

    private String lowType;
    private String orgName;

    @Override
    protected String[] getDefinedFields() {
        return new String[] {
            "appNo",
            "villNo",
            "idNo",
            "cname",
            "appDate",
            "zapAddr",
            "conAddr",
            "tel",
            "mobile",
            "beforeYn",
            "birthday",
            "sex",
            "ident",
            "jobCode",
            "jobDesc",
            "edu",
            "memo",
            "socType",
            "lowType",
            "cripType",
            "cripLevel",
            "orgName",
            "startYm",
            "untilYm",
            "grantMny" };
    }

    public String getLowType() {
        return lowType;
    }

    public void setLowType(String lowType) {
        this.lowType = lowType;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

}
