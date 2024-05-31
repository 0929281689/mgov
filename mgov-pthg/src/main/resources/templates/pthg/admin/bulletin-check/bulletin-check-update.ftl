<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl">
        <script src="<@spring.url " /js/admin/bulletin-check.js " />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl">
            <!-- /. NAV TOP  -->
            <#include "*/include/nav-side.ftl">
                <!-- /. NAV SIDE  -->
                <div class="content-wrapper">
                    <@tist.breadCrumbs />
                    <section class="content">
                        <div class="panel panel-info">
                            <div class="panel-heading">
                                <a href="<@spring.url " /admin/bulletin-check/index " />" class="btn btn-sm btn-info" title="回列表">回列表</a>
                            </div>
                            <div class="panel-body">
                                <form id="form1" role="form" action="<@spring.url " /admin/bulletin-check/update " />" method="post" class="form-horizontal">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                    <input type="hidden" name="id" value="${bulletin.id}" />
                                    <table class="table table-striped table-bordered table-hover">
                                        <tr>
                                            <td class="col-md-3 col-xs-3">
                                                <label>單位</label>
                                            </td>
                                            <td>
                                                ${bulletin.depart.name}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>標題</label>
                                            </td>
                                            <td>
                                                ${bulletin.title}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>發布期間</label>
                                            </td>
                                            <td>
                                                ${bulletin.startDate}～${bulletin.stopDate}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>內容</label>
                                            </td>
                                            <td>
                                                ${bulletin.detail}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>已上傳檔案</label</td>
                                                    <td>
                                                        <#if bulletin.attachs?has_content>
                                                            <#list bulletin.attachs as file>
                                                                <button type="button" class="btn btn-sm btn-info" onclick="showFileModal('${file.id}')">${file.name}</button>
                                                            </#list>
                                                        </#if>
                                                    </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label class="required">審核</label>
                                            </td>
                                            <td>
                                                <@tist.radioButtons path="bulletin.status" options=status />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>張貼者</label>
                                            </td>
                                            <td>
                                                ${bulletin.createUserId}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>建立時間</label>
                                            </td>
                                            <td>
                                                ${bulletin.createTime}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>修改者</label>
                                            </td>
                                            <td>
                                                ${bulletin.modifyUserId}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>修改時間</label>
                                            </td>
                                            <td>
                                                ${bulletin.modifyTime}
                                            </td>
                                        </tr>
                                    </table>
                                    <button type="submit" class="btn btn-info">修改</button>
                                </form>
                            </div>
                        </div>
                </div>
    </div>
    <!--/.ROW-->
    </div>
    </div>
    <!-- /. PAGE WRAPPER  -->
    </div>
    <!-- /. WRAPPER  -->
    <!-- MODAL -->
    <div class="modal fade-scale" id="fileModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
                    <h4 class="modal-title" id="myModalLabel">檔案內容</h4>
                </div>
                <div class="modal-body">
                    <table class="table table-striped table-bordered table-hover">
                        <tr>
                            <td class="col-md-3 col-xs-3">
                                <label>檔案名稱</label>
                            </td>
                            <td>
                                <div id="attach_name"></div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>排序</label>
                            </td>
                            <td>
                                <div id="attach_sort"></div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label>停用</label>
                            </td>
                            <td>
                                <div id="attach_disabled"></div>
                            </td>
                        </tr>
                    </table>
                </div>
                <div class="modal-footer">
                    <a id="fileDownload" href="#" class="btn btn-success" title="下載" target="_blank">下載</a>
                    <button type="button" class="btn btn-default" data-dismiss="modal">關閉</button>
                </div>
                </section>
            </div>
        </div>
        <!-- END MODAL -->
        <#include "*/include/footer.ftl">
            <!-- /. FOOTER  -->
</body>

</html>
