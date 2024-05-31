var com = com || {};
com.tist = com.tist || {};
com.tist.BASE_URL = "";

com.tist.util = com.tist.util || {};

/**
 * Bootstrap 動態視窗
 * 
 * @author Franky
 */
com.tist.util.ModalDialog = {

    /** 資料來源 */
    source : null,

    /**
     * 建立Modal
     * 
     * @param String
     *            caption 視窗標題
     * @param String
     *            message 視窗訊息
     * @param Function
     *            callback 按下確定鈕的callback
     */
    create : function(caption, message, callback) {
        callback = callback || function() {};
        var createElement = function(tagName, className) {
            var node = document.createElement(tagName);
            if (className) {
                $(node).addClass(className);
            }
            return node;
        };

        var modal = createElement("div", "modal fade-scale");
        var dialog = createElement("div", "modal-dialog");
        $(dialog).appendTo(modal);

        var content = createElement("div", "modal-content");
        $(content).appendTo(dialog);

        var header = createElement("div", "modal-header");
        $(header).appendTo(content);
        var smallClose = createElement("button", "close");
        $(smallClose).attr({
            "type" : "button",
            "data-dismiss" : "modal",
            "aria-hidden" : "true"
        }).text("×").appendTo(header);
        var title = createElement("h4", "modal-title");
        $(title).text(caption).appendTo(header);

        var body = createElement("div", "modal-body");
        $(body).append(message).appendTo(content);

        var footer = createElement("div", "modal-footer");
        $(footer).appendTo(content);

        var okButton = createElement("button", "btn btn-raised btn-primary");
        $(okButton).attr({
            type : "button"
        }).text("確定").appendTo(footer);
        $(okButton).click(function() {
            $(modal).modal("hide");
            callback.apply(com.tist.util.ModalDialog.source);
        });

        var cancelButton = createElement("button", "btn btn-raised btn-default");
        $(cancelButton).attr({
            "type" : "button",
            "data-dismiss" : "modal"
        }).text("取消").appendTo(footer);

        return modal;
    },
    confirmDelete : function(callback) {
        var dialog = this.create("確認訊息", "確定要刪除嗎?", callback);
        $(dialog).modal("show");
    },
    ajaxError : function(error) {
        var message = error.exception.message + "<br />";
        $(error.exception.stackTrace).each(function() {
            message += this.className.substr(this.className.lastIndexOf(".") + 1) + "." + this.methodName;
            message += "(";
            if (this.nativeMethod) {
                message += "Native Method";
            } else {
                message += this.fileName + ":" + this.lineNumber;
            }
            message += ")<br />";
        });
        var dialog = this.create("執行錯誤", message);
        $(dialog).modal("show");
    }
};

Array.prototype.getUnique = function() {
    var u = {},
        a = [];
    for (var i = 0, l = this.length; i < l; ++i) {
        if (u.hasOwnProperty(this[i])) {
            continue;
        }
        a.push(this[i]);
        u[this[i]] = 1;
    }
    return a;
}

/**
 * 基本作業雜項設定
 * 
 * @author Franky
 */
com.tist.util.CrudHelper = {
    init : function() {
        this.initPagination();
        this.initDeleteRowHandler();
        this.initDeleteFileHandler();
        this.initSortableHandler();
        this.initValidator();
        this.initDatePicker();
        this.initAjaxErrorHandler();
        this.initMultiFileUpload();
        this.initNavTabs();
    },
    /** 設定跳頁 */
    initPagination : function() {
        $("ul.pagination a").click(function() {
            if ($(this).parent().hasClass("disabled")) {
                return;
            }
            var text = $(this).text();
            var current = parseInt($(":hidden[name=page]").val());
            var page = 0;
            if (text === "«") {
                page = current - 1;
            } else if (text === "»") {
                page = current + 1;
            } else {
                page = parseInt(text) - 1;
            }
            if (page >= 0 && page !== current) {
                $(":hidden[name=page]").val(page);
                $(":hidden[name=page]").parents("form").submit();
            }
        });
    },
    /** 設定單筆紀錄刪除 */
    initDeleteRowHandler : function() {
        $(".delete-item").click(function(event) {
            event.preventDefault();
            var button = this;
            com.tist.util.ModalDialog.confirmDelete(function() {
                var url = $(button).attr("formaction");
                $.getJSON(url, function(result) {
                    if (result) {
                        $(button).parent().parent().slideUp(200, function() {
                            $(this).remove();
                            var badge = $("ul.pagination span.badge");
                            badge.text(parseInt(badge.text()) - 1);
                        });
                    }
                });
            });
        });
    },
    /** 設定檔案刪除 */
    initDeleteFileHandler : function() {
        $(".delete-file").click(function(event) {
            event.preventDefault();
            $(this).parent().siblings(":hidden[name$='deleted']").val("true");
            $(this).parent().hide();
        });
    },
    /** 設定排序 */
    initSortableHandler : function() {
        $(":hidden[name^='sorts[']").each(function() {
            var direction = $(this).val();
            $(this).siblings("i").remove();
            $(this).parent().css("cursor", "pointer");
            if ("asc" === direction) {
                $(this).parent().append("<i class='fa fa-sort-asc' />");
            } else if ("desc" === direction) {
                $(this).parent().append("<i class='fa fa-sort-desc' />");
            } else {
                $(this).parent().append("<i class='fa fa-sort' />");
            }
        }).parent().click(function() {
            var hidden = $(this).find(":hidden[name^='sorts[']");
            var direction = hidden.val();
            if ("asc" === direction) {
                direction = "desc";
            } else {
                direction = "asc";
            }
            hidden.val(direction);
            $(this).parents("form").submit();
        });
    },
    initValidator : function() {
        $("form.tist-validate").validate({
            errorClass : "text-danger"
        });
    },
    initDatePicker : function() {
        $(".date-picker").datepicker({
            format : 'yyy/mm/dd',
            language : 'zh-TW'
        });
    },
    initAjaxErrorHandler : function() {
        $(document).ajaxError(function(event, jqxhr, settings, thrownError) {
            var result = JSON.parse(jqxhr.responseText);
            if (result.exception) {
                com.tist.util.ModalDialog.ajaxError(result);
            }
        });
    },
    initMultiFileUpload : function() {
        var moreFile = $(".tist-more-file");
        if (moreFile.size() > 0) {
            var renameFileInputs = function() {
                $("div.fileupload").each(function(index) {
                    $("input[name]", this).each(function() {
                        var name = $(this).attr("name");
                        var newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3");
                        $(this).attr({
                            name : newName
                        });
                    });
                });
            };
            var fileTemplate = moreFile.prev("div.fileupload").clone(true);
            var hiddens = fileTemplate.find("input[type=hidden]");
            if (hiddens.size() > 0) {
                hiddens.remove();
                fileTemplate.find(".img-responsive").parent().remove();
            } else {
                moreFile.prev("div.fileupload").remove();
            }
            moreFile.click(function() {
                var newFile = fileTemplate.clone(true);
                $(this).before(newFile);
                renameFileInputs();
            });
        }
    },
    initNavTabs : function() {
        var navTabsSwitch = function() {
            $(this).siblings("li").removeClass("active");
            $(this).addClass("active");
            var index = $(this).parent().find("li").index(this);
            $(".nav-content").hide().eq(index).show();
        };
        var tabs = $(".nav-tabs>li");
        if (tabs.size() > 0) {
            tabs.click(navTabsSwitch);
            navTabsSwitch.apply(tabs.filter(".active")[0]);
        }
    }
};

/**
 * 地址欄位處理
 * 
 * @author Franky
 */
com.tist.util.AddressHelper = function(configs) {
    var instance = this;
    var cache = {};
    var defaultConfigs = {
        city : {
            target : ".tist-city-combo",
            tip : "請選擇縣市",
            next : ".tist-town-combo",
            search : "parentId"
        },
        town : {
            target : ".tist-town-combo",
            tip : "請選擇鄉鎮",
            next : ".tist-village-combo",
            search : "parentId"
        },
        village : {
            target : ".tist-village-combo",
            tip : "請選擇村里",
            search : "parentId"
        }
    };
    this.configs = $.extend(defaultConfigs, configs);
    this.action = "/admin/country-code/query";

    this.init = function() {
        var configs = this.configs;
        $([ "city", "town", "village" ]).each(function() {
            if (configs[this]) {
                instance.initAddressCombos(configs[this]);
            }
        });

        if (configs["city"]) {
            $(configs["city"].target).each(function() {
                var combo = this;
                $(document).queue("query", function() {
                    combo._helper.queryData.call(combo, null, function() {
                        $(document).dequeue("query");
                    });
                });
            });
            $(document).dequeue("query");
        }
    };

    this.queryData = function(element, callback) {
        var combo = this;
        var opts = combo.options;
        var config = this._config;
        opts.length = 1;
        var data = {};
        var code = "";
        if (null != element && typeof element !== "undefined") {
            if (element.value === "") {
                if (typeof combo._config.next !== "undefined") {
                    combo._helper.triggerNext.call(combo);
                }
                return;
            }
            data[config.search] = element.value;
            code = element.value;
        }

        var renderOptions = function(result) {
            $(result).each(function() {
                opts.add(new Option(this.name, this.id));
                if (this.id === combo._default) {
                    opts[opts.length - 1].selected = true;
                }
            });

            if (typeof combo._config.next !== "undefined") {
                combo._helper.triggerNext.call(combo);
            }
            if (callback) {
                callback.call(combo);
            }
        };
        if (cache[code]) {
            renderOptions(cache[code]);
        } else {
            $.post(com.tist.BASE_URL + instance.action, data, function(result) {
                cache[code] = result;
                renderOptions(cache[code]);
            }, "json");
        }
    };

    this.triggerNext = function() {
        if (typeof this._config.next === "undefined") {
            return;
        }
        var source = this;
        var nextCombo = $(this).parent().parent().find(this._config.next);
        if (nextCombo.length > 0) {
            nextCombo.each(function() {
                var combo = this;
                combo._helper.queryData.call(combo, source);
            });
        }
    };

    this.initAddressCombos = function(config) {
        var combos = $(config.target);
        combos.each(function() {
            this._config = config;
            this._helper = instance;
            var opts = this.options;
            if (opts.length > 0) {
                this._default = opts[0].value;
            }
            opts.length = 0;
            opts.add(new Option(config.tip, ""));
        });

        if (typeof config.next !== "undefined") {
            combos.change(function() {
                this._helper.triggerNext.call(this, this);
            });
        }
    };
};

/**
 * 單位與人員二階下拉選單
 * 
 * @author Franky
 */
com.tist.util.PublicServantHelper = function() {
    var instance = this;
    var departments;
    var cache = {
        "" : []
    };
    var departmentAction = "/admin/public-servant/departments";
    var employeeAction = "/admin/public-servant/employee";

    var renderOptions = function(combo, data, tip) {
        var opts = combo.options;
        opts.length = 0;
        opts.add(new Option(tip, ""));
        $(data).each(function(i, depart) {
            opts.add(new Option(depart.name, depart.id));
            if (combo._default == depart.id) {
                opts.selectedIndex = opts.length - 1;
            }
        });
        if(opts.selectedIndex > 0){
            $(combo).change();
        }

    };

    this.init = function() {
        var departCombos = $(".tist-department-combo");
        var employeeCombos = $(".tist-employee-combo");
        if (employeeCombos.size() > 0) {
            employeeCombos.each(function(i, element) {
                element._default = $(element).val();
            })
        }
        if (departCombos.size() > 0) {
            departCombos.change(function(evt) {
                var employeeCombo = $(this).parent().parent().find(".tist-employee-combo");
                var departmentId = $(this).val();
                if (cache[departmentId]) {
                    renderOptions(employeeCombo[0], cache[departmentId], "請選擇人員");
                } else {
                    var url = com.tist.BASE_URL + employeeAction;
                    $.post(url, {departmentId:departmentId}, function(data) {
                        cache[departmentId] = data;
                        renderOptions(employeeCombo[0], cache[departmentId], "請選擇人員");
                    });
                }
            });

            var url = com.tist.BASE_URL + departmentAction;
            $.getJSON(url, function(data) {
                departments = data;
                departCombos.each(function(i, element) {
                    element._default = $(element).val();
                    renderOptions(element, departments, "請選擇單位");
                });
            });
        }


    };

};

$(function() {
    jQuery.ajaxSettings.traditional = true;
    com.tist.util.CrudHelper.init();

    var addressHelper = new com.tist.util.AddressHelper();
    addressHelper.init();
    
    var publicServantHelper = new com.tist.util.PublicServantHelper();
    publicServantHelper.init();
});