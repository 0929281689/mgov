<#ftl output_format="HTML" />
<script>
var templateTopic;
var templateOption;

function checkDeleteButtons() {
    var deleteTopicButtons = $(".delete-topic:visible");
    var deleteOptionButtons = $(".delete-option:visible");
    deleteTopicButtons.prop("disabled", deleteTopicButtons.size() == 1);
    deleteOptionButtons.prop("disabled", deleteOptionButtons.size() == 1);
}

function deleteTopicHandler() {
    var id = $(this).siblings(":hidden[name$='.id']").val();
    if (id != "") {
        $(this).siblings(":hidden[name$='.deleted']").val("true");
        $(this).parents("table").eq(0).hide();
    } else {
        $(this).parents("table").eq(0).remove();
        renameInputs();
    }
    checkDeleteButtons();
}

function deleteOptionHandler() {
    var id = $(this).siblings(":hidden[name$='.id']").val();
    if (id != "") {
        $(this).siblings(":hidden[name$='.deleted']").val("true");
        $(this).parent().parent().hide();
    } else {
        $(this).parent().parent().remove();
        renameInputs();
    }
    checkDeleteButtons();
}

function addOptionHandler() {
    var newNode = templateOption.clone(true);
    $(this).parent().parent().siblings("table").append(newNode);
    newNode.find(".delete-option").click(deleteOptionHandler);
    newNode.find(":hidden[name$='.id']").val("");
    renameInputs();
    newNode.find("input[name$='.label']").rules("add", {
        "required": true
    });
    newNode.find("input[name$='.score']").rules("add", {
        "required": true
    });
    checkDeleteButtons();
}

function initHandler(table) {
    $(".delete-topic", table).click(deleteTopicHandler);
    $(".delete-option", table).click(deleteOptionHandler);
    $(".add-option", table).click(addOptionHandler);
    $("input[name$='.title']", table).rules("add", {
        "required": true
    });
    $("input[name$='.label']", table).rules("add", {
        "required": true
    });
    $("input[name$='.score']", table).rules("add", {
        "required": true
    });
}

function renameInputs() {
    $(".add-topic").siblings("table").each(function(index) {
        $("input[name],select", this).each(function() {
            var name = $(this).attr("name");
            var newName = name.replace(/(topics)(\[\d+\])(.+)/, "$1[" + index + "]$3");
            $(this).attr({
                id: newName,
                name: newName
            });
        });

        $(".option-table tr:gt(0)", this).each(function(subIndex) {
            $("input[name]", this).each(function() {
                var name = $(this).attr("name");
                var newName = name.replace(/(.+)(options)(\[\d+\])(.+)/, "$1$2[" + subIndex + "]$4");
                $(this).attr({
                    id: newName,
                    name: newName
                });
            });
        });
    });
}

$(function() {

    var addTopicButton = $(".add-topic");
    var table = addTopicButton.siblings("table:eq(0)");
    templateTopic = table.clone(true);
    templateOption = templateTopic.find(".delete-option").parent().parent().clone(true);
    addTopicButton.siblings("table").each(function() {
        initHandler(this);
    });
    addTopicButton.click(function() {
        var newNode = templateTopic.clone(true);
        $(this).parent().append(newNode);
        newNode.find(":hidden[name$='.id']").val("");
        initHandler(newNode);
        renameInputs();
        checkDeleteButtons();
    });

    checkDeleteButtons();
});
</script>
<input type="button" value="新增題目" class="btn btn-primary add-topic">
<#list main.topics as topic>
    <table class="table table-striped table-bordered table-hover">
        <tr>
            <td rowspan="2">
                <input type="button" value="刪除" class="btn btn-danger delete-topic" />
                <@spring.formHiddenInput path="main.topics[${topic_index}].id" />
                <@spring.formHiddenInput path="main.topics[${topic_index}].deleted" />
            </td>
            <td>問題</td>
            <td>
                <@tist.text path="main.topics[${topic_index}].title" />
            </td>
        </tr>
        <tr>
            <td>回答</td>
            <td>
                <div class="form-group">
                    <div class="col-md-2">
                        <input type="button" value="新增選項" class="btn btn-primary add-option" />
                    </div>
                    <div class="col-md-2">
                        <@tist.singleSelect path="main.topics[${topic_index}].type" options={ "0": "複選", "1": "單選", "2": "下拉"} />
                    </div>
                    <div class="col-md-8">
                        <@tist.checkboxs path="main.topics[${topic_index}].enableMemo" options={ "true": "允許輸入其他說明"} />
                    </div>
                </div>
                <table class="table option-table">
                    <tr>
                        <th>選項</th>
                        <th>分數</th>
                        <th>操作</th>
                    </tr>
                    <#list topic.options as option>
                        <tr>
                            <td>
                                <@tist.text path="main.topics[${topic_index}].options[${option_index}].label" />
                            </td>
                            <td>
                                <@tist.text path="main.topics[${topic_index}].options[${option_index}].score" />
                            </td>
                            <td>
                                <@spring.formHiddenInput path="main.topics[${topic_index}].options[${option_index}].id" />
                                <@spring.formHiddenInput path="main.topics[${topic_index}].options[${option_index}].deleted" />
                                <input type="button" value="刪除" class="btn btn-danger delete-option" />
                            </td>
                        </tr>
                    </#list>
                </table>
            </td>
        </tr>
    </table>
</#list>
