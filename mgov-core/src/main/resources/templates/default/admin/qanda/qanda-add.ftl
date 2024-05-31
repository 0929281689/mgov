<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <#include "*/include/meta.ftl">
    <script src="<@spring.url "/js/admin/qanda.js" />"></script>
    <script>
    $(function() {
		// ckeditor
		CKEDITOR.replace('detail');
    })
    </script>
</head>
<body>
    <div id="wrapper">
        <#include "*/include/nav-top.ftl">
        <!-- /. NAV TOP  -->
        
        <#include "*/include/nav-side.ftl">
        <!-- /. NAV SIDE  -->
        
        <div id="page-wrapper">
			<div id="page-inner">
				<!-- /. ROW  -->
				<div class="row">
					<div class="col-md-12 col-sm-12 col-xs-12">
						<@tist.breadCrumbs />
						<div class="panel panel-info">
							<div class="panel-heading">
								<a href="<@spring.url "/admin/qanda/index" />" class="btn btn-sm btn-info" title="回列表">回列表</a>
							</div>
							<div class="panel-body">
								<form id="form1" role="form" action="<@spring.url "/admin/qanda/add" />" method="post" class="tist-validate">
									<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
									
									<table class="table table-striped table-bordered table-hover">
										<tr>
											<td class="col-md-3 col-xs-3"><label class="required">標題</label></td>
											<td>
												<@tist.text path="qanda.title" attributes='required' />
											</td>
										</tr>
										<tr>
											<td><label class="required">發布期間</label></td>
											<td>
												<@tist.dateText path="qanda.startDate" attributes='required' />
												<span class="pull-left">～</span>
												<@tist.dateText path="qanda.stopDate" />
											</td>
										</tr>
										<tr>
											<td><label>內容</label></td>
											<td>
												<textarea id="detail" name="detail" class="form-control" rows="9"></textarea>
											</td>
										</tr>
										<tr>
											<td><label>停用</label></td>
											<td>
												<@tist.checkboxs path="qanda.disabled" options=disables />
											</td>
										</tr>
									</table>
								
									<button type="submit" class="btn btn-info">新增</button>
									
								</form>
							</div>
						</div>
					</div>
					
				</div>
				<!--/.ROW-->
				
			</div>
		</div>
        <!-- /. PAGE WRAPPER  -->
    </div>
    <!-- /. WRAPPER  -->

    <#include "*/include/footer.ftl">
    <!-- /. FOOTER  -->
    

</body>
</html>
