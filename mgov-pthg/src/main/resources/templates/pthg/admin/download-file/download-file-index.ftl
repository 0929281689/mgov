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
                <div class="col-md-12">
                    <@tist.breadCrumbs />
                    <form action="<@spring.url "/admin/download-file" />" method="POST">
                        <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                        <div class="panel panel-default">
                            <div class="panel-heading">
                                <a href="<@spring.url "/admin/download-file/add" />" class="btn btn-primary" title="<@spring.message "admin.button.add" />">
                                    <@spring.message "admin.button.add" />
                                </a>
                                <button type="submit" class="btn btn-success" formaction="<@spring.url "/admin/download-file" />">
                                    <@spring.message "admin.button.search" />
                                </button>
                            </div>
                            <div class="panel-body">
                                <div class="table-responsive">
                                    <table class="table table-striped table-bordered table-hover">
                                        <tr>
                                            <th colspan="2">
                                                <@spring.message "admin.index.data-filter" />
                                            </th>
                                        </tr>
                                        <tr>
                                            <td>
                                                <@spring.message "download.file.title" />
                                            </td>
                                            <td>
                                                <@tist.text path="queryContext.conditions[like-title]" />
                                            </td>
                                        </tr>
                                    </table>
                                </div>
                                <#if (page?? && page.totalElements > 0 ) >
                                    <div class="table-responsive">
                                        <table class="table table-striped table-bordered table-hover">
                                            <tr>
                                                <th colspan="4">
                                                    <@spring.message "admin.index.search-result" />
                                                </th>
                                            </tr>
                                            <tr>
                                                <th>
                                                    <@spring.message "download.file.title" />
                                                    <@spring.formHiddenInput path="queryContext.sorts[title]" />
                                                </th>
                                                <th>
                                                    <@spring.message "download.file.start-date" />
                                                    <@spring.formHiddenInput path="queryContext.sorts[startDate]" />
                                                </th>
                                                <th>
                                                    <@spring.message "admin.index.function" />
                                                </th>
                                            </tr>
                                            <#list page.content as item>
                                                <tr>
                                                    <td>${item.title}</td>
                                                    <td>${item.startDate}~${(item.stopDate)!}</td>
                                                    <td class="col-md-2">
                                                        <button type="button" class="btn btn-sm btn-primary" onclick="location.href='<@spring.url "/admin/download-file/update/${item.id}" />'"><i class="glyphicon glyphicon-edit"></i>
                                                            <@spring.message "admin.button.edit" />
                                                        </button>
                                                        <button type="button" class="btn btn-sm btn-danger delete-item" formaction="<@spring.url "/admin/download-file/delete/${item.id}" />"><i class="glyphicon glyphicon-remove"></i>
                                                            <@spring.message "admin.button.delete" />
                                                        </button>
                                                    </td>
                                                </tr>
                                            </#list>
                                        </table>
                                    </div>
                                    <@tist.pagination page=page />
                                <#else>
                                    <div class="alert alert-info alert-dismissable">
                                    <@spring.message "admin.index.no-result" />
                                    </div>
                                </#if>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
