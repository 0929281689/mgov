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
                <form action="<@spring.url "/admin/daycare-agency" />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/daycare-agency" actions=[  "search", "import"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group">
                                <label class="col-md-2">機構名稱</label>
                                <div class="col-md-10">
                                    <@tist.text path="queryContext.conditions[like-name]" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">機構類別</label>
                                <div class="col-md-4">
                                    <@tist.singleSelect path="queryContext.conditions[type.id]" options={"":"請選擇..."}+types />
                                </div>
                                <label class="col-md-2">機構性質</label>
                                <div class="col-md-4">
                                    <@tist.singleSelect path="queryContext.conditions[property.id]" options={"":"請選擇..."}+properties />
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
                                            機構名稱
                                            <@spring.formHiddenInput path="queryContext.sorts[name]" />
                                        </th>
                                        <th>
                                            機構類別
                                            <@spring.formHiddenInput path="queryContext.sorts[type]" />
                                        </th>
                                        <th>
                                            機構性質
                                            <@spring.formHiddenInput path="queryContext.sorts[property]" />
                                        </th>
                                        <th>
                                            聯絡電話
                                            <@spring.formHiddenInput path="queryContext.sorts[tel]" />
                                        </th>
                                        <th>
                                            聯絡人姓名
                                            <@spring.formHiddenInput path="queryContext.sorts[conName]" />
                                        </th>
                                        <th>
                                            是否已接洽
                                            <@spring.formHiddenInput path="queryContext.sorts[confirmed]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.index.function" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.type.name)!}</td>
                                        <td>${(item.property.name)!}</td>
                                        <td>${(item.tel)!}</td>
                                        <td>${(item.conName)!}</td>
                                        <td><#if (item.confirmed?? && item.confirmed)>是</#if></td>
                                        <td>
                                            <@tist.baseRowButtons updateUrl="/admin/daycare-agency/update/${item.id}" />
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
