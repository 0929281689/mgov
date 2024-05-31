/**
 * 新增更多圖片
 * @param element
 */
function addMoreImage(element) {
	var len = $('[type="file"]').length;
	var html = '<div class="form-group">' +
					'<div class="">' +
						'<div class="fileupload fileupload-new" data-provides="fileupload">' +
							'<div class="fileupload-preview thumbnail" style="width: 200px; height: 150px;"></div>' +
							'<div>' +
								'<span class="btn btn-file btn-success">' +
									'<span class="fileupload-new">選擇圖片</span>' +
									'<span class="fileupload-exists">更改</span>' + 
									'<input type="file" name="attachs[' + len + '].file">' + 
								'</span>' +
								'<a href="#" class="btn btn-danger fileupload-exists" data-dismiss="fileupload">移除</a>' +
							'</div>' +
						'</div>' +
					'</div>' +
				'</div>';
	
	$(element).before(html);
}

/**
 * 刪除確認訊息
 * @param id
 */
function delConfirm(id) {
	$('#formDel [name="id"]').val(id);
	$('#confirmModal').modal('show');
}

/**
 * 顯示圖片modal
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
			$('#fileForm img').attr("src", com.tist.BASE_URL + '/admin/attach/' + data.id);
			$('#fileDownload').attr("href", com.tist.BASE_URL + "/admin/attach/" + data.id);
			
			$('#fileModal').modal("show");
		},
		error: function(msg) {
			console.log(msg);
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

/**
 * 改變單位種類
 */
function chgActivityType() {
	var type = $('#type').val(),
		url = '';
	
	// 先改變部門名稱
	$('#department').html('<option value="">請選擇單位</option>');
	switch(type) {
	case 'academy':
	case 'activity':
	case 'institution':
		url = com.tist.BASE_URL + '/admin/' + type + '-main-info/findByUserDepartment';
		$('#department').attr("name", type + "." + type + "Id");
		break;
	default:
		return alert('找不到類別');
	}

	$.ajax({
		url: url,
		dataType: 'json',
		type: 'post',
		success: function(data) {
			if (data && data.length > 0) {
				var arr = [];
				for (var i = 0; i < data.length; i ++) {
					var id = data[i][type + "Id"];
					arr.push('<option value="' + id + '">' + data[i].unitName + '</option>');
				}
				$('#department').html(arr.join(''));
			}
		},
		error: function(msg) {
			console.log(msg);
		}
	})
}
