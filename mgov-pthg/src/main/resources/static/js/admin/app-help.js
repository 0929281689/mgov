$(function() {

    $(".same-app-date").click(function() {
        var target = $(this).parents(".form-group").find(".date-picker>:text");
        var source = $(".date-picker>:text[name=appDate]");
        target.val(source.val());
    });

    var zapCity = $("select[name$='.zapCity.id']:eq(0)");
    var zapTown = $("select[name$='.zapTown.id']:eq(0)");
    var zapVill = $("select[name$='.zapVill.id']:eq(0)");
    var zapLin = $("input[name$='.zapLin']:eq(0)");
    var zapAddr = $("input[name$='.zapAddr']:eq(0)");

    var conCity = $("select[name$='.conCity.id']:eq(0)");
    var conTown = $("select[name$='.conTown.id']:eq(0)");
    var conVill = $("select[name$='.conVill.id']:eq(0)");
    var conLin = $("input[name$='.conLin']:eq(0)");
    var conAddr = $("input[name$='.conAddr']:eq(0)");

    var caseCity = $("select[name='caseCity.id']");
    var caseTown = $("select[name='caseTown.id']");

    zapCity.change(function() {
        caseCity.val($(this).val()).change();
    });
    zapTown.change(function() {
        caseTown.val($(this).val());
    });

    var syncFromAddress = function(address) {
        var city = $(this).parents(".form-group").find(".tist-city-combo");
        var town = $(this).parents(".form-group").find(".tist-town-combo");
        var vill = $(this).parents(".form-group").find(
            ".tist-village-combo");
        var lin = $(this).parents(".form-group").find(".tist-lin");
        var addr = $(this).parents(".form-group").find(".tist-addr");

        if (city.size() > 0 && address.city.size() > 0) {
            city.val(address.city.val());
        }
        if (town.size() > 0 && address.town.size() > 0) {
            town.empty().append(address.town.children().clone(true)).val(
                address.town.val());
        }
        if (vill.size() > 0 && address.vill.size() > 0) {
            vill.empty().append(address.vill.children().clone(true)).val(
                address.vill.val());
        }
        lin.val(address.lin.val());
        addr.val(address.addr.val());
    };

    var syncTextFromAddress = function(address) {
        var cityName = address.city.find("option:selected").text();
        var townName = address.town.find("option:selected").text();
        var villName = address.vill.find("option:selected").text();
        var road = cityName + townName + villName + address.addr.val();
        $(this).parent().siblings(":text").val(road);
    };

    $(".same-zap").siblings(":checkbox").change(function() {
        if (!this.checked) {
            return;
        }
        syncFromAddress.call(this, {
            city : zapCity,
            town : zapTown,
            vill : zapVill,
            lin : zapLin,
            addr : zapAddr
        });
    });

    $(".same-con").siblings(":checkbox").change(function() {
        if (!this.checked) {
            return;
        }
        syncFromAddress.call(this, {
            city : conCity,
            town : conTown,
            vill : conVill,
            lin : conLin,
            addr : conAddr
        });
    });

    $("input[name$='.personId']").blur(function() {
        var id = $(this).val();
        if (id.length < 10) {
            return;
        }
        var genderName = $(this).attr("name").replace("personId", "gender");
        var genderNo = id.charAt(1);
        if ("2" == genderNo) {
            $(":radio[name='" + genderName + "'][value=女]").prop("checked", true);
        } else {
            $(":radio[name='" + genderName + "'][value=男]").prop("checked", true);
        }
    });

    $(".same-zap-text").prev(":checkbox").change(function() {
        syncTextFromAddress.call(this, {
            city : zapCity,
            town : zapTown,
            vill : zapVill,
            lin : zapLin,
            addr : zapAddr
        });
    });

    $(".same-con-text").prev(":checkbox").change(function() {
        syncTextFromAddress.call(this, {
            city : conCity,
            town : conTown,
            vill : conVill,
            lin : conLin,
            addr : conAddr
        });
    });
});