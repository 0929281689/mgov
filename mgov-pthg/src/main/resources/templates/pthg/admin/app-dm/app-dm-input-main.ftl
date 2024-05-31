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
    <label class="col-md-4 required">申請日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.appDate" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">申請項目</label>
    <div class="col-md-8">
        <@tist.radioButtons path="main.appKind" options=appKinds />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">身份別</label>
    <div class="col-md-4">
        <@tist.singleSelect path="main.appPerson.nateCode.id" options=nateCodes />
    </div>
    <div class="col-md-4">
        <@tist.checkboxs path="main.appPerson.aborigine" options={ "true": "原住民"}/>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">身份證字號</label>
    <div class="col-md-8">
        <div class="input-group">
            <@tist.text path="main.appPerson.personId" attributes='required' />
            <span class="input-group-btn">
                <button type="button" class="btn btn-raised btn-success disabled">查換證通知</button>
            </span>
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">性別</label>
    <div class="col-md-8">
        <@tist.radioButtons path="main.appPerson.gender" options=genders attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.name" attributes='required' />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4 required">出生日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.appPerson.birthday" attributes='required' />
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
    <label class="col-md-2 required">居住地址</label>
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
<div class="form-group col-md-12">
    <label class="col-md-2 required">公文送達地址</label>
    <div class="col-md-10">
        <div class="checkbox no-margin">
            <input type="checkbox" id="sameZap1" />
            <label for="sameZap1" class="checkbox-inline same-zap">同戶籍地址</label>
            <input type="checkbox" id="sameCon1" />
            <label for="sameCon1" class="checkbox-inline same-con">同居住地址</label>
        </div>
        <div>
            <@tist.address 
                cityPath="main.paperCity.id" 
                townPath="main.paperTown.id" 
                villagePath="main.paperVill.id"
                linPath="main.paperLin"  
                addressPath="main.paperAddr"
                attributes='required' />
        </div>
        <div class="input-group col-md-12">
            <div class="input-group-addon">公文送達地址備註：</div>
            <@tist.text path="main.paperMemo" />
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話(H)</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.tel1" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話(O)</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.tel2" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">手機</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.mobile1" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">傳真</label>
    <div class="col-md-8">
        <@tist.text path="main.appPerson.mobile2" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">電子信箱</label>
    <div class="col-md-10">
        <@tist.text path="main.appPerson.email" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">是否放棄健保減免</label>
    <div class="col-md-10">
        <@tist.radioButtons path="main.quitInsmid" options={ "true": "是", "": "否"} />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">教育程度</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.appPerson.eduLevel.id" options={ "": "請選擇..."}+eduLevels />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">職業狀況</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.jobKind.id" options={ "": "請選擇..."}+jobKinds />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">居住狀況</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.liveSituation.id" options={ "": "請選擇..."}+liveSituations />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">經濟狀況</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.familyEconstat.id" options={ "": "請選擇..."}+familyEconstats />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">照顧負荷狀況</label>
    <div class="col-md-10">
        <div class="checkbox no-margin">
            <input type="checkbox" id="careStatus1" />
            <label for="careStatus1" class="checkbox-inline">家中尚有其他45歲以上身心障礙者 ，
                <@spring.formInput path="main.careStatusNumbers['家中尚有其他45歲以上身心障礙者']"/>位</label>
            <br />
            <input type="checkbox" id="careStatus2" />
            <label for="careStatus2" class="checkbox-inline">家中尚有其他45歲以下身心障礙者 ，
                <@spring.formInput path="main.careStatusNumbers['家中尚有其他45歲以下身心障礙者']"/>位</label>
            <br />
            <input type="checkbox" id="careStatus3" />
            <label for="careStatus3" class="checkbox-inline">家中尚有65歲以上老人（非身心障礙者） ，
                <@spring.formInput path="main.careStatusNumbers['家中尚有65歲以上老人_非身心障礙者']"/>位</label>
            <br />
            <input type="checkbox" id="careStatus4" />
            <label for="careStatus4" class="checkbox-inline">家中無其他身心障礙者 </label>
        </div>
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
<div class="col-md-12">
    <label class="col-md-2 required">檔案上傳<br />*表示必要</label>
    <div class="col-md-10">
        <ul class="list-inline">
            <li>*舊證件</li>
            <li>*身分證正反面</li>
            <li>*同意蓋章文件或平板上簽名</li>
            <li>*照片(紙本，照片背面寫上村里、姓名)</li>
            <li>受委託人身分證正反面</li>
        </ul>
        <br />
        <@tist.multiFile path="main.attachs" />
    </div>
</div>
