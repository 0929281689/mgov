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
            <@tist.breadCrumbs returnLink="/admin/app-dcc" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-dcc/update.html" />
                    <#else />
                    <#assign action="/admin/app-dcc/add.html" />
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
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <@tist.text path="main.appPerson.personId" attributes='required' />
                                        <span class="input-group-btn">
                                            <button type="button" class="btn btn-raised btn-success disabled">帶入相關資料</button>
                                         </span>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">姓名</label>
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
                                    <@tist.radioButtons path="main.appPerson.gender" options=genders />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申請日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appDate" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">證件備齊日</label>
                                <div class="col-md-4">
                                    <@tist.dateText path="main.docokDate" attributes='required' />
                                </div>
                                <div class="col-md-4">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="sameAppDate" />
                                        <label for="sameAppDate" class="checkbox-inline same-app-date">同申請日期</label>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙類別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.cripType.id" options={"":"請選擇..."}+cripTypes />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙等級</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.cripLevel" options={"":"請選擇..."}+cripLevels />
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
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">戶籍地址</label>
                                <div class="col-md-10">
                                    <@tist.address cityPath="main.appPerson.zapCity.id" 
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
                                <label class="col-md-4">聯絡電話1</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.tel1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">手機號碼1</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.mobile1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡電話2</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.tel2" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">手機號碼2</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.mobile2" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">居住狀況</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons path="main.liveType" options=liveTypes />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">遷入日期/縣市鄉鎮</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.liveDate" />
                                    <@tist.address cityPath="main.liveCity.id" townPath="main.liveTown.id" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12">
                                <label class="col-md-2">居住情形</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.liveStatus.id" options={"":"請選擇"}+liveStatuses />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">補助資格</label>
                                <div class="col-md-10">
                                <@tist.radioButtons path="main.helpType.id" options=helpTypes />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">經濟狀況</label>
                                <div class="col-md-8">
                                <@tist.radioButtons path="main.lowIncome" options={"":"非低收入戶","true":"低收入戶"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">補助身分</label>
                                <div class="col-md-8">
                                <@tist.radioButtons path="main.helpStatus.id" options=helpStatuses />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">托育養護性質</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.helpNature.id" options=helpNatures />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12">
                                <label class="col-md-2">托育養護機構</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.daycareAgency.id" options={"":"請選擇..."}+daycareAgencys />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">入院日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.inDate" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">離院日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.outDate" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.contactName" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡人電話</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.contactTel" />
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
                            <@tist.processButtons baseUrl="/admin/app-dcc" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
