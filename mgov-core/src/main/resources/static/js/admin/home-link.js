
/**
 * 刪除確認訊息
 * @param id
 */
function delConfirm(id) {
	$('#formDel [name="id"]').val(id);
	$('#confirmModal').modal('show');
}