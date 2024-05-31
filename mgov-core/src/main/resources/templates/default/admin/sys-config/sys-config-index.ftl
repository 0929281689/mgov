<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
    <#include "*/include/meta.ftl" />
    <link href="<@spring.url "/css/libs/jstree/3.3.1/style.min.css" />" rel="stylesheet" />
    <script src="<@spring.url "/js/libs/jstree/3.3.1/jstree.min.js" />"></script>
    <script src="<@spring.url "/js/admin/sys-config.js" />"></script>
    <script>
    $(function() {
    	$('#no').rules('add', {maxlength: 20, alphanumeric: true});
    	$('#name').rules('add', {maxlength: 20});
    	$('#sort').rules('add', {maxlength: 3, digits: true});
    	$('[name="note"]').rules('add', {maxlength: 200});
    	
		// 顯示jsTree
		$('#jstree').jstree();
    })
    </script>
</head>
<body>
    <div id="wrapper">
        <#include "*/include/nav-top.ftl" />
        <#include "*/include/nav-side.ftl" />
        <div id="page-wrapper">
            <div id="page-inner">
					<@tist.breadCrumbs />
                    <div class="panel panel-default">
                        <div class="panel-body">
                        
							<div id="jstree">
								<ul>
								    <li data-jstree='{ "opened" : true }'>
								    	<span onclick="showLowerModal()">參數管理</span>
								    	<#if configs?has_content>
											<@recurse node=configs depth=1 />
										</#if>
										
										<#macro recurse node depth>
											<ul>
											<#list node as item>
								                <li> 
								                	<span>
										            	<span onclick="showModal('${item.id}');">
											            	${item.name}
															<#if item.disabled?? && item.disabled == true>
															(<span style="color:red">停用</span>)
															<#else>
															(<span style="color:blue">啟用</span>)	
															</#if>
										            	</span>
										            	&nbsp;&nbsp;
														<span onclick="showLowerModal('${item.id}');">新增下層</span>
													</span>
										            
										            <#if item.children?has_content>
														<@recurse node=item.children depth=depth+1 />
													</#if>
								                </li>
								            </#list>
											</ul>
										</#macro>
							    	</li>
								</ul>
							</div>
						</div>
					</div>
            </div>
        </div>
    </div>

    
	<form id="form2" action="" method="post" class="form-horizontal tist-validate">
		<input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
		<input type="hidden" name="id" />
		<input type="hidden" name="parent.id" />
	
		<div class="modal fade-scale" id="myModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
			<div class="modal-dialog">
				<div class="modal-content">
					<div class="modal-header">
						<button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
						<h4 class="modal-title" id="myModalLabel">新增</h4>
					</div>
					<div class="modal-body">
						
						<div class="form-group">
							<label class="col-sm-3 required">參數編號</label>
							<div class="col-sm-8">
								<@tist.text path="config.no" attributes='required' />
							</div>
						</div>
                        
                        <div class="form-group">
							<label class="col-sm-3 required">參數名稱</label>
							<div class="col-sm-8">
								<@tist.text path="config.name" attributes='required' />
							</div>
						</div>
                        
                        <div class="form-group">
                        	<label class="col-sm-3">停用</label>
							<div class="col-sm-5">
								<div class="radio">
									<label> 
										<input type="radio" name="disabled" value="true" />是
									</label>
									<label> 
										<input type="radio" name="disabled" value="" checked="checked" />否
									</label>
								</div>
							</div>
						</div>
                        
                        <div class="form-group">
							<label class="col-sm-3 required">排序</label>
							<div class="col-sm-3">
								<@tist.text path="config.sort" attributes='required' />
							</div>
						</div>
						
						<div class="form-group">
	                        <label class="col-sm-3">備註</label>
	                        <div class="col-sm-8">
	                            <textarea class="form-control" name="note" rows="3"></textarea>
	                        </div>
	                    </div>
                        
					</div>
					<div class="modal-footer">
						<button type="submit" id="submit_btn" class="btn btn-raised btn-primary">修改</button>
						<button type="button" class="btn btn-raised btn-danger" data-toggle="modal" data-target="#confirmModal">刪除</button>
						<button type="button" class="btn btn-raised btn-default" data-dismiss="modal">關閉</button>
					</div>
				</div>
			</div>
		</div>
	</form>
	
	<div class="modal fade-scale" id="confirmModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
	    <div class="modal-dialog">
	        <div class="modal-content">
	            <div class="modal-header">
	                <button type="button" class="close" data-dismiss="modal" aria-hidden="true">×</button>
	                <h4 class="modal-title">確認訊息</h4>
	            </div>
	            <div class="modal-body">
            		確定要刪除嗎?
	            </div>
	            <div class="modal-footer">
	                <a href="javascript:doDel()" type="button" class="btn btn-raised btn-primary">確定</a>
	                <button type="button" class="btn  btn-raised btn-default" data-dismiss="modal">取消</button>
	            </div>
	        </div>
	    </div>
	</div>

    <#include "*/include/footer.ftl" />
</body>
</html>
