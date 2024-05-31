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
                <form action="<@spring.url "/admin/district-report" />" method="POST">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <button type="submit" class="btn btn-success" formaction="<@spring.url "/admin/district-report/print" />">
                        列印
                    </button>
                    <a class="btn btn-warning" href="<@spring.url "/admin/district-report/kpi" />">
                        設定權重
                    </a>
                    <a class="btn btn-warning" href="<@spring.url "/admin/district-report/robot" />">
                        自動化設定
                    </a>
                    <div class="panel panel-success">
                        <div class="panel-heading">
                            <h3 class="panel-title"><@spring.message "admin.index.data-filter" /></h3>
                        </div>
                        <div class="panel-body con_main">
                            <div class="form-group">
                                <label class="col-md-2">案件類別</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="condition.appType" options={"":"請選擇..."}+appTypes />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">服務區間</label>
                                <div class="col-md-2">
                                    <@tist.dateText path="condition.appStart" />
                                </div>
                                <div class="col-md-2">
                                    <@tist.dateText path="condition.appStop" />
                                </div>
                                <label class="col-md-2">是否為原住民</label>
                                <div class="col-md-4">
                                    <@tist.checkboxs path="condition.aborigine" options={"true":"是"} />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">性別</label>
                                <div class="col-md-4">
                                    <@tist.checkboxs path="condition.genders" options=genders />
                                </div>
                                <label class="col-md-2">年齡</label>
                                <div class="col-md-4">
                                    <div class="input-group">
                                        <span class="input-group-addon">從</span>
                                        <@tist.text path="condition.startAge" />
                                        <span class="input-group-addon">歲到</span>
                                        <@tist.text path="condition.stopAge" />
                                        <span class="input-group-addon">歲</span>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
