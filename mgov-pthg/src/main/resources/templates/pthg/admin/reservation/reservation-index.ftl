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
                <form action="<@spring.url "/admin/reservation" />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/reservation" actions=[ "add", "search", "export"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group col-md-6">
                                <label class="col-md-4">預約編號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appNo]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appUserName]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">申請人證號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appUserId]" />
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
                        <div class="con_main">
                            <table class="table table-striped table-bordered table-hover">
                                <thead>
                                    <tr>
                                        <th>
                                            <@spring.message "reservation.no" />
                                            <@spring.formHiddenInput path="queryContext.sorts[no]" />
                                        </th>
                                        <th>
                                            <@spring.message "reservation.appDate" />
                                            <@spring.formHiddenInput path="queryContext.sorts[appDate]" />
                                        </th>
                                        <th>
                                            <@spring.message "reservation.appUserName" />
                                            <@spring.formHiddenInput path="queryContext.sorts[appUserName]" />
                                        </th>
                                        <th>
                                            <@spring.message "reservation.appUserId" />
                                            <@spring.formHiddenInput path="queryContext.sorts[appUserId]" />
                                        </th>
                                        <th>
                                            <@spring.message "reservation.appType.id" />
                                            <@spring.formHiddenInput path="queryContext.sorts[appType.id]" />
                                        </th>
                                        <th>
                                            <@spring.message "reservation.underTaker.id" />
                                            <@spring.formHiddenInput path="queryContext.sorts[underTaker.id]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.index.function" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${item.no}</td>
                                        <td>${item.appDate}</td>
                                        <td>${item.appUserName}</td>
                                        <td>${item.appUserId}</td>
                                        <td>${item.appType.name}</td>
                                        <td>${item.underTaker.name}</td>
                                        <td class="col-md-2">
                                            <@tist.baseRowButtons updateUrl="/admin/reservation/update/${item.id}" deleteUrl="/admin/reservation/delete/${item.id}" />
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
