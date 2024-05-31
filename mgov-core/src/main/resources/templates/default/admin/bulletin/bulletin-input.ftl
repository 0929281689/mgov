<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    <link href="<@spring.url "/css/admin/typeahead.css" />" rel="stylesheet" />
    <script src="<@spring.url "/js/libs/typeahead/0.11.1/typeahead.bundle.min.js" />"></script>
    <script src="<@spring.url "/js/admin/bulletin.js" />"></script>
    <script>
    $(function() {
        // typeahead
        var departs = new Bloodhound({
            datumTokenizer: function (d) {
                return Bloodhound.tokenizers.whitespace(d.value)
            },
            queryTokenizer: Bloodhound.tokenizers.whitespace,
            remote: {
                url: com.tist.BASE_URL + "/admin/department/query-like#%QUERY",
                wildcard: '%QUERY',
                transport: function (opts, onSuccess, onError) {
                    var url = opts.url.split("#")[0];
                    var query = opts.url.split("#")[1];
                    $.ajax({
                        url: url,
                        data: "name=" + query,
                        type: "POST",
                        success: onSuccess,
                        error: onError,
                    })
                }
            }
        });
        $("#depart\\.name").typeahead(null, {
            name: "bulletin-depart",
            display: "name",
            source: departs
        });
        
        $("#depart\\.name").bind("typeahead:select", function(ev, suggestion) {
        	$("#depart\\.id").val(suggestion.id);
		});

        // ckeditor
        CKEDITOR.replace("detail");
    })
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
                        <@tist.linkButton href="/admin/bulletin/index.html" title="admin.button.return" />
                    </div>
                    <div class="panel-body">
                        <#if (bulletin.id)??>
                            <#assign action="/admin/bulletin/update.html" />
                        <#else>
                            <#assign action="/admin/bulletin/add.html" />
                        </#if>
                        <form id="form1" role="form" action="<@spring.url action />" method="post" enctype="multipart/form-data" class="tist-validate">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                            <@spring.formHiddenInput path="bulletin.id" />
                            <@spring.formHiddenInput path="bulletin.depart.id" />
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    單位
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="bulletin.depart.name" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    標題
                                </label>
                                <div class="col-md-10">
                                    <@tist.text path="bulletin.title" attributes='required' />
                                </div>
                            </div>
                            
                            
                            <div class="form-group">
                                <label class="col-md-2 required">
                                    發布期間
                                </label>
                                <div class="col-md-10">
                                    <@tist.dateText path="bulletin.startDate" attributes='required' />
                                    <span class="pull-left">～</span>
                                    <@tist.dateText path="bulletin.stopDate" attributes='required' />
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    內容
                                </label>
                                <div class="col-md-10">
                                	<@tist.textarea path="bulletin.detail" attributes="rows='9'"/>
                                </div>
                            </div>
                            <div class="form-group">
                                <label class="col-md-2">
                                    檔案上傳
                                </label>
                            </div>
                            <div class="col-md-10">
                                <@tist.multiFile path="bulletin.attachs" />
                            </div>
                            
                            <#if (bulletin.id)??>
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
