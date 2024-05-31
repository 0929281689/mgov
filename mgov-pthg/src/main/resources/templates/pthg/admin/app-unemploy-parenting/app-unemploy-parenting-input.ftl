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
            <@tist.breadCrumbs returnLink="/admin/app-umemploy-parenting" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-umemploy-parenting/update.html" />
                    <#else />
                    <#assign action="/admin/app-umemploy-parenting/add.html" />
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
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">【申請人】</label>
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
                            <div class="form-group col-md-6">
                                <label class="col-md-4">性別</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons attributes='required' path="main.appPerson.gender" options=genders />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">婚姻狀況</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.appPerson.marry.id" options={"":"請選擇..."}+marrys />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">【父親】</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="faterSync" />
                                        <label for="faterSync" class="checkbox-inline same-person">同申請人</label>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 faterSync-personId">
                                <label class="col-md-4">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <span class="input-group-btn">
                                            <@tist.singleSelect path="main.father.nateCode.id" options=nateCodes />
                                        </span>
                                        <@tist.text path="main.father.personId" />
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 faterSync-name">
                                <label class="col-md-4">姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.father.name" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 faterSync-birthday">
                                <label class="col-md-4">出生日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.father.birthday" />
                                </div>
                            </div>
                            <div class="form-group col-md-12 faterSync-zap">
                                <label class="col-md-2">戶籍地址</label>
                                <div class="col-md-10">
                                    <@tist.address 
                                        cityPath="main.father.zapCity.id" 
                                        townPath="main.father.zapTown.id" 
                                        villagePath="main.father.zapVill.id" 
                                        linPath="main.father.zapLin"
                                        addressPath="main.father.zapAddr" />
                                </div>
                            </div>
                            <div class="form-group col-md-12 faterSync-con">
                                <label class="col-md-2">通訊地址</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="sameZap" />
                                        <label for="sameZap" class="checkbox-inline same-zap">同戶籍地址</label>
                                    </div>
                                    <@tist.address 
                                        cityPath="main.father.conCity.id" 
                                        townPath="main.father.conTown.id" 
                                        villagePath="main.father.conVill.id"
                                        linPath="main.father.conLin" 
                                        addressPath="main.father.conAddr" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 faterSync-tel1">
                                <label class="col-md-4">聯絡電話</label>
                                <div class="col-md-8">
                                        <@tist.text path="main.father.tel1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 faterSync-mobile1">
                                <label class="col-md-4">手機號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.father.mobile1" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">【母親】</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="moterSync" />
                                        <label for="moterSync" class="checkbox-inline same-person">同申請人</label>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 moterSync-personId">
                                <label class="col-md-4">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <span class="input-group-btn">
                                            <@tist.singleSelect path="main.mother.nateCode.id" options=nateCodes />
                                        </span>
                                        <@tist.text path="main.mother.personId" />
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 moterSync-name">
                                <label class="col-md-4">姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.mother.name" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 moterSync-birthday">
                                <label class="col-md-4">出生日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.mother.birthday" />
                                </div>
                            </div>
                            <div class="form-group col-md-12 moterSync-zap">
                                <label class="col-md-2">戶籍地址</label>
                                <div class="col-md-10">
                                    <@tist.address 
                                        cityPath="main.mother.zapCity.id" 
                                        townPath="main.mother.zapTown.id" 
                                        villagePath="main.mother.zapVill.id" 
                                        linPath="main.mother.zapLin"
                                        addressPath="main.mother.zapAddr" />
                                </div>
                            </div>
                            <div class="form-group col-md-12 moterSync-con">
                                <label class="col-md-2">通訊地址</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="sameZap" />
                                        <label for="sameZap" class="checkbox-inline same-zap">同戶籍地址</label>
                                    </div>
                                    <@tist.address 
                                        cityPath="main.mother.conCity.id" 
                                        townPath="main.mother.conTown.id" 
                                        villagePath="main.mother.conVill.id"
                                        linPath="main.mother.conLin" 
                                        addressPath="main.mother.conAddr" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 moterSync-tel1">
                                <label class="col-md-4">聯絡電話</label>
                                <div class="col-md-8">
                                        <@tist.text path="main.mother.tel1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 moterSync-mobile1">
                                <label class="col-md-4">手機號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.mother.mobile1" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">【孩子】</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="childSync" />
                                        <label for="childSync" class="checkbox-inline same-person">同申請人</label>
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-personId">
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <span class="input-group-btn">
                                            <@tist.singleSelect path="main.children[0].nateCode.id" options=nateCodes />
                                        </span>
                                        <@tist.text path="main.children[0].personId" attributes='required' />
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-name">
                                <label class="col-md-4 required">姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.children[0].name" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-birthday">
                                <label class="col-md-4 required">出生日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.children[0].birthday" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12 childSync-zap">
                                <label class="col-md-2 required">戶籍地址</label>
                                <div class="col-md-10">
                                    <@tist.address 
                                        cityPath="main.children[0].zapCity.id" 
                                        townPath="main.children[0].zapTown.id" 
                                        villagePath="main.children[0].zapVill.id" 
                                        linPath="main.children[0].zapLin"
                                        addressPath="main.children[0].zapAddr"
                                        attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-12 childSync-con">
                                <label class="col-md-2 required">通訊地址</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="sameZap" />
                                        <label for="sameZap" class="checkbox-inline same-zap">同戶籍地址</label>
                                    </div>
                                    <@tist.address 
                                        cityPath="main.children[0].conCity.id" 
                                        townPath="main.children[0].conTown.id" 
                                        villagePath="main.children[0].conVill.id"
                                        linPath="main.children[0].conLin" 
                                        addressPath="main.children[0].conAddr"
                                        attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-tel1">
                                <label class="col-md-4 required">聯絡電話</label>
                                <div class="col-md-8">
                                        <@tist.text path="main.children[0].tel1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-mobile1">
                                <label class="col-md-4 required">手機號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.children[0].mobile1" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-gender">
                                <label class="col-md-4">性別</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons attributes='required' path="main.children[0].gender" options=genders />
                                </div>
                            </div>
                            <div class="form-group col-md-6 childSync-marry">
                                <label class="col-md-4">婚姻狀況</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.children[0].marry.id" options={"":"請選擇..."}+marrys />
                                </div>
                            </div>
                            <div class="col-md-12">
                                <label class="col-md-2 required">檔案上傳<br />*表示必要</label>
                                <div class="col-md-10">
                                    <ul class="list-inline">
                                        <li>*父、母及幼童最近三個月戶口名簿</li>
                                        <li>*郵局存簿封面影本</li>
                                        <li>*同意蓋章文件或平板上簽名等</li>
                                    </ul>
                                    <br />
                                    <@tist.multiFile path="main.attachs" />
                                </div>
                            </div>
                        </div>
                        <div class="col-md-12">
                            <@tist.processButtons baseUrl="/admin/app-unemploy-parenting" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
