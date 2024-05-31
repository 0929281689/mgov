<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <#include "*/include/meta.ftl">
    <script>
    $(function() {
    	$('#sort').rules("add", {digits: true});
    	
		// ckeditor
		CKEDITOR.replace('detail');
    })
    </script>
</head>
<body class="hold-transition skin-blue sidebar-mini">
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
						<ol class="breadcrumb">
							<li><a href="#">Home</a></li>
							<li class="active">影音故事修改</li>
						</ol>
						<div class="panel panel-info">
							<div class="panel-heading">
								<a href="<@spring.url "/admin/movie/index" />" class="btn btn-sm btn-info" title="回列表">回列表</a>
							</div>
							<div class="panel-body">
								<form id="form1" role="form" action="<@spring.url "/admin/movie/update" />" method="post" class="tist-validate">
									<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
									<input type="hidden" name="id" value="${movie.id}" />
									
									<table class="table table-striped table-bordered table-hover">
										<tr>
											<td class="col-md-2 col-xs-2"><label class="required">標題</label></td>
											<td>
												<@tist.text path="movie.title" attributes='required' />
											</td>
										</tr>
										<tr>
											<td><label>內容</label></td>
											<td>
												<textarea id="detail" name="detail" class="form-control" rows="9">${movie.detail}</textarea>
											</td>
										</tr>
										<tr>
											<td><label class="required">YouTube連結</label></td>
											<td>
												<@tist.text path="movie.linkUrl" attributes='required' />
												請輸入YouTube連結如https://www.youtube.com/watch?v=bEcDYK6C7kg
											</td>
										</tr>
										<tr>
											<td><label>停用</label></td>
											<td>
												<@tist.checkboxs path="movie.disabled" options=disables />
											</td>
										</tr>
										<tr>
											<td><label class="required">排序</label></td>
											<td>
												<@tist.text path="movie.sort" attributes='required' />
											</td>
										</tr>
										<tr>
											<td><label>張貼者</label></td>
											<td>
												${movie.createUserId}
											</td>
										</tr>
										<tr>
											<td><label>建立時間</label></td>
											<td>
												${movie.createTime}
											</td>
										</tr>
										<tr>
											<td><label>修改者</label></td>
											<td>
												${movie.modifyUserId}
											</td>
										</tr>
										<tr>
											<td><label>修改時間</label></td>
											<td>
												${movie.modifyTime}
											</td>
										</tr>
									</table>
								
									<button type="submit" class="btn btn-info">修改</button>
									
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
