var rulesJson = [];
$(function() {
    rulesJson.unshift({"id":"root","parent":"#","icon":"fa fa-home","state":{"opened":true}});
    $("#ruleTree").jstree({
        "core" : {
            "animation" : 0,
            "check_callback" : true,
            "themes" : {
                "stripes" : false,
                "variant" : "large"
            },
        "data":rulesJson
        },
        "plugins" : [ "wholerow", "checkbox" ],
    });
    
    $("#updateRule").click(function(){
        var form = $(this).parents("form");
        var ids = $("#ruleTree").jstree("get_selected").getUnique();
        var map = {};
        $("#ruleTree").find(".jstree-undetermined").each(function (i, element) {
            var id = $(element).closest(".jstree-node").attr("id");
            if(id == "root"){
            	return;
            }
            map[id] = [];
        });
        $(ids).each(function(){
        	
            if("root" === this){
                return;
            }
            var tmps = this.split("_");
            var id = this;
            var action = "";
            if(tmps.length === 2){
                id = tmps[0];
                action = tmps[1];
            }
            if(typeof map[id] === "undefined"){
                map[id] = [];
            }
            if(action !== ""){
                map[id].push(action);
            }
        });
        
        var appendToForm = function(value,form){
            var hidden = document.createElement("input");
            var name = "programActions";
            $(hidden).attr({"type":"hidden","name":name}).val(value).appendTo(form);
        };
        for(var id in map){
            if(map[id].length === 0){
                appendToForm(id,form);
            }else{
                for(var idx = 0 ; idx < map[id].length ; idx++){
                    appendToForm(id+"_"+map[id][idx],form);
                }
            }
        }
        
        form.submit();
    });
    
});