

/**
 * 刪除確認訊息
 * @param id
 */
function delConfirm(id) {
	$('#formDel [name="id"]').val(id);
	$('#confirmModal').modal('show');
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
			console.log(msg);
		}
	})
	
}

/**
 * 刪除檔案modal
 * @param id
 */
function deleteFileModal() {
	$('#deleteFileForm input[name="attachs[0].id"]')
		.val( $('#fileForm input[name="attachs[0].id"]').val() );
	$('#deleteFileModal').modal('show');
}

/**
 * 改變活動部門種類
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
 * 新增更多email
 * @param element
 */
function addMoreEmail(element) {
	var html = '<div class="form-group">' + 
					'<div class="col-sm-9">' +
						'<input type="text" name="emails" class="form-control" />' +
					'</div>' +
					'<div class="col-sm-2">' +
						'<button type="button" class="btn btn-default" onclick="removeEmail(this)">移除</button>' +
					'</div>' +
				'</div>';
	$(element).before(html);
}

/**
 * 增加更多url
 * @param element
 */
function addMoreUrl(element) {
	var html = '<div class="form-group">' + 
					'<div class="col-sm-9">' +
						'<input type="text" name="apiUrls" class="form-control" />' +
					'</div>' +
					'<div class="col-sm-2">' +
						'<button type="button" class="btn btn-default" onclick="removeEmail(this)">移除</button>' +
					'</div>' +
				'</div>';
	$(element).before(html);
}

/**
 * 移除E-mail
 * @param element
 */
function removeEmail(element) {
	$(element).parent().parent().remove();
}

/**
 * 儲存欄位
 */
function saveColumn() {
	var modal_action = $('#moreColumnModal [name="modal.action"]').val(); // 執行動作
	var field_title = $('#field_title').val().trim(); // 問題
	var field_type = $('[name="field.type"]:checked').val(); // 種類
	var required = $('#field_required').is(':checked'); // 必填
	
	// 驗證輸入
	if (field_title == "") {
		$('#field_title').after('<label class="text-danger field_column_error">必須填寫</label>');
		return;
	}
	if (typeof field_type === 'undefined') {
		$('[name="field.type"]').eq(0)
			.after('<label class="text-danger field_column_error">必須選擇</label>');
		return;
	}

	var options = [], 
		optionCount = $('#moreColumnModal .trAddedOption').length - 1;
	if (modal_action == 'add') {
		var field_len = $('#moreColumnModal .fields').length; // 欄位數量
		// 增加hidden欄位
		$('#moreColumnModal [name="fieldOption.title"]').each(function(i) {
			var optionVal = $(this).val().trim(),
				optionEnable = $('[name="fieldOption.enableTextInput"]').eq(i).is(':checked');
			if (optionVal != "") {
				options.push('<div class="fields_options">');
				options.push('<input type="hidden" name="fields[' + field_len + '].options[' + optionCount + '].title" value="' + optionVal + '" />');
				options.push('<input type="hidden" name="fields[' + field_len + '].options[' + optionCount + '].enableTextInput" value="' + optionEnable + '" />');
				options.push('</div>');
				optionCount += 1;
			}
		})
		$('#moreColumnModal').append(
				'<div class="fields">' +
					'<input type="hidden" name="fields.index" value="' + field_len + '" />' +
					'<input type="hidden" name="fields[' + field_len + '].title" value="' + field_title + '" />' +
					'<input type="hidden" name="fields[' + field_len + '].type" value="' + field_type + '" />' +
					'<input type="hidden" name="fields[' + field_len + '].required" value="' + required + '" />' +
					'<input type="hidden" name="fields[' + field_len + '].deleted" value="false" />' +
					options.join('') +
				'</div>'
				);
	} else {
		var modal_index = $('#moreColumnModal [name="modal.index"]').val();
		
		$('#moreColumnModal [name="fields[' + modal_index + '].title"]').val(field_title);
		$('#moreColumnModal [name="fields[' + modal_index + '].type"]').val(field_type);
		$('#moreColumnModal [name="fields[' + modal_index + '].required"]').val(required);

		var optionFlag = true;
		$('#moreColumnModal .trAddedOption').each(function(j) {
			if (!optionFlag) {
				return;
			}
			
			var option_index = $(this).find('[name="fieldOption.index"]').val();
			var title = $(this).find('[name="fieldOption.title"]').val().trim();
			var enableTextInput = $(this).find('[name="fieldOption.enableTextInput"]').is(":checked");
			// 驗證輸入
			if (title == "") {
				$(this).find('[name="fieldOption.title"]')
					.after('<label class="text-danger field_column_error">必須填寫</label>');
				optionFlag = false;
				return;
			}
				
			if (option_index >= 0) {
				$('#moreColumnModal [name="fields[' + modal_index + '].options[' + option_index + '].title"]').val(title);
				$('#moreColumnModal [name="fields[' + modal_index + '].options[' + option_index + '].enableTextInput"]').val(enableTextInput);
			} else {
				options.push('<div class="fields_options">');
				options.push('<input type="hidden" name="fields[' + modal_index + '].options[' + optionCount + '].title" value="' + title + '" />');
				options.push('<input type="hidden" name="fields[' + modal_index + '].options[' + optionCount + '].enableTextInput" value="' + enableTextInput + '" />');
				options.push('</div>');
				optionCount += 1;
			}
		})
		// 顯示錯誤訊息
		if (!optionFlag) {
			return;
		}
		$('#moreColumnModal .fields').eq(modal_index).append( options.join('') );
	}
	$('#moreColumnModal').modal('hide');

	showAddedColumn();
}

/**
 * 增加更多選項
 * @param obj
 */
function addMoreOption(obj) {
	var title = "", checked = "", index = -1;
	if (typeof obj === 'object') {
		index = obj.index;
		title = obj.title;
		if (obj.enableTextInput === 'true') {
			checked = 'checked="checked"';
		}
	}
	
	var html = '<tr class="trAddedOption">' +
					'<td><label>選項</label></td>' +
					'<td>' +
						'<input type="hidden" name="fieldOption.index" value="' + index + '" />' +
						'<div class="row">' +
							'<div class="col-sm-5">' +
								'<input type="text" class="form-control" name="fieldOption.title" value="' + title + '" />' +
							'</div>' +
							'<div class="col-sm-4">' +
								'<label>啟用文字輸入<input type="checkbox" name="fieldOption.enableTextInput" ' + checked + ' /></label>' +
							'</div>' +
						'</div>' +
					'</td>' +
				'</tr>';
	$('#trMoreOption').after(html);
}

/**
 * 移除欄位
 * @param element
 */
function removeColumn(index) {
	// 有找到id代表是已經存在的資料但是要刪除，所以註記deleted = true
	if ( $('#moreColumnModal').find('[name="fields[' + index + '].id"]').length > 0 ) {
		$('#moreColumnModal')
			.find('[name="fields[' + index + '].deleted"]')
			.val("true");
	} else { // 否則就是把元素直接移除
		$('#moreColumnModal .fields').eq(index).remove();
		
		// 刪除元素會使得index可能有誤，因此以下重新排序field的名稱
		$('#moreColumnModal .fields').each(function(i) {
			// 先找出原本的索引是多少
			var index = $(this).find('[name="fields.index"]').val();
			if (i === index) {
				return;
			}
			// 找出fields[index]開頭的name
			$(this).find('[name^="fields[' + index + ']"]').each(function() {
				// 取代原本的name屬性fields[index]為fields[i]
				var result = $(this).attr("name")
					.replace('fields[' + index + ']', 'fields[' + i + ']');
				$(this).attr("name", result);
			})
			// 記得改index值
			$(this).find('[name="fields.index"]').val(i);
		})
	}
	
	showAddedColumn();
}

/**
 * 顯示已增加的欄位
 */
function showAddedColumn() {
	var table = [];
	
	// 先移除畫面上已增加的欄位
	$('.trAddedColumn').remove();
	
	$('#moreColumnModal .fields').each(function(i) {
		if ($('[name="fields[' + i + '].deleted"]').val() === 'true') {
			return;
		}
		var field_title = $('[name="fields[' + i + '].title"]').val();
		var field_type = $('[name="fields[' + i + '].type"]').val();
		var required = $('[name="fields[' + i + '].required"]').val();
		var html = '<tr class="trAddedColumn">' +
						'<td>' + field_title + '</td>' +
						'<td>' + field_type + '</td>' +
						'<td>' + (required === 'true' ? '是' : '否') + '</td>' +
						'<td>' +
							'<button type="button" class="btn btn-primary" onclick="showMoreColumnModal(' + i + ')">修改</button>' +
							'<button type="button" class="btn btn-danger" onclick="removeColumn(' + i + ')">刪除</button>' +
						'</td>' +
					'</tr>';
		table.push(html);
	})
	$('#trColumn').after(table.join(''));
}

/**
 * 顯示更多欄位modal
 * @param index
 */
function showMoreColumnModal(index) {
	// 先移除更多選項
	$('.trAddedOption').remove();
	// 移除錯誤文字
	$('.field_column_error').remove();

	if (typeof index != 'undefined') {
		var $obj = $('.fields').eq(index);
		// 顯示主欄位
		$('#field_title').val( $obj.find('[name="fields[' + index+ '].title"]').val() );
		var type = $obj.find('[name="fields[' + index+ '].type"]').val();
		if (type == '單選') {
			$('#moreColumnModal [name="field.type"]')[0].checked = true;
		} else if (type == '複選') {
			$('#moreColumnModal [name="field.type"]')[1].checked = true;
		} else {
			$('#moreColumnModal [name="field.type"]')[2].checked = true;
		}
		
		if ( $obj.find('[name="fields[' + index + '].required"]').val() === 'true' ) {
			$('#field_required').attr("checked", "checked");
		} else {
			$('#field_required').removeAttr("checked");
		}
		// 顯示選項
		$obj.find('.fields_options').each(function(j) {
			// 找到結尾的關鍵字
			addMoreOption({
				index: j,
				title: $(this).find('[name$="title"]').val(),
				enableTextInput: $(this).find('[name$="enableTextInput"]').val()
			});
		})

		$('#moreColumnModal').find('[name="modal.action"]').val("update");
		$('#moreColumnModal').find('[name="modal.index"]').val(index);
	} else {
		$('#moreColumnModal').find('[name="modal.action"]').val("add");
		$('#moreColumnModal').find('[name="modal.index"]').val(-1);

		$('#field_title').val("");
	}
	
	$('#moreColumnModal').modal('show');
}
