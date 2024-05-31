<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
</head>

<body>
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div id="page-wrapper">
            <div id="page-inner">
                <@tist.breadCrumbs />
                <form action="<@spring.url "/admin/app-imcs" />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/app-imcs" actions=["add","search","export"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請案號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appNo]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appPerson.name]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請人證號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appPerson.personId]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請日期</label>
                                <div class="col-md-4">
                                    <@tist.dateText path="queryContext.conditions[gt-appDate]" />
                                </div>
                                <div class="col-md-4">
                                    <@tist.dateText path="queryContext.conditions[lt-appDate]" />
                                </div>
                            </div>
                        </div>
                    </div>
                    <#if (page?? && page.totalElements> 0 ) >
                        <table class="table table-striped table-bordered table-hover">
                            <tr>
                                <th>
                                    <@spring.message "app-imcs.no" />
                                    <@spring.formHiddenInput path="queryContext.sorts[no]" />
                                </th>
                                <th>
                                    <@spring.message "app-imcs.name" />
                                    <@spring.formHiddenInput path="queryContext.sorts[name]" />
                                </th>
                                <th>
                                    <@spring.message "app-imcs.type" />
                                </th>
                                <th>
                                    <@spring.message "admin.index.function" />
                                </th>
                            </tr>
                            <#list page.content as item>
                                <tr>
                                    <td>${item.no}</td>
                                    <td>${item.name}</td>
                                    <td>${item.typeDescription}</td>
                                    <td class="col-md-3">
                                        <@tist.baseRowButtons 
                                            updateUrl="/admin/app-imcs/update/${item.id}" 
                                            deleteUrl="/admin/app-imcs/delete/${item.id}" />
                                    </td>
                                </tr>
                            </#list>
                        </table>
                        <@tist.pagination page=page />
                    <#else>
                        <@tist.noResult />
                    </#if>
                </form>
            </div>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
