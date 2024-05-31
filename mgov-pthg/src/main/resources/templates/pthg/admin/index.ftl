<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">

<head>
    <#include "*/include/meta.ftl" />
</head>

<body class="hold-transition skin-blue sidebar-mini sidebar-collapse">
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div class="content-wrapper">
            <@tist.breadCrumbs />
            <section class="content">
                <!-- Main content -->
                <section class="content">
                    <!-- Your Page Content Here -->
                    <div class="index container">
                        <div class="row">                        
<!--                        
                            <div class="col-xs-6 col-sm-3"><a href="#"><img src="<@spring.url "/css/images/svg/btn_01.svg" />" alt="連結至低收入戶生活補助" class="img-responsive"/></a>
                                <h4>低收入戶生活補助</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="#"><img src="<@spring.url "/css/images/svg/btn_02.svg" />" alt="連結至中低收入戶資格審查認定" class="img-responsive"/></a>
                                <h4>中低收入戶資格審查認定</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="#"><img src="<@spring.url "/css/images/svg/btn_03.svg" />" alt="連結至中低收入老人生活津貼" class="img-responsive"/></a>
                                <h4>中低收入老人生活津貼</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="#"><img src="<@spring.url "/css/images/svg/btn_04.svg" />" alt="連結至身心障礙生活補助" class="img-responsive"/></a>
                                <h4>身心障礙生活補助</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="#"><img src="<@spring.url "/css/images/svg/btn_05.svg" />" alt="連結至馬上關懷急難救助" class="img-responsive"/></a>
                                <h4>馬上關懷急難救助</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="#"><img src="<@spring.url "/css/images/svg/btn_06.svg" />" alt="連結至身心障礙日間照顧及住宿式照顧費用補助" class="img-responsive"/></a>
                                <h4>身心障礙日間照顧及住宿式照顧費用補助</h4></div>
-->
                            <div class="col-xs-6 col-sm-3"><a href="<@spring.url "/admin/app-swis/swis_d1_aidr" />"><img src="<@spring.url "/css/images/svg/btn_07.svg" />" alt="連結至特殊境遇家庭扶助" class="img-responsive"/></a>
                                <h4>特殊境遇家庭扶助</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="<@spring.url "/admin/app-swis/swis_e1_aidr" />"><img src="<@spring.url "/css/images/svg/btn_12.svg" />" alt="連結至弱勢兒童及少年生活扶助" class="img-responsive"/></a>
                                <h4>弱勢兒童及少年生活扶助</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="<@spring.url "/admin/app-swis/swis_e5_aidr" />"><img src="<@spring.url "/css/images/svg/btn_08.svg" />" alt="連結至弱勢家庭兒童及少年緊急生活扶助" class="img-responsive"/></a>
                                <h4>弱勢家庭兒童及少年緊急生活扶助</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="<@spring.url "/admin/app-unemploy-parenting" />"><img src="<@spring.url "/css/images/svg/btn_09.svg" />" alt="連結至父母未就業家庭育兒津貼" class="img-responsive"/></a>
                                <h4>父母未就業家庭育兒津貼</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="<@spring.url "/admin/app-nap" />"><img src="<@spring.url "/css/images/svg/btn_10.svg" />" alt="連結至國民年金保費減免" class="img-responsive"/></a>
                                <h4>國民年金保費減免</h4></div>
                            <div class="col-xs-6 col-sm-3"><a href="<@spring.url "/admin/app-dm" />"><img src="<@spring.url "/css/images/svg/btn_11.svg" />" alt="身心障礙手冊換證作業" class="img-responsive"/></a>
                                <h4>身心障礙手冊換證作業</h4></div>
                            
                        </div>
                    </div>
                </section>
                <!-- /.content -->
        </div>
    </div>
    <#include "*/include/footer.ftl" />
</body>

</html>
