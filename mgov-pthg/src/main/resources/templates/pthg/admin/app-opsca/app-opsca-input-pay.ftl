<#ftl output_format="HTML" />
<div class="form-group col-md-12">
    <label class="col-md-2">金融機構</label>
    <div class="col-md-10">
        <@tist.singleSelect path="main.payType.id" options={"":"請選擇..."}+payTypes />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">身分證字號</label>
    <div class="col-md-8">
        <@tist.text path="main.drawId" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.drawName" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">局號</label>
    <div class="col-md-8">
        <@tist.text path="main.drawBankno" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">帳號</label>
    <div class="col-md-8">
        <@tist.text path="main.drawAcctno" />
    </div>
</div>
