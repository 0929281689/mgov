var rolesJson = [];
$(function() {
    var GET_URL = com.tist.BASE_URL + "/admin/role/get";
    var SAVE_URL = com.tist.BASE_URL + "/admin/role/add";
    var UPDATE_URL = com.tist.BASE_URL + "/admin/role/update";
    var DELETE_URL = com.tist.BASE_URL + "/admin/role/delete";
    var RENAME_URL = com.tist.BASE_URL + "/admin/role/rename";
    var MOVE_URL = com.tist.BASE_URL + "/admin/role/move";
    var RULE_URL = com.tist.BASE_URL + "/admin/role/rule";
    var MAX_DEPTH = 6;
    var REGEXP_JT_ID = /^j\d+_\d+$/;
    
    var currentData;
    
    var bindModal = function(role){
        $(":hidden[name=id]").val(role.id);
        $(":hidden[name=sort]").val(role.sort);
        $(":text[name=no]").val(role.no);
        $(":text[name=name]").val(role.name);
    };
    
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
        "types" : {
            "#" : {
                "max_children" : 1,
                "max_depth" : MAX_DEPTH,
                "valid_children" : [ "menu" ]
            },
            "menu" : {
                "icon" : "glyphicon glyphicon-file",
                "valid_children" : [ "item" ]
            },
            "item" : {
                "icon" : "glyphicon glyphicon-file"
            }
        },
        "plugins" : [ "contextmenu","dnd", "types", "wholerow" ],
        "contextmenu":{
            "items":{
                "create" : {
                    "separator_before"  : false,
                    "separator_after"   : true,
                    "_disabled"         : function(data){
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        return obj.parents.length >= MAX_DEPTH;
                    },
                    "label"             : "新增",
                    "icon"              : "fa fa-plus-square",
                    "action"            : function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        inst.create_node(obj, {"icon":"fa fa-user"}, "last", function (new_node) {
                            setTimeout(function () { inst.edit(new_node); },0);
                        });
                    }
                },
                "rename" : {
                    "separator_before"  : false,
                    "separator_after"   : false,
                    "_disabled"         : function(data){
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    }, 
                    "label"             : "更名",
                    "icon"              : "fa fa-pencil", 
                    "action"            : function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        inst.edit(obj);
                    }
                },
                "remove" : {
                    "separator_before"  : false,
                    "icon"              : "fa fa-remove",
                    "separator_after"   : false,
                    "_disabled"         : function(data){
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    }, 
                    "label"             : "刪除",
                    "action"            : function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        com.tist.util.ModalDialog.confirmDelete(function(){
                            $.getJSON(DELETE_URL+"/"+obj.id,{},function(result){
                                if(result){
                                    if(inst.is_selected(obj)) {
                                        inst.delete_node(inst.get_selected());
                                    }
                                    else {
                                        inst.delete_node(obj);
                                    }
                                }
                            });
                        });
                    }
                },
                "editDetail" : {
                    "separator_before"  : false,
                    "separator_after"   : false,
                    "_disabled"         : function(data){
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    }, 
                    "label"             : "編輯",
                    "icon"              : "fa fa-pencil", 
                    "action"            : function (data) {
                        currentData = data;
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        var id = $(obj).attr("id");
                        if(!REGEXP_JT_ID.test(id)){
                            $.getJSON(GET_URL+"/"+id,{},function(result){
                                bindModal(result);
                                $("#roleModal").modal("show");
                            });
                        }else{
                            $("#roleModal").modal("show");
                        }
                    }
                },
                "program" : {
                    "separator_before"  : false,
                    "separator_after"   : false,
                    "_disabled"         : function(data){
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    }, 
                    "label"             : "選單",
                    "icon"              : "fa fa-bars", 
                    "action"            : function (data) {
                        currentData = data;
                        var inst = $.jstree.reference(data.reference),
                        obj = inst.get_node(data.reference);
                        var id = $(obj).attr("id");
                        location.href = RULE_URL + "/" + id;
                    }
                }
                
            }
            
        }
    }).on("rename_node.jstree",function(e,data){
        if(data.text !== "" && data.text !== data.old){
            var id = data.node.id;
            var name = data.text;
            $.post(RENAME_URL,{
                "id":id,
                "name":name
            },function(){
            },"json");
        }
    }).on("move_node.jstree",function(e,data){
        var id = data.node.id;
        var parentId = (!REGEXP_JT_ID.test(data.parent))?data.parent:null;
        var sort = data.position;
        $.post(MOVE_URL,{
            "id":id,
            "parentId":parentId,
            "sort":sort
        },function(){
        },"json");
        
    }).on("create_node.jstree",function(e,data){
        var parentId = (!REGEXP_JT_ID.test(data.parent))?data.parent:null;
        var sort = data.position;
        var name = data.node.text;
        var icon = data.node.icon.replace("fa fa-","");
        var no = "role" + Math.floor(Math.random() * 10000);
        $.post(SAVE_URL,{
            "parent.id":parentId,
            "no":no,
            "name":name,
            "icon":icon,
            "sort":sort
        },function(result){
            if(result.id){
                data.instance.set_id(data.node,result.id);
            }
        },"json");
        
    });
    
    $("#updateRole").click(function(){
        $("#roleModal").modal("hide");
        var inst = $.jstree.reference(currentData.reference),
        obj = inst.get_node(currentData.reference);
        var parent = inst.get_node(obj.parent);
        var id = (!REGEXP_JT_ID.test(obj.id))?obj.id:null;
        var parentId = (!REGEXP_JT_ID.test(obj.parent))?obj.parent:null;
        var sort = $.inArray(obj.id,parent.children);
        var no = $(":text[name=no]").val();
        var name = $(":text[name=name]").val();

        $.post(UPDATE_URL,{
            "id":id,
            "parent.id":parentId,
            "no":no,
            "name":name,
            "sort":sort
        },function(result){
            if(result.id){
                inst.set_id(obj,result.id);
                inst.set_text(obj,name);
            }
            
        },"json");
    });
    
});