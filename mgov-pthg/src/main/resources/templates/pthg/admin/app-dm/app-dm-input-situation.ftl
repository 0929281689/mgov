<#ftl output_format="HTML" />
<div class="form-group col-md-6">
    <label class="col-md-4 required">障礙類別</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.cripType.id" options={ "": "請選擇..."}+cripTypes />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">障礙等級</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.cripLevel" options={ "": "請選擇..."}+cripLevels />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">鑑定日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.identDate" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">初次鑑定日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.initialDate" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">原鑑定醫院</label>
    <div class="col-md-10">
        <@tist.text path="main.lastHosp" />
    </div>
</div>
