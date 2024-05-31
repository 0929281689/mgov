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
            <@tist.breadCrumbs returnLink="/admin/app-dm-notice" />
            <section class="content">
                <#assign action="/admin/app-dm-notice/update.html" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
                    <ul class="nav nav-tabs">
                        <li class="active">
                            <a href="#">
                                <@tist.currentMenuName />
                            </a>
                        </li>
                    </ul>
                    <div class="con_main col-md-12">
                        <div class="nav-content">
                            <div class="form-group col-md-6">
                                <label class="col-md-4">縣市</label>
                                <div class="col-md-8">${(main.city.name)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">鑑定次數</label>
                                <div class="col-md-8">${(main.frequency)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">身分證字號</label>
                                <div class="col-md-8">${(main.idNo)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">姓名</label>
                                <div class="col-md-8">${(main.cname)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙類別</label>
                                <div class="col-md-8">${(main.cripType.name)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">障礙等級</label>
                                <div class="col-md-8">${(main.cripLevel)!}</div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">戶籍地址</label>
                                <div class="col-md-10">${(main.zapAddr)!}</div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">通訊地址</label>
                                <div class="col-md-10">${(main.conAddr)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">電話</label>
                                <div class="col-md-8">${(main.tel)!}</div>
                            </div>
                            <div class="form-group col-md-6">
                                <label class="col-md-4">手機</label>
                                <div class="col-md-8">${(main.mobile)!}</div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2 required">承辦人員</label>
                                <div class="col-md-10">
                                    <@tist.employee 
                                        departmentPath="main.assignUser.department.id" 
                                        employeePath="main.assignUser.id"
                                        attributes="required" />
                                </div>
                            </div>
                        </div>
                        <button type="submit" class="btn btn-raised btn-info">
                            <@spring.message "admin.button.edit" />
                        </button>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
