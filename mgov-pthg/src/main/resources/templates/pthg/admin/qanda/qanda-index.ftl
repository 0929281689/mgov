<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/qanda.js" />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <!-- /. NAV TOP  -->
        <#include "*/include/nav-side.ftl" />
        <!-- /. NAV SIDE  -->
        <div class="content-wrapper">
            <@tist.breadCrumbs />
            <section class="content">
                <form action="<@spring.url "/admin/qanda"/>" method="post">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                    <div class="panel panel-default">
                        <div class="panel-heading">
                            <a href="<@spring.url "/admin/qanda/add" />" class="btn btn-primary" title="新增">新增</a>
                            <button type="submit" class="btn btn-success">查詢</button>
                            <a href="<@spring.url "/admin/qanda/export" />" class="btn btn-info" title="匯出" target="_blank">匯出</a>
                        </div>
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table class="table table-striped table-bordered table-hover">
                                    <tr>
                                        <th colspan="2">資料篩選</th>
                                    </tr>
                                    <tr>
                                        <td>標題</td>
                                        <td>
                                            <@tist.text path="queryContext.conditions[like-title]" />
                                        </td>
                                    </tr>
                                </table>
                            </div>
                            <div class="table-responsive">
                                <table class="table table-striped table-bordered table-hover">
                                    <tr>
                                        <th colspan="5">查詢結果</th>
                                    </tr>
                                    <tr>
                                        <td>
                                            <label>標題</label>
                                            <@spring.formHiddenInput path="queryContext.sorts[title]" />
                                        </td>
                                        <td>
                                            <label>發布日期</label>
                                            <@spring.formHiddenInput path="queryContext.sorts[startDate]" />
                                        </td>
                                        <td>
                                            <label>停用</label>
                                            <@spring.formHiddenInput path="queryContext.sorts[disabled]" />
                                        </td>
                                        <td>
                                            <label>功能</label>
                                        </td>
                                    </tr>
                                    <#if (page?? && page.totalElements> 0 ) >
                                        <#list page.content as item>
                                            <tr>
                                                <td>${item.title}</td>
                                                <td>
                                                    ${item.startDate!} ~
                                                    <br/>${item.stopDate!}
                                                </td>
                                                <td>${item.disabledDescription}</td>
                                                <td>
                                                    <button type="button" class="btn btn-sm btn-primary" onclick="location.href='<@spring.url "/admin/qanda/update/${item.id}" />'"><i class="glyphicon glyphicon-edit"></i>
                                                        <@spring.message "admin.button.edit" />
                                                    </button>
                                                    <button type="button" class="btn btn-sm btn-danger delete-item" formaction="<@spring.url "/admin/qanda/delete/${item.id}" />"><i class="glyphicon glyphicon-remove"></i>
                                                        <@spring.message "admin.button.delete" />
                                                    </button>
                                                </td>
                                            </tr>
                                        </#list>
                                        <#else>
                                            <tr>
                                                <td colspan="4">查無資料</td>
                                            </tr>
                                    </#if>
                                </table>
                            </div>
                            <#if (page?? && page.totalElements> 0 ) >
                                <@tist.pagination page=page />
                            </#if>
                        </div>
                    </div>
                </form>
            </section>
            <!-- /. PAGE INNER  -->
        </div>
        <!-- /. PAGE WRAPPER  -->
    </div>
    <!-- /. WRAPPER  -->
    <#include "*/include/footer.ftl" />
    <!-- /. FOOTER  -->
</body>

</html>
