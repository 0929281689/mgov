<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
</head>

<body>
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div id="page-wrapper">
            <div id="page-inner">
                <@tist.breadCrumbs />
                <div class="panel panel-default">
                    <div class="panel-heading">
                        <@tist.linkButton href="/admin/app-dpp/index.html" title="admin.button.return" />
                    </div>
                    <div class="panel-body">
                        <#if (main.id)??>
                            <#assign action="/admin/app-dpp/update.html" />
                        <#else>
                            <#assign action="/admin/app-dpp/add.html" />
                        </#if>
                        <form role="form" action="<@spring.url action />" method="POST" enctype="multipart/form-data" class="tist-validate">
                            <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                            <@spring.formHiddenInput path="main.id" />
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">身份證字號</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <@tist.text path="main.appPerson.personId" attributes='required' />
                                        <span class="input-group-btn">
                                            <button class="btn btn-raised btn-success">帶入手冊資料</button>
                                         </span>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">申請日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appDate" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">出生日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appPerson.birthday" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.name" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">性別</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons path="main.appPerson.gender" options={"男":"男","女":"女"} attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">障礙類別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇障礙類別"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">障礙等級</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇障礙等級"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">鑑定日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">重新鑑定年月</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">有效期註記</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">手冊註銷及沒入日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">手冊註銷及沒入原因</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">聯絡電話</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.tel1" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">手機號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.mobile1" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">戶籍地址</label>
                                <div class="col-md-10">
                                    <@tist.address cityPath="main.appPerson.zapCity.id" townPath="main.appPerson.zapTown.id" villagePath="main.appPerson.zapVill.id" addressPath="main.appPerson.zapAddr" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">通訊地址</label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.xxx" options={"true":"同戶籍地址"}/>
                                    <@tist.address cityPath="main.appPerson.conCity.id" townPath="main.appPerson.conTown.id" villagePath="main.appPerson.conVill.id" addressPath="main.appPerson.conAddr" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">有效期限</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">停車證編號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">駕照號碼</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">牌照號碼</label>
                                <div class="col-md-4">
                                    <@tist.text path="main.xxx" />
                                </div>
                                <div class="col-md-4">
                                    <@tist.singleSelect path="main.xxx" options={"汽車":"汽車","機車":"機車"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">與身障者關係</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">申請人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.name" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請人身份證字號</label>
                                <div class="col-md-4">
                                    <@tist.singleSelect path="main.xxx" options={"本國籍":"本國籍"} />
                                </div>
                                <div class="col-md-4">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請人電話</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.tel2" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">申請人手機</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.appPerson.mobile2" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">申請人地址</label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.xxx" options={"true":"同戶籍地址"}/>
                                    <@tist.address cityPath="main.appPerson.conCity.id" townPath="main.appPerson.conTown.id" villagePath="main.appPerson.conVill.id" addressPath="main.appPerson.conAddr" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">核發日期</label>
                                <div class="col-md-10">
                                    <@tist.dateText path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">申請方式</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">舊證處理方式</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">發文日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">發文文號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">領證方式</label>
                                <div class="col-md-10">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">備註說明</label>
                                <div class="col-md-10">
                                    <@tist.textarea path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">案件所屬鄉鎮</label>
                                <div class="col-md-10">
                                    <@tist.address cityPath="main.caseCity.id" townPath="main.caseTown.id" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <button type="button" class="btn btn-raised btn-success">一次告知單</button>
                            </div>
                            
                            <div class="col-md-12 no-margin">
                                <label class="col-md-2 required">檔案上傳</label>
                                <div class="col-md-10">
                                    <@tist.multiFile path="main.xxx" />
                                </div>
                            </div>
                            
                            <button type="submit" class="btn btn-raised btn-info">暫存</button>
                            <button type="submit" class="btn btn-raised btn-info">補件重送</button>
                            <button type="submit" class="btn btn-raised btn-info">儲存並送件</button>
                            <button type="submit" class="btn btn-raised btn-success">拋轉</button>
                            <button type="submit" class="btn btn-raised btn-success">結案</button>
                            <button type="submit" class="btn btn-raised btn-danger">退件</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
