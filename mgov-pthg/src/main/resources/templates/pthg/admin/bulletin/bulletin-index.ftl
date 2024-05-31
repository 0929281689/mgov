<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/bulletin.js " />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs />
            <section class="content">
                <form action="<@spring.url "/admin/bulletin " />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/bulletin" actions=[ "add", "search", "export"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.name" />
                                </label>
                                <div class="col-md-4">
                                    <@tist.text path="queryContext.conditions[like-depart.name]" />
                                </div>
                                <label class="col-md-2">
                                    <@spring.message "admin.form.title" />
                                </label>
                                <div class="col-md-4">
                                    <@tist.text path="queryContext.conditions[like-title]" />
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
                                            <@spring.message "department.name" />
                                            <@spring.formHiddenInput path="queryContext.sorts[depart]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.form.title" />
                                            <@spring.formHiddenInput path="queryContext.sorts[title]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.form.date-range" />
                                            <@spring.formHiddenInput path="queryContext.sorts[startDate]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.index.function" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${item.depart.name}</td>
                                        <td>${item.title}</td>
                                        <td>${item.startDate}~${item.stopDate}</td>
                                        <td class="col-md-3">
                                            <@tist.baseRowButtons updateUrl="/admin/bulletin/update/${item.id}" deleteUrl="/admin/bulletin/delete/${item.id}" />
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
