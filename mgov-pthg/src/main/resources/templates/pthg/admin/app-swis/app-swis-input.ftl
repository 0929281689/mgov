<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/app-help.js" />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini sidebar-collapse">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs returnLink="/admin/app-swis/${swisType}" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-swis/update.html" />
                    <#else />
                    <#assign action="/admin/app-swis/add.html" />
                </#if>
                <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <input type="hidden" name="swisType.id" value="${swisTypeId}" />
                    <@spring.formHiddenInput path="main.id" />
                    <@spring.formHiddenInput path="main.caseTown" />
                    <ul class="nav nav-tabs">
                        <li class="active">
                            <a href="#">
                                <@tist.currentMenuName />
                            </a>
                        </li>
                    </ul>
                    <div class="con_main col-md-12">
                        <div class="nav-content">
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">案件年度</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.caseYear" attributes='required' />
                                    <span class="input-group-addon">(YYY)</span>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申請日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appDate" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">個資使用同意</label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.agreePrivacyPolicy" options={ "true": "同意"}/>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <span class="input-group-btn">
                                            <@tist.singleSelect path="main.appPerson.nateCode.id" options=nateCodes />
                                        </span>
                                        <@tist.text path="main.appPerson.personId" attributes='required' />
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申請人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.name" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">出生日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appPerson.birthday" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">性別</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons attributes='required' path="main.appPerson.gender" options=genders />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">戶籍地址</label>
                                <div class="col-md-10">
                                    <@tist.address 
                                        cityPath="main.appPerson.zapCity.id" 
                                        townPath="main.appPerson.zapTown.id" 
                                        villagePath="main.appPerson.zapVill.id" 
                                        linPath="main.appPerson.zapLin"
                                        addressPath="main.appPerson.zapAddr"
                                        attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">通訊地址</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="sameZap" />
                                        <label for="sameZap" class="checkbox-inline same-zap">同戶籍地址</label>
                                    </div>
                                    <@tist.address 
                                        cityPath="main.appPerson.conCity.id" 
                                        townPath="main.appPerson.conTown.id" 
                                        villagePath="main.appPerson.conVill.id"
                                        linPath="main.appPerson.conLin" 
                                        addressPath="main.appPerson.conAddr"
                                        attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">聯絡電話</label>
                                <div class="col-md-8">
                                        <@tist.text path="main.appPerson.tel1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">手機號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.mobile1" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">婚姻狀況</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.appPerson.marry.id" options={"":"請選擇..."}+marrys />
                                </div>
                            </div>
                            <div class="col-md-12">
                                <label class="col-md-2 required">扶助事項</label>
                                <div class="col-md-10">
<#list helpReasonItems?keys as mainKey>
    <#assign mainValue=helpReasonItems[mainKey] />
    <@tist.checkboxs path="main.helpReasonsIds" options={mainKey:mainValue}/>
</#list>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">證件備齊日</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.docokDate" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">金融機構</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.payType.id" options={"":"請選擇..."}+payTypes />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">受款人</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="samePersonId" />
                                        <label for="samePersonId" class="checkbox-inline same-person">同申請人</label>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 same-personId">
                                <label class="col-md-4">受款人身份證字號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawId" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 same-personName">
                                <label class="col-md-4">受款人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawName" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">受款人局號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawBankno" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">受款人帳號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawAcctno" />
                                </div>
                            </div>
                            <div class="col-md-12">
                                <label class="col-md-2 required">檔案上傳<br />*表示必要</label>
                                <div class="col-md-10">
<#if swisConfig.no?lower_case = "swis_d1_aidr">
                                    <ul class="list-inline">
                                        <li>*申請人郵局存簿封面影本</li>
                                        <li>*同意蓋章文件或平板上簽名</li>
                                        <li>其他相關證明文件(例如：診斷證明、勞保加退保證明、通常保護令影本、死亡證明、離婚判決書及確定書證明、重大傷病卡、在監證明、身障手冊影本)等</li>
                                    </ul>
<#elseif swisConfig.no?lower_case = "swis_e1_aidr">
                                    <ul class="list-inline">
                                        <li>*身分證正反面</li>
                                        <li>*郵局存簿封面影本</li>
                                        <li>*同意蓋章文件或平板上簽名</li>
                                        <li>中低收入證明</li>
                                        <li>其他相關證明文件等</li>
                                    </ul>
<#elseif swisConfig.no?lower_case = "swis_e5_aidr">
                                    <ul class="list-inline">
                                        <li>*身分證正反面</li>
                                        <li>*郵局存簿封面影本</li>
                                        <li>*同意蓋章文件或平板上簽名</li>
                                        <li>中低收入證明</li>
                                        <li>其他相關證明文件等</li>
                                    </ul>
</#if>
                                    <br />
                                    <@tist.multiFile path="main.attachs" />
                                </div>
                            </div>
                        </div>
                        <div class="col-md-12">
                            <@tist.processButtons baseUrl="/admin/app-swis/${swisType}" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
