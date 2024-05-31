
function showDeleteModal(id) {
	$('#formDel [name="id"]').val(id);
	$('#confirmModal').modal('show');
}