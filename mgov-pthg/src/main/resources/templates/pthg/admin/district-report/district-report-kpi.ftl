<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script>
    $(function(){
        var queryUrl = com.tist.BASE_URL + "/admin/district-report/kpi-weight/"
        $("select[name=year]").change(function(){
            $.getJSON(queryUrl + $(this).val(),{},function(result){
                $(":hidden[name=id]").val(result.id);
                for(var appType in result.appTypeWeights){
                    $("input[name='appTypeWeights["+appType+"]']").val(result.appTypeWeights[appType]);
                }
                for(var townId in result.simpleTownWeights){
                    $("input[name='simpleTownWeights["+townId+"]']").val(result.simpleTownWeights[townId]);
                }
            });
        });
    });
    </script>
</head>

<body class="hold-transition skin-blue sidebar-mini">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs returnLink="/admin/district-report" />
            <section class="content">
                <#assign action="/admin/district-report/update.html" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
                    <ul class="nav nav-tabs">
                        <li class="active">
                            <a href="#">
                                KPI權重設定
                            </a>
                        </li>
                    </ul>
                    <div class="con_main col-md-12">
                        <div class="nav-content">
                            <div class="form-group col-md-12">
                                <label class="col-md-2">年度</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.year" options=years />
                                </div>
                            </div>
                            <label class="col-md-12 bg-aqua">業務權重</label>
                            <#list main.appTypeWeights?keys as appType>
                                <div class="form-group col-md-6">
                                    <label class="col-md-4">${appType}</label>
                                    <div class="col-md-8">
                                        <@tist.text path="main.appTypeWeights[${appType}]" />
                                    </div>
                                </div>
                            </#list>
                            <label class="col-md-12 bg-aqua">鄉鎮權重</label>
                            <#list main.townWeights?keys as town>
                                <div class="form-group col-md-6">
                                    <label class="col-md-4">${town.name}</label>
                                    <div class="col-md-8">
                                        <@tist.text path="main.simpleTownWeights[${town.id}]" />
                                    </div>
                                </div>
                            </#list>
                        </div>
                        
                        <div class="col-md-12">
                            <button type="submit" class="btn btn-info">
                                <@spring.message "admin.button.edit" />
                            </button>
                        </div>
                    </div>
                    
                </form>
            </section>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
