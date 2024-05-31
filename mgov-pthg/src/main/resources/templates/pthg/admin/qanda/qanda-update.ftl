<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
        <script src="<@spring.url "/js/admin/qanda.js" />"></script>
        <script>
        $(function() {
            // ckeditor
            CKEDITOR.replace('detail');
        })
        </script>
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
                                <a href="<@spring.url "/admin/qanda/index" />" class="btn btn-sm btn-info" title="回列表">回列表</a>
                            </div>
                            <div class="panel-body">
                                <form id="form1" role="form" action="<@spring.url "/admin/qanda/update" />" method="post" class="tist-validate">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                    <input type="hidden" name="id" value="${qanda.id}" />
                                    <table class="table table-striped table-bordered table-hover">
                                        <tr>
                                            <td class="col-md-3 col-xs-3">
                                                <label class="required">標題</label>
                                            </td>
                                            <td>
                                                <@tist.text path="qanda.title" attributes='required' />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label class="required">發布期間</label>
                                            </td>
                                            <td>
                                                <@tist.dateText path="qanda.startDate" attributes='required' />
                                                <span class="pull-left">～</span>
                                                <@tist.dateText path="qanda.stopDate" attributes='' />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>內容</label>
                                            </td>
                                            <td>
                                                <textarea id="detail" name="detail" class="form-control" rows="9">${qanda.detail}</textarea>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>停用</label>
                                            </td>
                                            <td>
                                                <@tist.checkboxs path="qanda.disabled" options=disables />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>張貼者</label>
                                            </td>
                                            <td>
                                                ${qanda.createUserId}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>建立時間</label>
                                            </td>
                                            <td>
                                                ${qanda.createTime}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>修改者</label>
                                            </td>
                                            <td>
                                                ${qanda.modifyUserId}
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label>修改時間</label>
                                            </td>
                                            <td>
                                                ${qanda.modifyTime}
                                            </td>
                                        </tr>
                                    </table>
                                    <button type="submit" class="btn btn-info">修改</button>
                                </form>
                            </div>
                        </div>
                    </section>
                </div>
                <!-- /. PAGE WRAPPER  -->
    </div>
    <!-- /. WRAPPER  -->
    <#include "*/include/footer.ftl">
        <!-- /. FOOTER  -->
</body>

</html>
