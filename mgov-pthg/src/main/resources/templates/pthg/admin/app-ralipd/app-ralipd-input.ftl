<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/app-help.js" />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs returnLink="/admin/app-ralipd" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-ralipd/update.html" />
                    <#else />
                    <#assign action="/admin/app-ralipd/add.html" />
                </#if>
                <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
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
                                <label class="col-md-4 required">申請案號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        ${(main.appNo)!}
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">審核／案件狀態</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        ${(main.status)!}
                                    </div>
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申請日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appDate" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">項目別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect attributes='required' path="main.item.id" options={"":"請選擇..."}+items />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <@tist.text path="main.appPerson.personId" attributes='required' />
                                        <span class="input-group-btn">
                                            <button class="btn btn-raised btn-success">查身障</button>
                                         </span>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">性別</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons attributes='required' path="main.appPerson.gender" options=genders />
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
                            <div class="form-group col-md-12">
                                <label class="col-md-2">申請次數</label>
                                <div class="col-md-10">
                                    <@tist.text path="main.applyTimes" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙類別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.cripType.id" options={ "": "請選擇..."}+cripTypes />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙等級</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.cripLevel" options={ "": "請選擇..."}+cripLevels />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">鑑定日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.identDate" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">重新鑑定年月</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.reidentYm" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡電話</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <span class="input-group-addon">(日)</span>
                                        <@tist.text path="main.appPerson.tel1" />
                                        <span class="input-group-addon">(夜)</span>
                                        <@tist.text path="main.appPerson.tel2" />
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">手機號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.mobile1" />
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
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">租賃地址</label>
                                <div class="col-md-10">
                                    <@tist.address 
                                        cityPath="main.leaseCity.id" 
                                        townPath="main.leaseTown.id" 
                                        villagePath="main.leaseVill.id"
                                        linPath="main.leaseLin" 
                                        addressPath="main.leaseAddr"
                                        attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">居住狀況</label>
                                <div class="col-md-5">
                                    <@tist.checkboxs path="main.lived" options={ "true": "世居"} />
                                </div>
                                <div class="col-md-5">
                                    <@tist.checkboxs path="main.houseIllegal" options={ "true": "違建"} />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申請年度</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.appYear" attributes='required' />
                                    <span class="input-group-addon">(YYY)</span>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">租賃到期日</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.leaseExpireDate" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">租賃面積</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.area" />
                                    <span class="input-group-addon">坪/平方公尺</span>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">每月租金</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.monthlyRent" attributes='required' />
                                    <span class="input-group-addon">元</span>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">每月領有其他補助金</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.otherGrant" />
                                    <span class="input-group-addon">元</span>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請人及其同住扶養者是否另有住宅</label>
                                <div class="input-group col-md-8">
                                    <@tist.radioButtons path="main.otherHouse" options={ "true": "是", "": "否"} />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">代理人身分證字號</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.deputyId" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">代理人姓名</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.deputyName" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">與申請人關係</label>
                                <div class="input-group col-md-8">
                                    <@tist.singleSelect path="main.deputyRel.id" options={"":"請選擇..."}+deputyRels />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">代理人電話</label>
                                <div class="input-group col-md-8">
                                    <@tist.text path="main.deputyTel" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">領款人局(行)號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawBankno" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">領款人帳號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawAcctno" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">領款人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawName" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">領款人身分證字號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.drawId" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">備註說明</label>
                                <div class="col-md-10">
                                    <@tist.textarea path="main.memo" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">案件所屬鄉鎮</label>
                                <div class="col-md-10">
                                    <@tist.address 
                                        cityPath="main.caseCity.id" 
                                        townPath="main.caseTown.id"
                                        attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <button type="button" class="btn btn-raised btn-success">一次告知單</button>
                            </div>
                            <div class="col-md-12">
                                <label class="col-md-2 required">檔案上傳</label>
                                <div class="col-md-10">
                                    <@tist.multiFile path="main.attachs" />
                                </div>
                            </div>
                        </div>
                        <div class="col-md-12">
                            <@tist.processButtons baseUrl="/admin/app-ralipd" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
