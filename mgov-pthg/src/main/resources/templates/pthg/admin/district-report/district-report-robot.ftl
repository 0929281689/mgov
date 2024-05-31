<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <script>
    
    
    $(function(){
        var receiverTemplate;
        var quartzTemplate;
        var addReceiver = $(".add-receiver");
        var addQuartz = $(".add-quartz");
        var renameQuartzInputs = function(){
            addQuartz.siblings(".input-group").each(function(idx){
                $("select,input",this).each(function(){
                    var name = $(this).attr("name");
                    if(typeof name == "undefined"){
                        return;
                    }
                    var newName = name.replace(/(.+)(\[\d+\])(.+)/,"$1["+idx+"]$3");
                    $(this).attr("name",newName);
                    $(this).attr("id",newName);
                });
            });
        };
        var checkRemoveButtons = function(){
            var removeReceiver = $(".remove-receiver");
            removeReceiver.prop("disabled",removeReceiver.size() == 1);
            var removeQuartz = $(".remove-quartz");
            removeQuartz.prop("disabled",removeQuartz.size() == 1);
        };
        
        $(".remove-receiver").click(function(){
            $(this).parent().parent().remove();
            checkRemoveButtons();
        });
        $(".remove-quartz").click(function(){
            $(this).parent().parent().remove();
            renameQuartzInputs();
            checkRemoveButtons();
        });
        receiverTemplate = addReceiver.next(".input-group").clone(true);
        quartzTemplate = addQuartz.next(".input-group").clone(true);
        addReceiver.click(function(){
            $(this).parent().append(receiverTemplate.clone(true));
            checkRemoveButtons();
        });
        addQuartz.click(function(){
            $(this).parent().append(quartzTemplate.clone(true));
            renameQuartzInputs();
            checkRemoveButtons();
        });
        
        checkRemoveButtons();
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
                <#assign action="/admin/district-report/robot.html" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate">
                    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                    <@spring.formHiddenInput path="main.id" />
                    <@spring.formHiddenInput path="main.name" />
                    <ul class="nav nav-tabs">
                        <li class="active">
                            <a href="#">
                                自動化設定
                            </a>
                        </li>
                    </ul>
                    <div class="con_main col-md-12">
                        <div class="nav-content">
                            <div class="form-group col-md-12">
                                <label class="col-md-2">停用</label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.disabled" options={"true":"是"} />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">信件標題</label>
                                <div class="col-md-10">
                                    <@tist.text path="main.subject" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">信件內容</label>
                                <div class="col-md-10">
                                    <@tist.textarea path="main.note" />
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">收件電子信箱</label>
                                <div class="col-md-10">
                                <button type="button" class="btn btn-primary add-receiver">
                                新增收件電子信箱
                                </button>
                                <#list main.receivers as receiver>
                                    <div class="input-group">
                                        <input type="text" name="receivers" value="${receiver}" class="form-control" />
                                        <span class="input-group-btn">
                                            <button class="btn btn-danger remove-receiver" type="button">刪除</button>
                                        </span>
                                    </div>
                                </#list>
                                </div>
                            </div>
                            <div class="form-group col-md-12">
                                <label class="col-md-2">排程設定</label>
                                <div class="col-md-10">
                                <button type="button" class="btn btn-primary add-quartz">
                                新增排程
                                </button>
                                <#list main.quartzConfigs as quartz>
                                    <div class="input-group">
                                        <@spring.formHiddenInput path="main.quartzConfigs[${quartz_index}].id" />
                                        <span class="input-group-addon">每月</span>
                                        <@tist.singleSelect path="main.quartzConfigs[${quartz_index}].eventDay" options=eventDays />
                                        <span class="input-group-addon">日晚上10:00觸發，撈取</span>
                                        <@tist.singleSelect path="main.quartzConfigs[${quartz_index}].startMonth" options=startMonths />
                                        <span class="input-group-addon">月</span>
                                        <@tist.singleSelect path="main.quartzConfigs[${quartz_index}].startDay" options=eventDays />
                                        <span class="input-group-addon">日到觸發日的資料</span>
                                        <span class="input-group-btn">
                                            <button class="btn btn-danger remove-quartz" type="button">刪除</button>
                                        </span>
                                    </div>
                                </#list>
                                </div>
                            </div>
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
