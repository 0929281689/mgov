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
                <form action="<@spring.url "/admin/app-dm-notice" />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@tist.crudButtons prefix="/admin/app-dm-notice" actions=["search"] />
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body">
                            <div class="form-group col-md-6">
                                <label class="col-md-4">身分證字號</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[idNo]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="queryContext.conditions[like-appPerson.name]" />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙類別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="queryContext.conditions[cripType.id]" options={"":"請選擇..."}+cripTypes />
                                </div>
                            </div>
                            <div class="form-group col-md-6">   
                                <label class="col-md-4">障礙等級</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="queryContext.conditions[cripLevel]" options={"":"請選擇..."}+cripLevels />
                                </div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">鄉鎮市</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="queryContext.conditions[paperTown]" options={"":"請選擇..."}+towns />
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
                                            身分證字號
                                            <@spring.formHiddenInput path="queryContext.sorts[idNo]" />
                                        </th>
                                        <th>
                                            姓名
                                            <@spring.formHiddenInput path="queryContext.sorts[cname]" />
                                        </th>
                                        <th>
                                            障礙類別
                                            <@spring.formHiddenInput path="queryContext.sorts[cripType]" />
                                        </th>
                                        <th>
                                            障礙等級
                                            <@spring.formHiddenInput path="queryContext.sorts[cripLevel]" />
                                        </th>
                                        <th>
                                            通訊地址
                                        </th>
                                        <th>
                                            承辦人員
                                            <@spring.formHiddenInput path="queryContext.sorts[assignUser]" />
                                        </th>
                                        <th>
                                            是否已完成
                                            <@spring.formHiddenInput path="queryContext.sorts[completed]" />
                                        </th>
                                        <th>
                                            <@spring.message "admin.index.function" />
                                        </th>
                                    </tr>
                                </thead>
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.idNo)!}</td>
                                        <td>${(item.cname)!}</td>
                                        <td>${(item.cripType.name)!}</td>
                                        <td>${(item.cripLevel)!}</td>
                                        <td>${(item.conAddr)!}</td>
                                        <td>${(item.assignUser.name)!}</td>
                                        <td><#if (item.completed?? && item.completed)>是</#if></td>
                                        <td>
                                            <#if !(item.completed?? && item.completed)>
                                            <button type="button" class="btn btn-sm btn-primary no-margin" onclick="location.href='<@spring.url "/admin/app-dm-notice/update/${item.id}" />'">
                                                <i class="glyphicon glyphicon-edit"></i>
                                                分派
                                            </button>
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
