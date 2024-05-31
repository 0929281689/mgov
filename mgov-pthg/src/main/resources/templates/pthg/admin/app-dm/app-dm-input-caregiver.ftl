<#ftl output_format="HTML" />
<script>
$(function(){
    $("#sameGuardian").change(function(){
        if(!this.checked){
            return;
        }
        
        $("input[name=careCname]").val($("input[name=contCname]").val());
        $("input[name=careBirthday]").val($("input[name=contBirthday]").val());
        var contRelText = $("select[name='contRel.id']").find("option:selected").text();
        $("select[name='careRel.id']").find("option:contains('"+contRelText+"')").prop("selected",true);
        $(":radio[name=careGender][value="+$(":radio[name=contGender]:checked").val()+"]").prop("checked",true);
        $("input[name=careTitle]").val($("input[name=contTitle]").val());
        $("input[name=careRelOther]").val($("input[name=contRelOther]").val());
        $("input[name=careTel]").val($("input[name=contTel]").val());
        $("input[name=careMobile]").val($("input[name=contMobile]").val());
        $("input[name=careAddr]").val($("input[name=contAddr]").val());
    });
});
</script>
<div class="form-group col-md-12">
    <div class="checkbox no-margin">
        <input type="checkbox" id="sameGuardian" />
        <label for="sameGuardian" class="checkbox-inline">同監護人</label>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">姓名</label>
    <div class="col-md-8">
        <@tist.text path="main.careCname" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">出生日期</label>
    <div class="col-md-8">
        <@tist.dateText path="main.careBirthday" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">關係</label>
    <div class="col-md-8">
        <@tist.singleSelect path="main.careRel.id" options={ "": "請選擇..."}+careRels/>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">性別</label>
    <div class="col-md-8">
        <@tist.radioButtons path="main.careGender" options=genders />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">關係備註</label>
    <div class="col-md-10">
        <div class="input-group">
            <label class="input-group-addon">【親戚】稱謂：</label>
            <@tist.text path="main.careTitle" />
            <label class="input-group-addon">【其他】說明：</label>
            <@tist.text path="main.careRelOther" />
        </div>
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡電話</label>
    <div class="col-md-8">
        <@tist.text path="main.careTel" />
    </div>
</div>
<div class="form-group col-md-6">
    <label class="col-md-4">聯絡手機</label>
    <div class="col-md-8">
        <@tist.text path="main.careMobile" />
    </div>
</div>
<div class="form-group col-md-12">
    <label class="col-md-2">聯絡地址</label>
    <div class="col-md-10">
        <div class="checkbox no-margin">
            <input type="checkbox" id="sameZap3" />
            <label for="sameZap3" class="checkbox-inline same-zap-text">同戶籍地址</label>
            <input type="checkbox" id="sameCon3" />
            <label for="sameCon3" class="checkbox-inline same-con-text">同居住地址</label>
        </div>
        <@tist.text path="main.careAddr" />
    </div>
</div>
