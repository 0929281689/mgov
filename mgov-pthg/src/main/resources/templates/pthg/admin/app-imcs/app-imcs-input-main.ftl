<#ftl output_format="HTML" />
<div class="form-group col-md-6">
    <label class="col-md-4 required">申請案號</label>
    <div class="col-md-8">
        <div class="input-group">
            ${(main.appNo)!}
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">審核／案件狀態</label>
    <div class="col-md-8">
        <div class="input-group">
            ${(main.status)!}
        </div>
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">申請項目</label>
    <div class="col-md-10">
        <div class="input-group">
            <@tist.checkboxs path="main.appItemIds" options=appItems attributes='required' />
        </div>
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">身分別</label>
    <div class="col-md-10">
        <div class="input-group">
            <@tist.radioButtons path="main.appIdl.id" options=appIdls attributes='required' />
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">申請日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.appDate" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">證件備齊日</label>
    <div class="col-md-4">
        <@tist.dateText path="main.docokDate" attributes='required' />
    </div>
    <div class="col-md-4">
        <div class="checkbox no-margin">
            <input type="checkbox" id="sameAppDate" />
            <label for="sameAppDate" class="checkbox-inline same-app-date">同申請日期</label>
        </div>
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">戶籍地址</label>
    <div class="col-md-10">
        <@tist.address 
            cityPath="main.appPerson.zapCity.id" 
            townPath="main.appPerson.zapTown.id" 
            villagePath="main.appPerson.zapVill.id" 
            linPath="main.appPerson.zapLin" 
            addressPath="main.appPerson.zapAddr" 
            attributes='required' />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">通訊地址</label>
    <div class="col-md-10">
        <div class="checkbox no-margin">
            <input type="checkbox" id="sameZap" />
            <label for="sameZap" class="checkbox-inline same-zap">同戶籍地址</label>
        </div>
        <@tist.address 
            cityPath="main.appPerson.conCity.id" 
            townPath="main.appPerson.conTown.id" 
            villagePath="main.appPerson.conVill.id" 
            linPath="main.appPerson.conLin" 
            addressPath="main.appPerson.conAddr" 
            attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話1</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.tel1" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">手機號碼1</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.mobile1" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話2</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.tel2" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">手機號碼2</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.mobile2" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">備註說明</label>
    <div class="col-md-10">
        <@tist.textarea path="main.memo" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">案件所屬鄉鎮</label>
    <div class="col-md-10">
        <@tist.address 
            cityPath="main.caseCity.id" 
            townPath="main.caseTown.id"
            attributes='required' />
    </div>
</div>
<div class="form-group col-md-12">
    <button type="button" class="btn btn-raised btn-success">一次告知單</button>
</div>
<div class="col-md-12">
    <label class="col-md-2 required">檔案上傳</label>
    <div class="col-md-10">
        <@tist.multiFile path="main.attachs" />
    </div>
</div>
