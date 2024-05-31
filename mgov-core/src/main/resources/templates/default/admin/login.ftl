<#ftl output_format="HTML">
<#import "/spring.ftl" as spring />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta charset="utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<title>在地行動服務系統</title>

<!-- BOOTSTRAP STYLES-->
<link href="<@spring.url "/css/libs/bootstrap/3.2.0/bootstrap.css" />" rel="stylesheet" />
<!-- FONTAWESOME STYLES-->
<link href="<@spring.url "/css/libs/font-awesome/4.2.0/font-awesome.css" />" rel="stylesheet" />
<!-- GOOGLE FONTS-->
<link href='http://fonts.googleapis.com/css?family=Open+Sans' rel='stylesheet' type='text/css' />

</head>
<body style="background-color: #E2E2E2;">
	<div class="container">
		<div class="row text-center " style="padding-top: 100px;">
			<span style="font-size:28px">在地行動服務系統</span>
		</div>
		<div class="row ">
			<div
				class="col-md-4 col-md-offset-4 col-sm-6 col-sm-offset-3 col-xs-10 col-xs-offset-1">

				<div class="panel-body">
					<form role="form" action="<@spring.url "/admin/login/process" />" method="post">
						<br />
						<div class="form-group input-group">
							<span class="input-group-addon"><i class="fa fa-tag"></i></span>
							<input type="text" name="username" value="admin" class="form-control"
								placeholder="帳號" />
						</div>
						<div class="form-group input-group">
							<span class="input-group-addon"><i class="fa fa-lock"></i></span>
							<input type="password" name="password" value="" class="form-control"
								placeholder="密碼" />
						</div>
						<input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
						<input id="juanLogin" type="submit" class="btn btn-danger" value="登入" onclick="document.forms[0].action+='?juan'"/>
						${(Session.SPRING_SECURITY_LAST_EXCEPTION)!}
						<hr />
						瀏覽器建議使用IE 10.0以上版本<br />
						最佳螢幕解析度 1024x768
					</form>
				</div>

			</div>


		</div>
	</div>

</body>
</html>
