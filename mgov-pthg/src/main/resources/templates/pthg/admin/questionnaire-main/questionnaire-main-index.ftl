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
            <@tist.breadCrumbs />
            <section class="content">
                <form action="<@spring.url "/admin/questionnaire-main " />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/questionnaire-main" actions=[ "add", "search"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group">
                                <label class="col-md-2">主旨</label>
                                <div class="col-md-10">
                                    <@tist.text path="queryContext.conditions[like-subject]" />
                                </div>
                            </div>
                        </div>
                    </div>
                    <#if (page?? && page.totalElements> 0 ) >
                        <div class="con_main">
                            <table class="table table-striped table-bordered table-hover">
                                <thead>
                                    <tr>
                                        <th>主題
                                            <@spring.formHiddenInput path="queryContext.sorts[name]" />
                                        </th>
                                        <th>
                                            開始日期
                                            <@spring.formHiddenInput path="queryContext.sorts[startDate]" />
                                        </th>
                                        <th>
                                            結束日期
                                            <@spring.formHiddenInput path="queryContext.sorts[stopDate]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.index.function" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.subject)!}</td>
                                        <td>${(item.startDate)!}</td>
                                        <td>${(item.stopDate)!}</td>
                                        <td class="col-md-3">
                                            <@tist.baseRowButtons updateUrl="/admin/questionnaire-main/update/${item.id}" deleteUrl="/admin/questionnaire-main/delete/${item.id}" />
                                        </td>
                                    </tr>
                                </#list>
                            </table>
                            <@tist.pagination page=page />
                        </div>
                        <#else>
                            <@tist.noResult />
                    </#if>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
