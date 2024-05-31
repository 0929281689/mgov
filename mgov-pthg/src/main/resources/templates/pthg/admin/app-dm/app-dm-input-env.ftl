<#ftl output_format="HTML" />
<div class="form-group col-md-12">
    <label class="col-md-2 required">需求評估場所</label>
    <div class="col-md-2">
        <@tist.singleSelect path="main.asseSite.id" options={ "": "請選擇..."}+asseSites />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">溝通方式</label>
    <div class="col-md-10">
        <@tist.singleSelect path="main.commMode.id" options={ "": "請選擇..."}+commModes />
        <div class="input-group">
        <label class="input-group-addon">【口語】說明：</label>
        <@tist.singleSelect path="main.language.id" options={"":"請選擇..."}+languages/>
        <label class="input-group-addon">【其他】說明：</label>
        <@tist.text path="main.cmodeOther" />
    </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">致殘原因</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.cripReason.id" options={ "": "請選擇..."}+cripReasons />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">致殘年度</label>
    <div class="col-md-8">
        <div class="input-group">
            <@tist.text path="main.cripYear" />
            <span class="input-group-addon">年</span>
        </div>
    </div>
</div>
