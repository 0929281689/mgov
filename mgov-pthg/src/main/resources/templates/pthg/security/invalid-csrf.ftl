<#ftl output_format="HTML">
<#import "/spring.ftl" as spring />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
    <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <title>Invalid CSRF</title>
        <!-- BOOTSTRAP STYLES-->
        <link href="<@spring.url "/css/libs/bootstrap/3.2.0/bootstrap.css" />" rel="stylesheet" />
        <!-- FONTAWESOME STYLES-->
        <link href="<@spring.url "/css/libs/font-awesome/4.2.0/font-awesome.css" />" rel="stylesheet" />
        <!-- GOOGLE FONTS-->
        <link href='http://fonts.googleapis.com/css?family=Open+Sans' type='text/css' rel='stylesheet' />
    </head>
    <body style="background-color: #E2E2E2;">
        <div class="container">
            <div class="row text-center" style="padding-top: 100px;">
                <span style="font-size: 5em;color: red;">Detected CSRF Attacks</span>
            </div>
        </div>
    </body>
</html>