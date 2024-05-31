var server_path = com.tist.BASE_URL + "/admin/sys-config/";

/**
 * 顯示modal資料
 * @param id
 */
function showModal(id) {
	$.ajax({
		url: com.tist.BASE_URL + '/admin/sys-config/getOne',
		data: {
			id: id
		},
		dataType: 'json',
		type: 'post',
		success: function(data) {
			$('#form2').attr("action", server_path + "update");
			$('#form2 [name="id"]').val(data.id);
			
			$('#form2 [name="no"]').val(data.no);
			if (data.parent) {
				$('#form2 [name="parent.id"]').val(data.parent.id);
			} else {
				$('#form2 [name="parent.id"]').val("");
			}
			$('#form2 [name="name"]').val(data.name);
			if (data.disabled === true) {
				$('#form2 [name="disabled"]:eq(0)').attr("checked", "checked");
			} else {
				$('#form2 [name="disabled"]:eq(1)').attr("checked", "checked");
			}
			$('#form2 [name="sort"]').val(data.sort);
			$('#form2 [name="note"]').val(data.note);

			$('#myModalLabel').html("修改資料");
			$('#submit_btn').html("修改")
			$('#myModal').modal('show');
		},
		error: function() {
			console.log("get data error");
		}
	})
}

/**
 * 顯示下層modal資料
 */
function showLowerModal(parentId) {
	// 先清空舊有的值
	$('#form2 input[type="text"], #form2 textarea').val("");
	
	$('#form2').attr("action", server_path + "add");
	$('#form2 [name="id"]').val("");
	$('#form2 [name="parent.id"]').val(parentId);

	$('#myModalLabel').html("新增資料");
	$('#submit_btn').html("新增");
	$('#myModal').modal('show');
}

/**
 * 執行刪除
 */
function doDel() {
	$('#form2').attr("action", server_path + "delete").submit();
}