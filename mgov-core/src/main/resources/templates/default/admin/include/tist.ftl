<#ftl output_format="HTML">
<#--
 * breadCrumbs
 * 
 * 後台麵包屑
 * 
 * @param title 標題
 *
-->
<#macro breadCrumbs title="">
    <ol class="breadcrumb">
        <li><a href="<@spring.url "/admin/index" />">Home</a></li>
        <#if (navMenus)??>
            <@renderbreadCrumb items=navMenus />
        </#if>
    </ol>
</#macro>
<#macro renderbreadCrumb items>
    <#list items as item>
        <#if item.selected>
            <#if (item.children)?? && item.children?has_content>
                <#if (item.url)??>
                    <li><a href="<@spring.url item.url />">${(item.label)!}</a></li>
                <#else>
                    <li>${(item.label)!}</li>
                </#if>
                <@renderbreadCrumb items=item.children />
            <#else>
                <li class="active">${(item.label)!}</li>        
            </#if>
        </#if>
    </#list>
</#macro>

<#--
 * linkButton
 * 
 * 按鈕樣式的連結
 *
 * @param href 連結
 * @param title i18n標題的key
-->
<#macro linkButton href="" title="">
    <a href="<@spring.url href />" class="btn btn-raised btn-info no-margin" title="<@spring.message title />"><@spring.message title /></a>
</#macro>

<#--
 * text
 *
 * 後台 form text input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro text path attributes="">
    <@spring.formInput path=path attributes=attributes+' class="form-control"' />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * textarea
 *
 * 後台 form textarea，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro textarea path attributes="">
    <@spring.formTextarea path=path attributes=attributes+' class="form-control"' />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * password
 *
 * 後台 form password input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro password path attributes="">
    <@spring.formPasswordInput path=path attributes=attributes+' class="form-control"' />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * singleSelect
 * 
 * 單選下拉選單
-->
<#macro singleSelect path options attributes="" class="">
    <@spring.bind path=path />
    <#if options?size == 0 && spring.status.value?? >
        <#local options={spring.status.value:""} />
    </#if>
    <@spring.formSingleSelect path=path options=options attributes=attributes+' class="form-control ${class}" style="width:auto"'/>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * checkboxs
 *
 * 後台 form checkboxs input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro checkboxs path options separator="" attributes="">
    <@spring.bind path/>
    <div class="checkbox">
        <#list options?keys as value>
            <label>
            <#if (spring.status.actualValue)?? && spring.status.actualValue?is_sequence>
            <#assign isSelected = spring.contains(spring.status.actualValue?default([""]), value)>
            <#else>
            <#assign isSelected = (spring.status.value?default("") == value)>
            </#if>
            <input type="checkbox" name="${spring.status.expression}" value="${value}"
            <#if isSelected>checked="checked"</#if> ${attributes} /> 
            ${options[value]}
            </label>
            ${separator}
        </#list>
    </div>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * radioButtons
 *
 * 後台 form radio input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro radioButtons path options separator="" attributes="">
    <@spring.bind path/>
    <div class="radio">
    <#list options?keys as value>
    <label>
    <input type="radio" name="${spring.status.expression}" value="${value}"
        <#if spring.status.value == value>checked="checked"</#if> ${attributes} />
        ${options[value]}
    </label>
    ${separator}
    </#list>
    </div>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * singleFile
 *
 * 後台 單檔上傳
-->
<#macro singleFile path attributes="">
<div class="fileupload fileupload-new" data-provides="fileupload">
    <@spring.bind path/>
    <#if (spring.status.value)??>
        <#assign attachId=spring.status.value />
        <@spring.bind path+".name"/>
        <#assign attachName=spring.status.value />
        <a href="<@spring.url "/admin/attach/${attachId}" />" class="btn btn-raised btn-success">
            <#if attributes?contains("image/") >
            <img class="img-responsive" width="150" src="<@spring.url "/admin/attach/${attachId}" />" />
            <#else>
            ${attachName}
            </#if>
            <button type="button" class="close delete-file" style="float: none;">×</button>
        </a>
        <@spring.formHiddenInput path=path+".id" />
        <@spring.formHiddenInput path=path+".deleted" />
    </#if>
    <span class="btn btn-raised btn-file btn-default">
    <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
    <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
    <@spring.formInput path=path+".file" fieldType="file" attributes=attributes/>
    </span>
    <span class="fileupload-preview"></span>
    <a href="#" class="close fileupload-exists" data-dismiss="fileupload" style="float: none">×</a>
</div>
</#macro>

<#--
 * multiFile
 *
 * 後台 多檔上傳
-->
<#macro multiFile path attributes="">
    <@spring.bind path/>
    <#if (spring.status.actualValue)?? && spring.status.actualValue?is_sequence && spring.status.actualValue?has_content>
        <#local files=spring.status.actualValue />
    <#else>
        <#local files=[{}]/>
    </#if>
    <#list files as file>
        <@singleFile path=path+"["+file_index+"]" attributes=attributes />
    </#list>
    <button type="button" class="btn btn-raised btn-sm btn-info tist-more-file"><@spring.message "admin.button.more-file" /></button>
</#macro>

<#--
 * path
 * attributes
 * 
 * 日期輸入框
-->
<#macro dateText path attributes="">
<div class="input-group date date-picker pull-left">
    <@spring.bind path/>
    <#local flashDate=(spring.status.actualValue)! />
    <input type="text" name="${spring.status.expression}" value="${flashDate}" ${attributes} class="form-control" />
    <label for="${spring.status.expression}" class="input-group-addon">
        <span class="glyphicon glyphicon-calendar"></span>
    </label>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</div>
</#macro>

<#--
 * pagination
 *
 * 跳頁
-->
<#macro pagination page>
<#if (page.totalElements > 0) >
<ul class="pagination">
    <li <#if page.first>class="disabled"</#if>><a href="#">&laquo;</a></li>
    <#if (page.number > 4)>
    <li><a href="#">1</a></li>
    </#if>
    <#list page.number-4 .. page.number +4 as pageNumber>
        <#if (pageNumber >= 0 && pageNumber < page.totalPages)>
        <li<#if page.number == pageNumber> class="active"</#if>><a href="#">${pageNumber+1}</a></li>
        </#if>
    </#list>
    <#if (page.number < page.totalPages -5)>
    <li><a href="#">${page.totalPages}</a></li>
    </#if>
    <li <#if page.last>class="disabled"</#if>><a href="#">&raquo;</a></li>
    <li>
        <span>
        &nbsp;<@spring.message "admin.page.total" /><span class="badge">${page.totalElements}</span>
        </span>
        
    </li>
</ul>
<input type="hidden" name="page" value="${page.number}" />
<input type="hidden" name="size" value="${page.size}" />
</#if>
</#macro>

<#--
 * address
 *
 * 地址欄位
-->
<#macro address cityPath townPath="" villagePath="" addressPath="">
<div class="row">
    <div class="col-md-2">
    <@singleSelect path=cityPath options=[] class="tist-city-combo"/>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
    </div>
    <#if townPath != "">
        <div class="col-md-2">
        <@singleSelect path=townPath options=[] class="tist-town-combo"/>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        </div>
    </#if>
    <#if villagePath != "">
        <div class="col-md-2">
        <@singleSelect path=villagePath options=[] class="tist-village-combo"/>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        </div>
    </#if>
    <#if addressPath!= "">
        <div class="col-md-6">
        <@spring.formInput path=addressPath attributes='class="form-control"' />
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        </div>
    </#if>
</div>
</#macro>

<#--
 * crudButtons
 *
 * 建置作業主頁按鈕
-->
<#macro crudButtons prefix actions=[]>
    <#if actions?seq_contains("add")>
        <a href="<@spring.url "${prefix}/add.html" />" class="btn btn-raised btn-primary" title="<@spring.message "admin.button.add" />">
            <@spring.message "admin.button.add" />
        </a>
    </#if>
    <#if actions?seq_contains("search")>
        <button type="submit" class="btn btn-raised btn-success" formaction="<@spring.url prefix />">
            <@spring.message "admin.button.search" />
        </button>
    </#if>
    <#if actions?seq_contains("export")>
        <button type="submit" class="btn btn-raised btn-info" formaction="<@spring.url "${prefix}/export" />">
            <@spring.message "admin.button.export" />
        </button>
    </#if>
    <#if actions?seq_contains("import")>
        <a href="<@spring.url "${prefix}/import" />" class="btn btn-raised btn-warning">
            <@spring.message "admin.button.import" />
        </a>
    </#if>
</#macro>

<#--
 * baseRowButtons
 *
 * 查詢列表操作功能鈕
-->
<#macro baseRowButtons updateUrl deleteUrl>
    <button type="button" class="btn btn-sm btn-raised btn-primary no-margin" onclick="location.href='<@spring.url updateUrl />'">
        <i class="glyphicon glyphicon-edit"></i>
        <@spring.message "admin.button.edit" />
    </button>
    <button type="button" class="btn btn-sm btn-raised btn-danger delete-item no-margin" formaction="<@spring.url deleteUrl />">
        <i class="glyphicon glyphicon-remove"></i>
        <@spring.message "admin.button.delete" />
    </button>
</#macro>

<#macro noResult>
<div class="alert alert-dismissible alert-warning ">
  <button type="button" class="close" data-dismiss="alert">×</button>
  <h4><@spring.message "admin.index.no-result" /></h4>
</div>
</#macro>

