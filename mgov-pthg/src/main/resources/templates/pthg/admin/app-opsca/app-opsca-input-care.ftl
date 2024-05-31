<#ftl output_format="HTML" />
<div class="form-group col-md-12">
    <label class="col-md-2 required">身分別</label>
    <div class="col-md-10">
        <@tist.radioButtons path="main.appIdl.id" options=appIdls attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">身份證字號</label>
    <div class="col-md-8">
        <div class="input-group">
            <@tist.text path="main.carePerson.personId" attributes='required' />
            <span class="input-group-btn">
                <button type="button" class="btn btn-raised btn-success disabled">查身分</button>
            </span>
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.carePerson.name" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">稱謂</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.carePosition.id" options={"":"請選擇..."}+positions />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">出生日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.carePerson.birthday" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">婚姻狀況</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.carePerson.marry.id" options={"":"請選擇..."}+marrys />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">教育程度</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.carePerson.eduLevel.id" options={"":"請選擇..."}+eduLevels />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">障礙類別</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.careCripType.id" options={"":"請選擇..."}+cripTypes />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">障礙等級</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.careCripLevel" options={"":"請選擇..."}+cripLevels />
    </div>
</div>
