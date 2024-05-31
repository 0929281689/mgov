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
                        <@tist.linkButton href="/admin/app-dm/index.html" title="admin.button.return" />
                    </div>
                    <div class="panel-body">
                        <#if (main.id)??>
                            <#assign action="/admin/app-dm/update.html" />
                        <#else>
                            <#assign action="/admin/app-dm/add.html" />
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
                                            <button class="btn btn-raised btn-success">查戶籍</button>
                                         </span>
                                    </div>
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
                                <label class="col-md-4 required">出生日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.appPerson.birthday" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">身份別</label>
                                <div class="col-md-8">
                                    <@tist.checkboxs path="main.appPerson.aborigine" options={"榮民":"榮民","原住民":"原住民"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">無詳細障礙別之多障者</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons path="main.xxx" options={"true":"是","false":"否"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">障礙類別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇障礙類別"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">障礙等級</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇障礙等級"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">初次鑑定日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">鑑定日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">是否需要重新鑑定</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons path="main.xxx" options={"true":"需要","false":"不需要"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">重新鑑定年月</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">個資使用同意</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"true":"同意將個人資料，提供給外單位使用"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">有效期註記</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">戶號</label>
                                <div class="col-md-10">
                                    <@tist.text path="main.xxx" attributes='required' />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">戶籍所在地</label>
                                <div class="col-md-10">
                                    <@tist.address cityPath="main.appPerson.zapCity.id" townPath="main.appPerson.zapTown.id" villagePath="main.appPerson.zapVill.id" addressPath="main.appPerson.zapAddr" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">住所性質</label>
                                <div class="col-md-10">
                                    <div class="input-group">
                                        <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                        <label class="input-group-addon">說明：</label>
                                        <@tist.text path="main.xxxx" />
                                    </div>
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2 required">通訊住址</label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.xxx" options={"true":"同戶籍地址"}/>
                                    <@tist.address cityPath="main.appPerson.conCity.id" townPath="main.appPerson.conTown.id" villagePath="main.appPerson.conVill.id" addressPath="main.appPerson.conAddr" />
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
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">教育程度</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">職業</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">家庭狀況(婚姻)</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">是否有娶外籍配偶</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons path="main.xxx" options={"true":"是","":"否"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">致殘年度</label>
                                <div class="col-md-8">
                                    <div class="input-group">
                                        <@tist.text path="main.xxx" />
                                        <span class="input-group-addon">年</span>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">致殘成因</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">監護(聯絡)人姓名</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">監護(聯絡)人電話</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">監護(聯絡)人住址</label>
                                <div class="col-md-10">
                                    <@tist.checkboxs path="main.xxx" options={"true":"同戶籍地址"}/>
                                    <@tist.address cityPath="main.appPerson.conCity.id" townPath="main.appPerson.conTown.id" villagePath="main.appPerson.conVill.id" addressPath="main.appPerson.conAddr" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">監護(聯絡)人與身障者關係</label>
                                <div class="col-md-2">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4 required">參加社會保險別</label>
                                <div class="col-md-8">
                                    <@tist.singleSelect path="main.xxx" options={"":"請選擇..."} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">是否放棄健保減免</label>
                                <div class="col-md-8">
                                    <@tist.radioButtons path="main.xxx" options={"true":"是","":"否"} />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">醫生診斷說明</label>
                                <div class="col-md-10">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">鑑定單位(醫院)</label>
                                <div class="col-md-10">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-12 no-margin">
                                <label class="col-md-2">鑑定人員</label>
                                <div class="col-md-10">
                                    <@tist.text path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">手冊核發日期</label>
                                <div class="col-md-8">
                                    <@tist.dateText path="main.xxx" />
                                </div>
                            </div>
                            
                            <div class="form-group col-md-6 no-margin">
                                <label class="col-md-4">手冊編號</label>
                                <div class="col-md-8">
                                    <@tist.text path="main.xxx" />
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
