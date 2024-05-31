package com.tist.bean.welfare;

public class SwisWelfare extends BaseWelfare {

    private String appNo;
    private String villNo;
    private String idNo;
    private String cname;
    private String appDate;
    private String zapAddr;
    private String conAddr;
    private String tel;
    private String mobile;
    private String beforeYn;
    private String birthday;
    private String sex;
    private String ident;
    private String jobCode;
    private String jobDesc;
    private String edu;
    private String memo;
    private String socType;
    private String cripType;
    private String cripLevel;
    private String startYm;
    private String untilYm;
    private String grantMny;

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
            "cripType",
            "cripLevel",
            "startYm",
            "untilYm",
            "grantMny" };
    }

    public String getAppNo() {
        return appNo;
    }

    public void setAppNo(String appNo) {
        this.appNo = appNo;
    }

    public String getVillNo() {
        return villNo;
    }

    public void setVillNo(String villNo) {
        this.villNo = villNo;
    }

    public String getIdNo() {
        return idNo;
    }

    public void setIdNo(String idNo) {
        this.idNo = idNo;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public String getAppDate() {
        return appDate;
    }

    public void setAppDate(String appDate) {
        this.appDate = appDate;
    }

    public String getZapAddr() {
        return zapAddr;
    }

    public void setZapAddr(String zapAddr) {
        this.zapAddr = zapAddr;
    }

    public String getConAddr() {
        return conAddr;
    }

    public void setConAddr(String conAddr) {
        this.conAddr = conAddr;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getBeforeYn() {
        return beforeYn;
    }

    public void setBeforeYn(String beforeYn) {
        this.beforeYn = beforeYn;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getIdent() {
        return ident;
    }

    public void setIdent(String ident) {
        this.ident = ident;
    }

    public String getJobCode() {
        return jobCode;
    }

    public void setJobCode(String jobCode) {
        this.jobCode = jobCode;
    }

    public String getJobDesc() {
        return jobDesc;
    }

    public void setJobDesc(String jobDesc) {
        this.jobDesc = jobDesc;
    }

    public String getEdu() {
        return edu;
    }

    public void setEdu(String edu) {
        this.edu = edu;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getSocType() {
        return socType;
    }

    public void setSocType(String socType) {
        this.socType = socType;
    }

    public String getCripType() {
        return cripType;
    }

    public void setCripType(String cripType) {
        this.cripType = cripType;
    }

    public String getCripLevel() {
        return cripLevel;
    }

    public void setCripLevel(String cripLevel) {
        this.cripLevel = cripLevel;
    }

    public String getStartYm() {
        return startYm;
    }

    public void setStartYm(String startYm) {
        this.startYm = startYm;
    }

    public String getUntilYm() {
        return untilYm;
    }

    public void setUntilYm(String untilYm) {
        this.untilYm = untilYm;
    }

    public String getGrantMny() {
        return grantMny;
    }

    public void setGrantMny(String grantMny) {
        this.grantMny = grantMny;
    }

}
