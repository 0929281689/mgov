<#ftl output_format="HTML">
<#global htmlEscape=true />
<#setting url_escaping_charset="UTF-8" />
<#import "/spring.ftl" as spring />
<#import "tist.ftl" as tist />
<meta charset="utf-8" />
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<meta name="_csrf_parameter" content="${(_csrf.parameterName)!}" />
<meta name="_csrf_header" content="${(_csrf.headerName)!}" />
<meta name="_csrf" content="${(_csrf.token)!}" />
<title>在地行動服務系統後台</title>
<link href="<@spring.url "/css/libs/bootstrap/3.2.0/bootstrap.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/font-awesome/4.2.0/font-awesome.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/jstree/3.3.1/style.min.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/fontawesome-iconpicker/1.0.0/fontawesome-iconpicker.min.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/bootstrap-fileupload/2.3.1/bootstrap-fileupload.min.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/bootstrap-datepicker/2.0/datepicker.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/fezvrasta/3/bootstrap-material-design.min.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/libs/fezvrasta/3/ripples.min.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/admin/basic.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/admin/custom.css" />" rel="stylesheet" />
<link href="<@spring.url "/css/admin/base.css" />" rel="stylesheet" />
<script src="<@spring.url "/js/libs/jquery/1.10.2/jquery.js" />"></script>
<script src="<@spring.url "/js/libs/bootstrap/3.2.0/bootstrap.js" />"></script>
<script src="<@spring.url "/js/libs/fezvrasta/3/material.min.js" />"></script>
<script src="<@spring.url "/js/libs/fezvrasta/3/ripples.min.js" />"></script>
<script src="<@spring.url "/js/libs/jquery.validate/1.14.0/jquery.validate.min.js" />"></script>
<script src="<@spring.url "/js/libs/jquery.validate/1.14.0/additional-methods.min.js" />"></script>
<script src="<@spring.url "/js/libs/jquery.validate/1.14.0/messages_zh_TW.js" />"></script>
<script src="<@spring.url "/js/libs/jquery.metisMenu/jquery.metisMenu.js" />"></script>
<script src="<@spring.url "/js/libs/jquery.steps/1.0.4/jquery.steps.js" />"></script>
<script src="<@spring.url "/js/libs/jstree/3.3.1/jstree.min.js" />"></script>
<script src="<@spring.url "/js/libs/fontawesome-iconpicker/1.0.0/fontawesome-iconpicker.min.js" />"></script>
<script src="<@spring.url "/js/libs/bootstrap-fileupload/2.3.1/bootstrap-fileupload.js" />"></script>
<script src="<@spring.url "/js/libs/bootstrap-datepicker/2.0/bootstrap-datepicker.min.js" />"></script>
<script src="<@spring.url "/js/libs/bootstrap-datepicker/2.0/locales/bootstrap-datepicker.zh-TW.js" />"></script>
<script src="<@spring.url "/js/libs/ckeditor/4.5.9/ckeditor.js" />"></script>
<script src="<@spring.url "/js/admin/custom.js" />"></script>
<script src="<@spring.url "/js/admin/base.js" />"></script>
<!--[if le IE 9]>
<script src="<@spring.url "/js/admin/ie-compitable.js" />"></script>
<![endif]-->
<script>
com.tist.BASE_URL = "<@spring.url "" />";
</script>
<script src="<@spring.url "/js/protection/csrf.js" />"></script>