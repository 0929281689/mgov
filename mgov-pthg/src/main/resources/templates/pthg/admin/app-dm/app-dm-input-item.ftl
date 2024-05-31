<#ftl output_format="HTML" />
<div class="form-group col-md-12">
    <div class="radioBtn no-margin">
        <input type="radio" name="requireWelfareSerivce" id="requireWelfareSerivce1" <#if (main.requireWelfareSerivce)?? && !(main.requireWelfareSerivce)>checked</#if>/>
        <label for="requireWelfareSerivce1" class="radio-inline">無申請需求
            <@spring.formSingleSelect path="main.noNeed.id" options={"":""}+noNeeds />
        </label>
        <input type="radio" name="requireWelfareSerivce" value="true" id="requireWelfareSerivce2" <#if (main.requireWelfareSerivce)?? && main.requireWelfareSerivce>checked</#if>/>
        <label for="requireWelfareSerivce2" class="radio-inline">有申請需求</label>
    </div>
</div>
<table class="table table-striped table-bordered table-hover">
    <thead>
        <tr>
            <th>項次</th>
            <th>法定福利服務項目</th>
        </tr>
    </thead>
    <#list mainWelfareServices?keys as mainKey>
    <tr>
        <td>(${mainKey_index+1})</td>
        <td>
            <#assign mainValue=mainWelfareServices[mainKey] />
            <@tist.checkboxs path="main.mainWelfareServiceIds" options={mainKey:mainValue}/>
            <#if (subWelfareServices[mainKey]?size gt 0) >
                <p class="text-primary">服務細項：</p>
                <@tist.checkboxs path="main.subWelfareServiceIds" options=subWelfareServices[mainKey]/>
            </#if>
        </td>
    </tr>
    </#list>
</table>
