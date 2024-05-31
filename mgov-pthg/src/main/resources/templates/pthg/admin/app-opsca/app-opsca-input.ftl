<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/app-help.js" />"></script>
</head>

<body class="hold-transition skin-blue sidebar-mini sidebar-collapse">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs returnLink="/admin/app-opsca" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-opsca/update.html" />
                    <#else />
                    <#assign action="/admin/app-opsca/add.html" />
                </#if>
                <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
                    <ul class="nav nav-tabs">
                        <li class="active"><a href="#">申請人資料（照顧者）</a></li>
                        <li>
                            <a href="#">
                                <@tist.currentMenuName />
                            </a>
                        </li>
                        <li><a href="#">受照顧者資料</a></li>
                        <li><a href="#">受款人資料</a></li>
                    </ul>
                    <div class="con_main col-md-12">
                        
                        <div class="nav-content">
                            <#include "app-opsca-input-person.ftl" />
                        </div>
                        <div class="nav-content">
                            <#include "app-opsca-input-main.ftl" />
                        </div>
                        <div class="nav-content">
                            <#include "app-opsca-input-care.ftl" />
                        </div>
                        <div class="nav-content">
                            <#include "app-opsca-input-pay.ftl" />
                        </div>
                        
                        <div class="col-md-12">
                            <@tist.processButtons baseUrl="/admin/app-opsca" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
