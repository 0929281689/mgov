<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <#include "*/include/meta.ftl">
    <link href="<@spring.url "/css/admin/prettyPhoto.css" />" rel="stylesheet" />
    <script src="<@spring.url "/js/libs/bootstrap/0.0.5/bootstrap-typeahead.min.js" />"></script>
    <script src="<@spring.url "/js/libs/jquery/3.1.5/jquery.prettyPhoto.js" />"></script>
    <script src="<@spring.url "/js/libs/jquery/1.4.0/jquery.mixitup.min.js" />"></script>
    <script src="<@spring.url "/js/admin/galleryCustom.js" />"></script>
    <script src="<@spring.url "/js/admin/home-link.js" />"></script>
	<script>
	$(function() {
		$('#sort').rules('add', {digits: true});
		$('[name="departNameMsg"]').rules('add', {required: function() {
			if ($('[name="depart.id"]').val().trim() == "") {
				return true;
			}
			return false;
		}});
		$('.tist-validate').validate().settings.ignore = "departNameMsg";
		
		// typeahead
		$('#like-name').typeahead({
	        ajax: { 
	            url: com.tist.BASE_URL + '/admin/department/findByNameLikeForHomeLink',
	            triggerLength: 1,
				method: "post",
				preDispatch: function (query) {
		            return {
		                'like-name': query
		            }
		        }
			},
			displayField: 'name',
			valueField: 'id',
			scrollBar: true,
			onSelect: function(item) {
				$('#departName').html(item.text);
				$('[name="depart.id"]').val(item.value);
			}
	    });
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
						<@tist.breadCrumbs />
						<div class="panel panel-info">
							<div class="panel-heading">
								<a href="<@spring.url "/admin/home-link/index" />" class="btn btn-sm btn-info" title="回列表">回列表</a>
							</div>
							<div class="panel-body">
	                        	<#if errMsg??>
		                        	<div class="alert alert-danger alert-dismissable">
										<button type="button" class="close" data-dismiss="alert" aria-hidden="true">×</button>
										${errMsg}
									</div>
	                        	</#if>
							
								<form id="form1" action="<@spring.url "/admin/home-link/update" />" method="post" enctype="multipart/form-data" class="tist-validate">
									<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
									<input type="hidden" name="id" value="${homeLink.id}" />
									<input type="hidden" name="depart.id" value="${homeLink.depart.id}" />
								
									<table class="table table-striped table-bordered table-hover">
										<tr>
											<td class="col-md-3 col-xs-3"><label>篩選單位</label></td>
											<td>
												<input type="text" id="like-name" name="like-name" class="form-control" placeholder="請輸入單位" />
											</td>
										</tr>
										<tr>
											<td><label class="required">單位</label></td>
											<td>
												<div id="departName">${homeLink.depart.name!}</div>
												<input type="hidden" name="departNameMsg" />
											</td>
										</tr>
										<tr>
											<td><label class="required">類別</label></td>
											<td>
												<@tist.singleSelect path="homeLink.type" options=types attributes='required' />
											</td>
										</tr>
										<tr>
											<td><label class="required">標題</label></td>
											<td>
												<@tist.text path="homeLink.title" attributes='required' />
											</td>
										</tr>
										<tr>
											<td><label>連結</label></td>
											<td>
												<@tist.text path="homeLink.url" />
											</td>
										</tr>
										<tr>
											<td><label class="required">排序</label></td>
											<td>
												<@tist.text path="homeLink.sort" attributes='required' />
											</td>
										</tr>
										<tr>
											<td><label>停用</label></td>
											<td>
												<@tist.checkboxs path="homeLink.disabled" options=disables />
											</td>
										</tr>
										<tr>
											<td><label>上傳</label></td>
											<td>
												<#if homeLink.attach?has_content>
												<div id="port-folio">
													<div class="row">
														<div class="col-md-4 ">
															<div class="portfolio-item awesome mix_all" data-cat="awesome">
																<a href="javascript:showFileModal('${homeLink.attach.id}')" title="${homeLink.attach.name}">
																	<img src="<@spring.url "/admin/attach/${homeLink.attach.id}" />" class="img-responsive " alt="${homeLink.attach.name}" />
																</a>
															</div>
														</div>
													</div>
												</div>
												</#if>
											
												<div class="fileupload fileupload-new" data-provides="fileupload">
													<span class="btn btn-file btn-default">
														<span class="fileupload-new">選擇檔案</span>
														<span class="fileupload-exists">選擇其他檔案</span>
														<input type="file" name="attach.file" />
													</span>
													<span class="fileupload-preview"></span>
													<a href="#" class="close fileupload-exists" data-dismiss="fileupload" style="float: none">×</a>
												</div>
											</td>
										</tr>
										<tr>
											<td><label>張貼者</label></td>
											<td>
												${homeLink.createUserId}
											</td>
										</tr>
										<tr>
											<td><label>建立時間</label></td>
											<td>
												${homeLink.createTime}
											</td>
										</tr>
										<tr>
											<td><label>修改者</label></td>
											<td>
												${homeLink.modifyUserId}
											</td>
										</tr>
										<tr>
											<td><label>修改時間</label></td>
											<td>
												${homeLink.modifyTime}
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
