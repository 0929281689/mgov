<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/user.js" />"></script>
    <script>
    departIds = ["${departIds?default([""])?join("\",\"")?no_esc}"];
    rolesJson = ${rolesJson?no_esc};
    $(function() {
        $("#userId").rules("add", {
            required: true,
            alphanumeric: true,
            rangelength: [4, 16]
        });
        $("#passwordConfirm").rules("add", {
            equalTo: "#password"
        });
        
        var renderVillageCheckboxs = function(){
            $(".admin-town :checkbox").each(function(){
                var villageContainerId = "town_" + $(this).val();
                var villageContainerVisible = $(this).prop("checked");
                if(villageContainerVisible){
                    $("#"+villageContainerId).removeClass("hide").show().find(":checkbox").prop("disabled",false);
                }else{
                    $("#"+villageContainerId).hide().find(":checkbox").prop("disabled",true);
                }
            });
        };
        $(".admin-town :checkbox").change(renderVillageCheckboxs);
        renderVillageCheckboxs();
    });
    </script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs returnLink="/admin/public-servant" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/public-servant/update.html" />
                    <#else />
                    <#assign action="/admin/public-servant/add.html" />
                </#if>
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
                    <@spring.formHiddenInput path="main.department.id" />
                    <ul class="nav nav-tabs">
                        <li class="active">
                            <a href="#">
                                <@tist.currentMenuName />
                            </a>
                        </li>
                    </ul>
                    <div class="con_main col-md-12">
                        <div class="nav-content">
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    <@spring.message "department.name" />
                                </label>
                                <div id="departContainer" class="col-md-10">
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    <@spring.message "user.userid" />
                                </label>
                                <div class="col-md-4">
                                    <@tist.text path="main.userId" attributes='required' />
                                </div>
                                <label class="col-md-2 required">
                                    <@spring.message "user.name" />
                                </label>
                                <div class="col-md-4">
                                    <@tist.text path="main.name" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.password" />
                                </label>
                                <div class="col-md-4">
                                    <@tist.password path="main.password" />
                                </div>
                                <label class="col-md-2">
                                    <@spring.message "user.password-confirm" />
                                </label>
                                <div class="col-md-4">
                                    <@tist.password path="main.passwordConfirm" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.email" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="main.email" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "role.name" />
                                </label>
                                <div id="roleTree" class="col-md-10">
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">負責行政區</label>
                                <div class="col-md-10">
                                    <div class="admin-town">
                                    <@tist.checkboxs path="main.adminAreaIds" options=towns />
                                    </div>
                                    <#list villages?keys as townId>
                                    <div id="town_${townId}" class="box box-info hide">
                                    <@tist.checkboxs path="main.adminAreaIds" options=villages[townId] />
                                    </div>
                                    </#list>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "admin.config.disabled" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.disabled" options=disables />
                                </div>
                            </div>
                            
                            <#if (main.id)??>
                                <button type="submit" class="btn btn-raised btn-info">
                                    <@spring.message "admin.button.edit" />
                                </button>
                                <#else />
                                <button type="submit" class="btn btn-raised btn-info">
                                    <@spring.message "admin.button.add" />
                                </button>
                            </#if>
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
