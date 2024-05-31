<#ftl output_format="HTML">
<nav class="navbar navbar-default navbar-cls-top" role="navigation" style="margin-bottom: 0">
    <div class="navbar-header">
        <button type="button" class="navbar-toggle" data-toggle="collapse" data-target=".sidebar-collapse">
            <span class="sr-only">Toggle navigation</span>
            <span class="icon-bar"></span>
            <span class="icon-bar"></span>
            <span class="icon-bar"></span>
        </button>
        <a class="navbar-brand" href="<@spring.url "/admin/index.html" />">在地行動服務系統</a>
    </div>

    <div class="header-right">
        <form action="<@spring.url "/admin/logout" />" method="post">
    	<div class="inner-text" style="display:inline-block;margin-right:1em">${(currentUser.name)!}您好</div>
        <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
        <button type="submit" class="btn btn-raised btn-danger btn-sm" title="登出"><i class="fa fa-sign-out fa-2x"></i></button>
        </form>
    </div>
</nav>