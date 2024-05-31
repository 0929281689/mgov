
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
			$('#attach_name').html(data.name);
			$('#attach_sort').html(data.sort);
			$('#attach_disabled').html(data.disabledDescription);
			$('#fileDownload').attr("href", com.tist.BASE_URL + "/admin/attach/" + data.id);
			$('#fileModal').modal("show");
		}
	})
}
