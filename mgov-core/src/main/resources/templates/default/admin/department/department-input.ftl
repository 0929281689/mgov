<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/department.js" />"></script>
    <script>
    parentIds = ["${parentIds?default([""])?join("\",\"")}"];
    </script>
</head>

<body>
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div id="page-wrapper">
            <div id="page-inner">
                <@tist.breadCrumbs />
                <div class="panel panel-default">
                    <div class="panel-heading">
                        <@tist.linkButton href="/admin/department/index.html" title="admin.button.return" />
                    </div>
                    <div class="panel-body">
                        <#if (department.id)??>
                            <#assign action="/admin/department/update.html" />
                        <#else>
                            <#assign action="/admin/department/add.html" />
                        </#if>
                        <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                            <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                            <@spring.formHiddenInput path="department.id" />
                            <@spring.formHiddenInput path="department.parent.id" />
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.parent" />
                                </label>
                                <div id="parentContainer" class="col-md-10">
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    <@spring.message "department.no" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="department.no" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    <@spring.message "department.name" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="department.name" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    <@spring.message "department.type" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="department.types" options=types attributes="required" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.address" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.address cityPath="department.city.id" townPath="department.town.id" villagePath="department.village.id" addressPath="department.address" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.cloud.open" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="department.open" options=cloudOpens />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.disable" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="department.disabled" options=disables />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.image-button" />
                                </label>
                            </div>
                            <div class="col-md-10">
                                <@tist.singleFile path="department.photo" />
                            </div>
                            <#if (department.id)??>
                                <button type="submit" class="btn btn-raised btn-info">
                                    <@spring.message "admin.button.edit" />
                                </button>
                            <#else>
                                <button type="submit" class="btn btn-raised btn-info">
                                    <@spring.message "admin.button.add" />
                                </button>
                            </#if>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
