<#ftl output_format="HTML" />
<#-- Main Footer -->
<footer class="main-footer">
    <div class="pull-right hidden-xs">
        版本更新時間:105/08/31 09:42
    </div>
    <strong>Copyright &copy; 2016 <a href="http://www.pthg.gov.tw/planjdp/Default.aspx" title="屏東縣政府社會處(另開新視窗)" target="_blank">屏東縣政府社會處</a>.</strong> All rights reserved.
</footer>
<#-- Control Sidebar -->
<aside class="control-sidebar control-sidebar-dark">
    <#-- Create the tabs -->
    <ul class="nav nav-tabs nav-justified control-sidebar-tabs">
        <li class="active"><a href="#control-sidebar-home-tab" data-toggle="tab" title="近期活動頁籤"><i class="fa fa-calendar"></i></a></li>
        <li><a href="#control-sidebar-settings-tab" data-toggle="tab" title="系統設定頁籤"><i class="fa fa-gears"></i></a></li>
    </ul>
    <#-- Tab panes -->
    <div class="tab-content">
        <#-- Home tab content -->
        <div class="tab-pane active" id="control-sidebar-home-tab">
            <h3 class="control-sidebar-heading">近期活動</h3>
            <ul class="control-sidebar-menu">
                <li>
                    <a href="javascript::;" titile="「三代同堂‧攜手傳愛」祖父母節主題活動 詳細頁面">
                        <i class="menu-icon fa fa-bullhorn bg-red"></i>
                        <div class="menu-info">
                            <h4 class="control-sidebar-subheading">「三代同堂‧攜手傳愛」祖父母節主題活動</h4>
                            <p>2016/08/28 </p>
                        </div>
                    </a>
                </li>
            </ul>
            <#-- /.control-sidebar-menu -->
            <h3 class="control-sidebar-heading">任務進度</h3>
            <ul class="control-sidebar-menu">
                <li>
                    <a href="javascript::;" title="祖父母節主題活動開始報名 進度詳細頁面">
                        <h4 class="control-sidebar-subheading">
                            祖父母節主題活動開始報名
                <span class="pull-right-container">
                  <span class="label label-danger pull-right">70%</span>
                </span>
                        </h4>
                        <div class="progress progress-xxs">
                            <div class="progress-bar progress-bar-danger" style="width: 70%"></div>
                        </div>
                    </a>
                </li>
            </ul>
            <#-- /.control-sidebar-menu -->
        </div>
        <#-- /.tab-pane -->
        <#-- Stats tab content -->
        <div class="tab-pane" id="control-sidebar-stats-tab">統計選項卡內容</div>
        <#-- /.tab-pane -->
        <#-- Settings tab content -->
        <div class="tab-pane" id="control-sidebar-settings-tab">
            <form method="post">
                <h3 class="control-sidebar-heading">系統設定</h3>
                <div class="form-group">
                    <label class="control-sidebar-subheading">
                        進度條
                        <input type="checkbox" class="pull-right" checked>
                    </label>
                    <p>
                        顯示案件進度%
                    </p>
                </div>
                <#-- /.form-group -->
            </form>
        </div>
        <#-- /.tab-pane -->
    </div>
</aside>
<#-- Add the sidebar's background. This div must be placed
     immediately after the control sidebar -->
<div class="control-sidebar-bg"></div>
</div>
