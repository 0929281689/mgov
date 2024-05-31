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
<div class="form-group col-md-6">
    <label class="col-md-4 required">身份證字號</label>
    <div class="col-md-8">
        <div class="input-group">
            <@tist.text path="main.cripPerson.personId" attributes='required' />
            <span class="input-group-btn">
                <button type="button" class="btn btn-raised btn-success disabled">帶入手冊資料</button>
            </span>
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
    <label class="col-md-4 required">出生日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.cripPerson.birthday" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.cripPerson.name" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">性別</label>
    <div class="col-md-8">
        <@tist.radioButtons path="main.cripPerson.gender" options=genders attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">障礙類別</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.cripType.id" options={ "": "請選擇..."}+cripTypes />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">障礙等級</label>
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
    <label class="col-md-4">重新鑑定年月</label>
    <div class="col-md-8">
        <@tist.text path="main.reidentYm" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">有效期註記</label>
    <div class="col-md-8">
        <@tist.dateText path="main.validDate" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">手冊註銷及沒入日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.stopDate" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">手冊註銷及沒入原因</label>
    <div class="col-md-8">
        <@tist.text path="main.stopCode" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話</label>
    <div class="col-md-8">
        <@tist.text path="main.cripPerson.tel1" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">手機號碼</label>
    <div class="col-md-8">
        <@tist.text path="main.cripPerson.mobile1" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">戶籍地址</label>
    <div class="col-md-10">
        <@tist.address 
            cityPath="main.cripPerson.zapCity.id" 
            townPath="main.cripPerson.zapTown.id" 
            villagePath="main.cripPerson.zapVill.id"
            linPath="main.cripPerson.zapLin" 
            addressPath="main.cripPerson.zapAddr"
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
            cityPath="main.cripPerson.conCity.id" 
            townPath="main.cripPerson.conTown.id" 
            villagePath="main.cripPerson.conVill.id"
            linPath="main.cripPerson.conLin"  
            addressPath="main.cripPerson.conAddr"
            attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">有效期限</label>
    <div class="col-md-8">
        <@tist.dateText path="main.expireDate" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">停車證編號</label>
    <div class="col-md-8">
        <@tist.text path="main.parkingPermitNo" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">駕照號碼</label>
    <div class="col-md-8">
        <@tist.text path="main.licenseNo" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">牌照號碼</label>
    <div class="col-md-4">
        <@tist.text path="main.carNo" attributes='required'/>
    </div>
    <div class="col-md-4">
        <@tist.singleSelect path="main.carType.id" options=carTypes />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">與身障者關係</label>
    <div class="col-md-10">
        <@tist.singleSelect path="main.relation.id" options={ "": "請選擇..."}+relations attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">申請人姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.name" attributes='required'/>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">申請人身份證字號</label>
    <div class="col-md-4">
        <@tist.singleSelect path="main.appPerson.nateCode.id" options=nateCodes />
    </div>
    <div class="col-md-4">
        <@tist.text path="main.appPerson.personId" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">申請人電話</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.tel1" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">申請人手機</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.mobile1" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2 required">申請人地址</label>
    <div class="col-md-10">
        <div class="checkbox no-margin">
            <input type="checkbox" id="sameZap2" />
            <label for="sameZap2" class="checkbox-inline same-zap">同戶籍地址</label>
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
<div class="form-group col-md-12">
    <label class="col-md-2">核發日期</label>
    <div class="col-md-10">
        <@tist.dateText path="main.checkDate" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">申請方式</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.appKind.id" options={ "": "請選擇..."}+appKinds />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">舊證處理方式</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.dealKind.id" options={ "": "請選擇..."}+dealKinds />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">發文日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.govDate" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">發文文號</label>
    <div class="col-md-8">
        <@tist.text path="main.govDoc" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">領證方式</label>
    <div class="col-md-10">
        <@tist.singleSelect path="main.getWay.id" options={ "": "請選擇..."}+getWays />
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
