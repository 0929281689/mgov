<#ftl output_format="HTML">
<#import "/spring.ftl" as spring />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>在地行動服務系統</title>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>Login_屏東縣在地行動服務</title>
    <!-- Tell the browser to be responsive to screen width -->
    <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <!-- Bootstrap 3.3.6 -->
    <link rel="stylesheet" href="<@spring.url "/css/libs/bootstrap/3.2.0/bootstrap.css" />">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.6.0/css/font-awesome.min.css">
    <!-- Ionicons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/ionicons/2.0.1/css/ionicons.min.css">
    <!-- Theme style -->
    <link rel="stylesheet" href="<@spring.url "/css/admin/AdminTIST.min.css" />">
    <link rel="stylesheet" href="<@spring.url "/css/admin/skin-blue-green.css" />">
    <link rel="stylesheet" href="<@spring.url "/css/admin/style.css" />" type="text/css">

    <!-- HTML5 Shim and Respond.js IE8 support of HTML5 elements and media queries -->
    <!-- WARNING: Respond.js doesn't work if you view the page via file:// -->
    <!--[if lt IE 9]>
    <script src="https://oss.maxcdn.com/html5shiv/3.7.3/html5shiv.min.js"></script>
    <script src="https://oss.maxcdn.com/respond/1.4.2/respond.min.js"></script>
    <![endif]-->
</head>

<body class="hold-transition login-page">
    <div class="login-box">
        <div class="login-logo">
            <p><img src="<@spring.url "/css/images/logo.png"/>"></p>
            <p><strong>屏東縣</strong>在地行動服務系統</p>
        </div>
        <!-- /.login-logo -->
        <div class="login-box-body">
            <form role="form" action="<@spring.url "/admin/login/process" />" method="post">
                <div class="box-body">
                    <div class="form-group has-feedback">
                        <label for="user"><strong>帳號</strong></label>
                        <input type="text" name="username" value="admin" class="form-control" placeholder="帳號" />
                    </div>
                    <div class="form-group has-feedback">
                        <label for="password"><strong>密碼</strong></label>
                        <input type="password" name="password" value="" class="form-control" placeholder="密碼" />
                    </div>
                </div>
                <div class="row">
                    <div class="box-footer col-xs-12">
                        ${(Session.SPRING_SECURITY_LAST_EXCEPTION)!}
                        <input id="juanLogin" type="submit" class="btn btn-primary btn-block" value="登入" onclick="document.forms[0].action+='?juan'"/>
                    </div>
                    <!-- <div class="col-xs-12 text-right"><a href="#"><i class="fa fa-question-circle" aria-hidden="true"></i> 忘記密碼</a></div> -->
                </div>
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />                
			</form>
		</div>
	</div>
</body>
</html>
