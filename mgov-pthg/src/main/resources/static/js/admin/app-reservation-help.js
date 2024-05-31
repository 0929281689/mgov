$(function() {

    $(".same-app-date").click(function() {
        var target = $(this).parents(".form-group").find(".date-picker>:text");
        var source = $(".date-picker>:text[name=appDate]");
        target.val(source.val());
    });

    var zapCity = $("select[name='zapCity.id']");
    var zapTown = $("select[name='zapTown.id']");
    var zapVillage = $("select[name='zapVillage.id']");
    var zapAddr = $("input[name='zapRoad']");

    $(".same-zap").siblings(":checkbox").change(
        function() {
            if (!this.checked) {
                return;
            }

            var city = $(this).parents(".form-group").find(".tist-city-combo");
            var town = $(this).parents(".form-group").find(".tist-town-combo");
            var Vill = $(this).parents(".form-group").find(
                ".tist-village-combo");
            var addr = $(this).parents(".form-group").find(":text");

            if (city.size() > 0 && zapCity.size() > 0) {
                city.val(zapCity.val());
            }
            if (town.size() > 0 && zapTown.size() > 0) {
                town.empty().append(zapTown.children().clone(true)).val(
                    zapTown.val());
            }
            if (Vill.size() > 0 && zapVillage.size() > 0) {
                Vill.empty().append(zapVillage.children().clone(true)).val(
                    zapVillage.val());
            }
            addr.val(zapAddr.val());
        });
    $("#sendReservation").click(function() {
        if ($("#identity").prop('checked')) {

        } else {
            $('#sendReservation').popover('show');
        }
    });
    
    var identity = $("#identity");
    if(identity.size() > 0){
        var checkAgreePrivacyPolicy = function(){
            $("#sendReservation").prop("disabled",!identity.prop("checked"));
        };
        identity.change(checkAgreePrivacyPolicy);
        checkAgreePrivacyPolicy();
    }

});