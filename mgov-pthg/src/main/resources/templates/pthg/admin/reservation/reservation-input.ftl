<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/app-reservation-help.js" />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/reservation/update.html" />
                    <#else />
                    <#assign action="/admin/reservation/add.html" />
                </#if>
                <form role="form" action="<@spring.url action />" method="post" enctype="multipart/form-data" class="tist-validate">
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
                                <label class="col-md-4">預約編號</label>
                                <div class="col-md-8" style="color:blue;font-size:16px;font-weight:bold;text-align:center;background-color:pink;">
                                	系統自動產生
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">申辦類型</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.appType.id" options=appTypes attributes="required"  />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">預約日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appDate" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appUserName" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appUserId" attributes='required' />
									<div class="checkbox no-margin">
                                        <@tist.checkboxs path="main.aboriginal" options={"true":"原住民"} />
                                    </div>
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡電話</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.tel" />
                                </div>
                            </div>
                            <div class="form-group col-md-12" id="census">
                                <label class="col-md-2 required">戶籍所在地</label>
                                <div class="col-md-10">
                                    <@tist.address cityPath="main.zapCity.id" townPath="main.zapTown.id" villagePath="main.zapVillage.id" addressPath="main.zapRoad" />
                                </div>
                            </div>
                            <div class="form-group col-md-12" id="connection">
                                <label class="col-md-2 required">通訊住址</label>
                                <div class="col-md-10">
                                    <div class="checkbox no-margin">
                                        <input type="checkbox" id="sameZap" />
                                        <label for="sameZap" class="checkbox-inline same-zap">同戶籍地址</label>
                                    </div>
                                    <@tist.address cityPath="main.conCity.id" townPath="main.conTown.id" villagePath="main.conVillage.id" addressPath="main.conRoad" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">指定承辦人員</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.underTaker.id" options=underTakers attributes='required' />
                                </div>
                            </div>
                        </div>
                        <div class="col-md-12">
                            <button type="submit" class="btn btn-raised btn-info">暫存</button>
                            <button type="submit" class="btn btn-raised btn-info">補件重送</button>
                            <button type="submit" class="btn btn-raised btn-info">儲存並送件</button>
                            <button type="submit" class="btn btn-raised btn-success">拋轉</button>
                            <button type="submit" class="btn btn-raised btn-success">結案</button>
                            <button type="submit" class="btn btn-raised btn-danger">退件</button>
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
