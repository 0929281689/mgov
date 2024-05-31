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
                <form action="<@spring.url "/admin/app-dm " />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/app-dm" actions=[ "add", "search", "export"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請案號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appNo]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appPerson.name]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請人證號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appPerson.personId]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請日期</label>
                                <div class="col-md-4">
                                    <@tist.dateText path="queryContext.conditions[after-appDate]" />
                                </div>
                                <div class="col-md-4">
                                    <@tist.dateText path="queryContext.conditions[before-appDate]" />
                                </div>
                            </div>
                        </div>
                    </div>
                    <#if (page?? && page.totalElements> 0 ) >
                        <div class="con_main table-responsive">
                            <table class="table table-striped table-bordered table-hover">
                                <thead>
                                    <tr>
                                        <th>
                                            申請案號
                                            <@spring.formHiddenInput path="queryContext.sorts[appNo]" />
                                        </th>
                                        <th>
                                            申請人姓名
                                            <@spring.formHiddenInput path="queryContext.sorts[appPerson.name]" />
                                        </th>
                                        <th>
                                            申請人證號
                                            <@spring.formHiddenInput path="queryContext.sorts[appPerson.personId]" />
                                        </th>
                                        <th>
                                            申請日期
                                            <@spring.formHiddenInput path="queryContext.sorts[appDate]" />
                                        </th>
                                        <th>
                                            審核／案件狀態
                                            <@spring.formHiddenInput path="queryContext.sorts[status]" />
                                        </th>
                                        
                                        <th>
                                            <@spring.message "admin.index.function" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${item.appNo}</td>
                                        <td>${item.appPerson.name}</td>
                                        <td>${item.appPerson.personId}</td>
                                        <td>${item.appDate}</td>
                                        <td>${item.status}</td>
                                        <td>
                                        <#if permitHelper.isGrantedModifyPermissionFor(item)>
                                            <@tist.baseRowButtons 
                                                updateUrl="/admin/app-dm/update/${item.id}" 
                                                deleteUrl="/admin/app-dm/delete/${item.id}" />
                                        </#if>
                                        </td>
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
