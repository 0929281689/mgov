<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
</head>

<body class="hold-transition skin-blue sidebar-mini sidebar-collapse">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs />
            <section class="content">
                <form action="<@spring.url "/admin/app-help" />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/app-help" actions=["search"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請人證號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appPerson.personId]" />
                                </div>
                            </div>
                        </div>
                    </div>
                    <#if (page?? && page.totalElements> 0 ) >
                        <div class="con_main">
                            <table class="table table-striped table-bordered table-hover">
                                <thead>
                                    <tr>
                                        <th>
                                            姓名
                                            <@spring.formHiddenInput path="queryContext.sorts[appPerson.name]" />
                                        </th>
                                        <th>
                                            身分證號
                                            <@spring.formHiddenInput path="queryContext.sorts[appPerson.personId]" />
                                        </th>
                                        <th>
                                            電話
                                            <@spring.formHiddenInput path="queryContext.sorts[appPerson.tel1]" />
                                        </th>
                                        <th>
                                            業務類別
                                            <@spring.formHiddenInput path="queryContext.sorts[appType]" />
                                        </th>
                                        <th>
                                            案件狀態
                                            <@spring.formHiddenInput path="queryContext.sorts[status]" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${item.appPerson.name}</td>
                                        <td>${item.appPerson.personId}</td>
                                        <td>${item.appPerson.tel1}</td>
                                        <td>${item.appType}</td>
                                        <td>${item.status}</td>
                                    </tr>
                                </#list>
                            </table>
                            <@tist.pagination page=page />
                        </div>
                        <#else />
                        <@tist.noResult />
                    </#if>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
