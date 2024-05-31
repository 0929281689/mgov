<#ftl output_format="HTML" />
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
    
</head>

<body class="body" style="padding:0; margin:0; display:block; background:#eeebeb; -webkit-text-size-adjust:none;" bgcolor="#eeebeb">
    <table align="center" cellpadding="0" cellspacing="0" width="100%">
        <tr>
            <td align="center" valign="top" style="background-color:#eeebeb" width="100%">
                <center>
                    <table cellspacing="0" cellpadding="0" width="600" class="w320">
                        <tr>
                            <td align="center" valign="top">
                                <table cellspacing="0" cellpadding="0" class="force-full-width" style="background-color:#3bcdb0;">
                                    <tr>
                                        <td style="background-color:#3bcdb0;">
                                            <table cellspacing="0" cellpadding="0" class="force-full-width">
                                                <tr>
                                                    <td style="font-size:40px; font-weight: 600; color: #ffffff; text-align:center;" class="mobile-spacing">
                                                        <div class="mobile-br">&nbsp;</div>
                                                        【預約申請通知】-請您處理一筆(${main.appType.name})申請/姓名：${main.appUserName}
                                                        <br/>
                                                    </td>
                                                </tr>
                                            </table>
                                        </td>
                                    </tr>
                                </table>
                                <table cellspacing="0" cellpadding="0" class="force-full-width" bgcolor="#ffffff">
                                    <tr>
                                        <td style="background-color:#ffffff; padding-top: 15px;">
                                            <center>
                                                <table style="margin:0 auto;" cellspacing="0" cellpadding="0" class="force-width-80">
                                                    <tr>
                                                        <td style="text-align:left;">
                                                            <br>
                                                            <strong>${main.underTaker.name}您好，預約案件資訊如下:</strong>
                                                            <br>案件編號：${main.no}
                                                            <br>姓名：${main.appUserName}
                                                            <br>通訊地址：${main.conCity.name}${main.conTown.name}${main.conVillage.name}${main.conRoad}
                                                            <br>聯絡電話：${main.tel}
                                                            <br>請儘速於${reminder.maxResponseDays}日內辦理，${reminder.maxResponseDays+reminder.maxApplyDays}日內辦畢，以免逾限。
                                                        </td>
                                                    </tr>
                                                </table>
                                                
                                            </center>
                                            
                                            <#include "*/include/footer.ftl" />
                                        </td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </table>
                </center>
            </td>
        </tr>
    </table>
</body>

</html>
