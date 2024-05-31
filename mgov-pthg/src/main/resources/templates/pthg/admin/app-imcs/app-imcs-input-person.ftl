<#ftl output_format="HTML" />
<div class="form-group col-md-6">
    <label class="col-md-4 required">身份證字號</label>
    <div class="col-md-8">
        <div class="input-group">
            <@tist.text path="main.appPerson.personId" attributes='required' />
            <span class="input-group-btn">
                <button type="button" class="btn btn-raised btn-success disabled">查戶籍</button>
            </span>
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.name" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">稱謂</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.position" options={"":"請選擇..."}+positions />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">出生日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.appPerson.birthday" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">婚姻狀況</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.appPerson.marry.id" options={"":"請選擇..."}+marrys />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">教育程度</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.appPerson.eduLevel.id" options={"":"請選擇..."}+eduLevels />
    </div>
</div>
