<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div id="page-wrapper">
            <div id="page-inner">
                <div class="row">
                    <div class="col-md-12 col-sm-12 col-xs-12">
                        <@tist.breadCrumbs />
                        <div class="panel panel-info">
                            <div class="panel-heading">
                                <@tist.linkButton href="/admin/download-file/index.html" title="admin.button.return" />
                            </div>
                            <div class="panel-body">
                                <#if (downloadFile.id)??>
                                <#assign action="/admin/download-file/update.html" />
                                <#else>
                                <#assign action="/admin/download-file/add.html" />
                                </#if>
                                <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                                    <@spring.formHiddenInput path="downloadFile.id" />
                                    <table class="table table-striped table-bordered table-hover">
                                        <tr>
                                            <td class="col-md-2 col-xs-2">
                                                <label class="required"><@spring.message "download.file.title" /></label>
                                            </td>
                                            <td>
                                                <@tist.text path="downloadFile.title" attributes='required' />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="col-md-2 col-xs-2">
                                                <label class="required"><@spring.message "download.file.date-range" /></label>
                                            </td>
                                            <td>
                                                <@tist.dateText path="downloadFile.startDate" attributes="required" />
                                                <span class="pull-left">～</span>
                                                <@tist.dateText path="downloadFile.stopDate" />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="col-md-2 col-xs-2">
                                                <label><@spring.message "admin.config.disabled" /></label>
                                            </td>
                                            <td>
                                                <@tist.checkboxs path="downloadFile.disabled" options=disables />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="col-md-2 col-xs-2">
                                                <label><@spring.message "download.file.attach" /></label>
                                            </td>
                                            <td>
                                                <@tist.singleFile path="downloadFile.attach"/>
                                            </td>
                                        </tr>
                                    </table>
                                    <#if (downloadFile.id)??>
                                    <button type="submit" class="btn btn-info"><@spring.message "admin.button.edit" /></button>
                                    <#else>
                                    <button type="submit" class="btn btn-info"><@spring.message "admin.button.add" /></button>
                                    </#if>
                                    
                                </form>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <#include "*/include/footer.ftl">
</body>

</html>
