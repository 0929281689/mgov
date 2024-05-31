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
            <@tist.breadCrumbs returnLink="/admin/questionnaire-main" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/questionnaire-main/update.html" />
                    <#else />
                        <#assign action="/admin/questionnaire-main/add.html" />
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
                        <div class="form-group col-md-12">
                            <label class="col-md-2 required">主題</label>
                            <div class="col-md-10">
                                <@tist.text path="main.subject" attributes='required' />
                            </div>
                        </div>
                        
                        <div class="form-group col-md-6">
                            <label class="col-md-4 required">開始日期</label>
                            <div class="col-md-8">
                                <@tist.dateText path="main.startDate" attributes='required' />
                            </div>
                        </div>
                        
                        <div class="form-group col-md-6">
                            <label class="col-md-4">結束日期</label>
                            <div class="col-md-8">
                                <@tist.dateText path="main.stopDate" />
                            </div>
                        </div>
                        
                        <div class="form-group col-md-12">
                            <label class="col-md-2 required">題目</label>
                            <div class="col-md-10">
                            <#include "questionnaire-topic-input.ftl" />
                            </div>
                        </div>
                        
                        <div class="col-md-12">
                        <#if (main.id)??>
                            <button type="submit" class="btn btn-raised btn-info">
                                <@spring.message "admin.button.edit" />
                            </button>
                            <#else />
                                <button type="submit" class="btn btn-raised btn-info">
                                    <@spring.message "admin.button.add" />
                                </button>
                        </#if>
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
