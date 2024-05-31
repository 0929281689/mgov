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
            <@tist.breadCrumbs returnLink="/admin/app-dm" />
            <section class="content">
                <#if (main.id)??>
                    <#assign action="/admin/app-dm/update.html" />
                    <#else />
                    <#assign action="/admin/app-dm/add.html" />
                </#if>
                <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
                    <ul class="nav nav-tabs">
                        <li class="active"><a href="#">個人基本資料</a></li>
                        <li><a href="#">監護人（聯絡人）</a></li>
                        <li><a href="#">主要照顧者</a></li>
<!--                        
                        <li><a href="#">身心障礙現況</a></li>
                        <li><a href="#">需求評估環境</a></li>
-->
                        <li><a href="#">福利服務申請項目</a></li>
                    </ul>
                    <div class="con_main col-md-12">
                        <div class="nav-content">
                            <#include "app-dm-input-main.ftl" />
                        </div>
                        <div class="nav-content">
                            <#include "app-dm-input-guardian.ftl" />
                        </div>
                        <div class="nav-content">
                            <#include "app-dm-input-caregiver.ftl" />
                        </div>
<!--
                        <div class="nav-content">
                            <#include "app-dm-input-situation.ftl" />
                        </div>
                        <div class="nav-content">
                            <#include "app-dm-input-env.ftl" />
                        </div>
-->
                        <div class="nav-content">
                            <#include "app-dm-input-item.ftl" />
                        </div>
                        <div class="col-md-12">
                            <@tist.processButtons baseUrl="/admin/app-dm" appHelp=main />
                        </div>
                    </div>
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
