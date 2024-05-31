<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs returnLink="/admin/daycare-agency" />
            <section class="content">
                <#if (daycareAgency.id)??>
                    <#assign action="/admin/daycare-agency/update.html" />
                    <#else />
                    <#assign action="/admin/daycare-agency/add.html" />
                </#if>
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="daycareAgency.id" />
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
                                <label class="col-md-2">機構統編</label>
                                <div class="col-md-10">${(daycareAgency.no)!}</div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">機構名稱</label>
                                <div class="col-md-10">${(daycareAgency.name)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">機構類別</label>
                                <div class="col-md-8">${(daycareAgency.type.name)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">機構性質</label>
                                <div class="col-md-8">${(daycareAgency.property.name)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡人姓名</label>
                                <div class="col-md-8">${(daycareAgency.conName)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-2">是否已接洽</label>
                                <div class="col-md-10">
                                    <@tist.radioButtons path="daycareAgency.confirmed" options={ "true": "是", "": "否"} />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">聯絡電話</label>
                                <div class="col-md-8">${(daycareAgency.tel)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">傳真</label>
                                <div class="col-md-8">${(daycareAgency.fax)!}</div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">機構地址</label>
                                <div class="col-md-10">${(daycareAgency.addr)!}</div>
                            </div>
                        </div>
                        <#if (daycareAgency.id)??>
                            <button type="submit" class="btn btn-raised btn-info">
                                <@spring.message "admin.button.edit" />
                            </button>
                            <#else />
                            <button type="submit" class="btn btn-raised btn-info">
                                <@spring.message "admin.button.add" />
                            </button>
                        </#if>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
