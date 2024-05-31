
$(function() {
	
})

/**
 * 刪除確認訊息
 * @param id
 */
function delConfirm(id) {
	$('#formDel [name="id"]').val(id);
	$('#confirmModal').modal('show');
}

/**
 * 新增更多檔案
 * @param element
 */
function addMoreFile(element) {
	var len = $('[type="file"]').length;
	var html = '<div class="fileupload fileupload-new" data-provides="fileupload">' +
					'<span class="btn btn-file btn-default">' +
						'<span class="fileupload-new">選擇檔案</span>' +
						'<span class="fileupload-exists">選擇其他檔案</span>' +
						'<input type="file" name="attachs[' + len + '].file">' +
					'</span>' +
					'<span class="fileupload-preview"></span>' +
					'<a href="#" class="close fileupload-exists" data-dismiss="fileupload" style="float: none" title="×">×</a> ' +
					'<span class="btn btn-default" onclick="cancelFile(this)">取消</span>' +
				'</div>'
	$(element).before(html);
}

/**
 * 取消檔案
 * @param element
 */
function cancelFile(element) {
	$(element).parent().remove();
	
	// 重新命名名稱
	$('[type="file"]').attr("name", "").each(function(i) {
		$(this).attr("name", "attachs[" + i + "].file");
	});
	
}

/**
 * 顯示檔案modal
 * @param id
 */
function showFileModal(id) {
	$.ajax({
		url: com.tist.BASE_URL + '/admin/attach/findOne',
		data: {
			id: id
		},
		dataType: 'json',
		type: 'post',
		success: function(data) {
			$('#fileForm input[name="attachs[0].id"]').val(data.id);
			$('#fileForm input[name="attachs[0].name"]').val(data.name);
			$('#fileForm input[name="attachs[0].sort"]').val(data.sort);
			if (data.disabled) {
				$('#fileForm [name="attachs[0].disabled"]:eq(0)').attr("checked", "checked");
			} else {
				$('#fileForm [name="attachs[0].disabled"]:eq(1)').attr("checked", "checked");
			}
			$('#fileDownload').attr("href", com.tist.BASE_URL + "/admin/attach/" + data.id);
			
			$('#fileModal').modal("show");
		},
		error: function(msg) {
			alert("get data error");
		}
	})
}

/**
 * 刪除檔案modal
 * @param id
 */
function deleteFileModal() {
	$('#deleteFileForm input[name="attachs[0].id"]').val( $('#fileForm input[name="attachs[0].id"]').val() );
	$('#deleteFileModal').modal('show');
}