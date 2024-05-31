<#ftl output_format="HTML" />
<div class="form-group col-md-6">
    <label class="col-md-4">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.contCname" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">出生日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.contBirthday" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">關係</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.contRel.id" options={"":"請選擇..."}+contRels/>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">性別</label>
    <div class="col-md-8">
        <@tist.radioButtons path="main.contGender" options=genders />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">關係備註</label>
    <div class="col-md-10">
    <div class="input-group">
        <label class="input-group-addon">【親戚】稱謂：</label>
        <@tist.text path="main.contTitle" />
        <label class="input-group-addon">【其他】說明：</label>
        <@tist.text path="main.contRelOther" />
    </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話</label>
    <div class="col-md-8">
        <@tist.text path="main.contTel" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡手機</label>
    <div class="col-md-8">
        <@tist.text path="main.contMobile" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">聯絡地址</label>
    <div class="col-md-10">
        <div class="checkbox no-margin">
            <input type="checkbox" id="sameZap2" />
            <label for="sameZap2" class="checkbox-inline same-zap-text">同戶籍地址</label>
            <input type="checkbox" id="sameCon2" />
            <label for="sameCon2" class="checkbox-inline same-con-text">同居住地址</label>
        </div>
        <@tist.text path="main.contAddr" />
    </div>
</div>

