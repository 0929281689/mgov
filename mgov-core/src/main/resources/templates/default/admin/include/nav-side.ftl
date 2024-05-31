<#ftl output_format="HTML">
<nav class="navbar-default navbar-side" role="navigation">
    <div class="sidebar-collapse">
        <ul class="nav" id="main-menu">
            <#list navMenus as navMenu>
            <li<#if navMenu.selected> class="active"</#if>>
                <a href="<#if (navMenu.url)??><@spring.url "${(navMenu.url)!}" /><#else>#</#if>"><i class="fa fa-${(navMenu.icon)!} "></i>${(navMenu.label)!} <span class="fa<#if navMenu.children?has_content> arrow</#if>"></span></a>
                <#if navMenu.children?has_content>
                <ul class="nav nav-second-level">
                    <li>
                    <#list navMenu.children as item>
                        <a <#if item.selected> class="active-menu" </#if>href="<#if (item.url)??><@spring.url "${(item.url)!}" /><#else>#</#if>"><i class="fa fa-${(item.icon)!}"></i>${(item.label)!}</a>
                    </#list>
                    </li>
                </ul>
                </#if>
            </li>
            </#list>
        </ul>
    </div>
</nav>
<script>
$(function(){
    $("nav a").click(function(){
        $("nav a.active-menu").toggleClass("active-menu");
        $(this).toggleClass("active-menu");
    });
});
</script>