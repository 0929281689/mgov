<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <#include "*/include/meta.ftl" />
    <script>
    $(function() {
    	$('[name="password"]').rules("add", {rangelength: [4, 16]});
    	$('[name="passwordConfirm"]').rules("add", {equalTo: '[name="password"]'});
    	$('[name="email"]').rules("add", {email: true});
    })
    </script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <!--float Star -->
		<div class="content-wrapper">
		<section class="content-header">
                <@tist.breadCrumbs />
                <div class="panel panel-info">
                    <div class="panel-body">
                        <form id="form1" action="<@spring.url "/admin/profile/update" />" method="post" class="tist-validate">
                            <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                            <@spring.formHiddenInput path="user.id" />
                            <@spring.formHiddenInput path="user.department.id" />
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "department.name" />
                                </label>
                                <div class="col-md-10">
                                    ${user.department.name}
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.userid" />
                                </label>
                                <div class="col-md-10">
                                    ${user.userId}
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.name" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="user.name" attributes='required'/>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.password" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.password path="user.password" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.password-confirm" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.password path="user.passwordConfirm" />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.mobile" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="user.mobile"/>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    <@spring.message "user.email" />
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="user.email"/>
                                </div>
                            </div>
                            <button type="submit" class="btn btn-raised btn-info"><@spring.message "admin.button.edit" /></button>
                        </form>
                    </div>
                </div>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
