<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <#include "*/include/meta.ftl">
    <script src="<@spring.url "/js/admin/bulletin-check.js" />"></script>
</head>
<body>
    <div id="wrapper">
        <#include "*/include/nav-top.ftl">
        <!-- /. NAV TOP  -->
        
        <#include "*/include/nav-side.ftl">
        <!-- /. NAV SIDE  -->
        
        <div id="page-wrapper">
            <div id="page-inner">

				<div class="col-md-12">
					<@tist.breadCrumbs />
					
                  	<form action="<@spring.url "/admin/bulletin-check" />" method="POST">
                  	    <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                  	    
	                    <div class="panel panel-default">
	                        <div class="panel-heading">
								<button type="submit" class="btn btn-success">查詢</button>
	                        </div>
	                        <div class="panel-body">
							
								<div class="table-responsive">
									<table class="table table-striped table-bordered table-hover">
										<tr>
											<th colspan="4">資料篩選</th>
										</tr>
										<tr>
											<td>單位</td>
											<td>
												<@tist.text path="queryContext.conditions[like-depart.name]" />
											</td>
											<td>標題</td>
											<td>
												<@tist.text path="queryContext.conditions[like-title]" />
											</td>
										</tr>
									</table>
								</div>
								
	                            <div class="table-responsive">
	                                <table class="table table-striped table-bordered table-hover">
										<tr>
											<th colspan="6">查詢結果</th>
										</tr>
										<tr>
											<td>
												<label>單位</label>
												<@spring.formHiddenInput path="queryContext.sorts[depart]" />
											</td>
											<td>
												<label>標題</label>
												<@spring.formHiddenInput path="queryContext.sorts[title]" />
											</td>
											<td>
												<label>發布期間</label>
												<@spring.formHiddenInput path="queryContext.sorts[startDate]" />
											</td>
											<td>
												<label>審核</label>
												<@spring.formHiddenInput path="queryContext.sorts[disabled]" />
											</td>
											<td>
												<label>功能</label>
											</td>
										</tr>
										
                            			<#if (page?? && page.totalElements > 0 ) >
                                            <#list page.content as item>
											<tr>
												<td>
												<#if item.depart?has_content>
												${item.depart.name}
												</#if>
												</td>
												<td>${item.title}</td>
												<td>${item.startDate} ~ <br />${item.stopDate}</td>
												<td>${item.status}</td>
												<td>
													<a href="<@spring.url "/admin/bulletin-check/update/${item.id}" />" class="btn btn-sm btn-primary">
														<i class="glyphicon glyphicon-edit"></i>修改
													</a>
												</td>
											</tr>
											</#list>
										<#else>
											<tr align="center">
												<td colspan="6"><@spring.message "admin.index.no-result" /></td>
											</tr>
										</#if>
	                                </table>
	                            </div>
								
								<#if (page?? && page.totalElements > 0 ) >
									<@tist.pagination page=page />
								</#if>
	                        </div>
	                    </div>
                     </form>
                </div>
			
            </div>
            <!-- /. PAGE INNER  -->
        </div>
        <!-- /. PAGE WRAPPER  -->
    </div>
    <!-- /. WRAPPER  -->
	
    <#include "*/include/footer.ftl">
    <!-- /. FOOTER  -->
    

</body>
</html>
