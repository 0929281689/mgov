

/**
 * 刪除確認訊息
 * @param id
 */
function delConfirm(id) {
	$('#formDel input[name="id"]').val(id);
	$('#confirmModal').modal('show');
}

/**
 * 取得鄉鎮資料
 */
function findTowns() {
	$.ajax({
		url: com.tist.BASE_URL + '/admin/country-code/findByParentId',
		data: {
			"parent.id": $('#city').val()
		},
		dataType: 'json',
		type: 'post',
		success: function(data) {
			var html = [];
			html.push('<option value="">請選擇鄉鎮</option>');
			for(var i in data) {
				html.push('<option value="' + data[i].id + '">' + data[i].name + '</option>');
			}
			$('#town').html(html.join(''));
		},
		error: function(msg) {
			alert("get data error");
		}
	})
}