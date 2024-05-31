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
            <@tist.breadCrumbs returnLink="/admin/app-nap" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-nap/update.html" />
                    <#else />
                    <#assign action="/admin/app-nap/add.html" />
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
                                <label class="col-md-4 required">個資使用同意</label>
                                <div class="col-md-8">
                                    <@tist.checkboxs path="main.agreePrivacyPolicy" options={ "true": "同意"}/>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申請日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appDate" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.personId" attributes='required' />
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
                            <div class="col-md-12">
                                <label class="col-md-2 required">檔案上傳<br />*表示必要</label>
                                <div class="col-md-10">
                                    <ul class="list-inline">
                                        <li>*身分證正反面</li>
                                        <li>*同意蓋章文件或平板上簽名</li>
                                        <li>戶口名簿</li>
                                        <li>其他相關證明文件(例如：學生證、重大傷病卡、身障手冊)等</li>
                                    </ul>
                                    <br />
                                    <@tist.multiFile path="main.attachs" />
                                </div>
                            </div>
                        </div>
                        <div class="col-md-12">
                            <@tist.processButtons baseUrl="/admin/app-nap" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
