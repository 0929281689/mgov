var departIds = [ "" ];
$(function() {
    var MAX_LEVEL = 5;
    var url = com.tist.BASE_URL + "/admin/department/query";
    var currentIdx = 0;

    var departComboChange = function() {
        var departId = $(this).val();
        $(":hidden[name='department.id']").val(departId);
        $(this).nextAll("select").remove();
        if (departId !== "") {
            createDepartComboById(departId);
        }
    };

    var createDepartComboById = function(parentId, defaultId, callback) {
        $.post(url, {
            parentId : parentId
        }, function(result) {
            if ($("select", "#departContainer").size() >= MAX_LEVEL - 1) {
                return;
            }

            var select = document.createElement("select");
            var opts = select.options;
            opts.length = 0;
            opts.add(new Option("請選擇...", ""));
            for ( var idx in result) {
                var item = result[idx];
                var opt = new Option(item.name, item.id);
                opt.selected = (item.id === defaultId);
                opts.add(opt);
            }
            if (opts.length > 1) {
                $(select).addClass("form-control").css("width", "auto")
                        .appendTo("#departContainer");
                $(select).change(departComboChange);
                if (callback) {
                    callback.apply();
                }
            }
        }, "json");
    };
    var createDepartComboRecursive = function() {
        if (currentIdx >= departIds.length) {
            return;
        }

        var departId = (departIds[currentIdx - 1]) ? departIds[currentIdx - 1]
                : "";
        var defaultId = departIds[currentIdx];
        createDepartComboById(departId, defaultId, function() {
            currentIdx++;
            createDepartComboRecursive();
        });

    };
    createDepartComboRecursive();

});

var rolesJson = [];
$(function() {
    rolesJson.unshift({"id":"root","parent":"#","icon":"fa fa-home","state":{"opened":true}});
    $("#roleTree").jstree({
        "core" : {
            "animation" : 0,
            "check_callback" : true,
            "themes" : {
                "stripes" : false,
                "variant" : "large"
            },
            "data":rolesJson
        },
        "plugins" : [ "checkbox", "wholerow" ]
    });
    
    $("form.tist-validate").submit(function(){
        var form = this;
        var ids = $("#roleTree").jstree("get_selected");
        var idx = -1;
        $(ids).each(function(index){
            idx++;
            var hidden = document.createElement("input");
            var name = "roleIds["+idx+"]";
            $(hidden).attr({"type":"hidden","name":name}).val(this).appendTo(form);
        });
    });
    
});