$(function() {
	$(":submit[formaction]").click(function() {
		var action = $(this).attr("formaction");
		$(this).parents("form").attr("action",action);
	});
});