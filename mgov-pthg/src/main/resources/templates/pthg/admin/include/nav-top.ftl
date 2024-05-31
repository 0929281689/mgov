<#ftl output_format="HTML" />
<#-- Main Header -->
<header class="main-header">
    <#-- Logo -->
    <a href="index.html" class="logo" title="屏東縣在地行動服務(回首頁)">
        <#-- mini logo for sidebar mini 50x50 pixels -->
        <span class="logo-mini"><b>選單</b></span>
        <#-- logo for regular state and mobile devices -->
        <span class="logo-lg"><b>屏東縣</b>在地行動服務</span>
    </a>
    <#-- Header Navbar -->
    <nav class="navbar navbar-static-top" role="navigation">
        <#-- Sidebar toggle button-->
        <a href="#" class="sidebar-toggle" data-toggle="offcanvas" role="button">
            <span class="sr-only">切換導航</span>
        </a>
        <#-- Navbar Right Menu -->
        <div class="navbar-custom-menu">
            <ul class="nav navbar-nav">
                <#-- Messages: style can be found in dropdown.less-->
<!--
                <li class="dropdown messages-menu">
                    <#-- Menu toggle button -->
                    <a href="#" class="dropdown-toggle" data-toggle="dropdown" title="最新訊息下拉選單切換">
                        <i class="fa fa-envelope-o"></i>
                        <span class="label label-success">4</span>
                    </a>
                    <ul class="dropdown-menu">
                        <li class="header">你有4則訊息</li>
                        <li>
                            <#-- inner menu: contains the messages -->
                            <ul class="menu">
                                <li>
                                    <#-- start message -->
                                    <a href="#" title="1則訊息">
                                        <div class="pull-left">
                                            <#-- User Image -->
                                            <img src="<@spring.url " /images/admin/prettyPhoto/default/user2-160x160.jpg " />" class="img-circle" alt="使用者照片">
                                        </div>
                                        <#-- Message title and timestamp -->
                                        <h4>
                                                寄件者
                                                <small><i class="fa fa-clock-o"></i> 5分鐘前</small>
                                            </h4>
                                        <#-- The message -->
                                        <p>訊息主旨</p>
                                    </a>
                                </li>
                                <#-- end message -->
                            </ul>
                            <#-- /.menu -->
                        </li>
                        <li class="footer"><a href="#" title="所有訊息">More</a></li>
                    </ul>
                </li>
                <#-- /.messages-menu -->
                <#-- Notifications Menu -->
                <li class="dropdown notifications-menu">
                    <#-- Menu toggle button -->
                    <a href="#" class="dropdown-toggle" data-toggle="dropdown" title="最新通知下拉選單切換">
                        <i class="fa fa-bell-o"></i>
                        <span class="label label-warning">10</span>
                    </a>
                    <ul class="dropdown-menu">
                        <li class="header">你有10通知</li>
                        <li>
                            <#-- Inner Menu: contains the notifications -->
                            <ul class="menu">
                                <li>
                                    <#-- start notification -->
                                    <a href="#" title="第1則通知">
                                        <i class="fa fa-users text-aqua"></i> 今天有5個新成員加入
                                    </a>
                                </li>
                                <#-- end notification -->
                            </ul>
                        </li>
                        <li class="footer"><a href="#" title="所有通知">More</a></li>
                    </ul>
                </li>
                <#-- Tasks Menu -->
                <li class="dropdown tasks-menu">
                    <#-- Menu Toggle Button -->
                    <a href="#" class="dropdown-toggle" data-toggle="dropdown" title="最新任務下拉選單切換">
                        <i class="fa fa-flag-o"></i>
                        <span class="label label-danger">9</span>
                    </a>
                    <ul class="dropdown-menu">
                        <li class="header">你有9個任務</li>
                        <li>
                            <#-- Inner menu: contains the tasks -->
                            <ul class="menu">
                                <li>
                                    <#-- Task item -->
                                    <a href="#" 　title="第1則任務">
                                        <#-- Task title and progress text -->
                                        <h3>
                                                低收入戶生活補助申請
                                                <small class="pull-right">20%</small>
                                            </h3>
                                        <#-- The progress bar -->
                                        <div class="progress xs">
                                            <#-- Change the css width attribute to simulate progress -->
                                            <div class="progress-bar progress-bar-aqua" style="width: 20%" role="progressbar" aria-valuenow="20" aria-valuemin="0" aria-valuemax="100">
                                                <span class="sr-only">20% Complete</span>
                                            </div>
                                        </div>
                                    </a>
                                </li>
                                <#-- end task item -->
                            </ul>
                        </li>
                        <li class="footer">
                            <a href="#" title="所有任務">More</a>
                        </li>
                    </ul>
                </li>
-->
                <#-- User Account Menu -->
                <li class="dropdown user user-menu">
                    <#-- Menu Toggle Button -->
                    <a href="#" class="dropdown-toggle" data-toggle="dropdown" title="登入人員下拉選單切換">
                        <#-- The user image in the navbar-->
                        <i class="fa fa-user">&nbsp;</i>
                        <#-- hidden-xs hides the username on small devices so only the image appears. -->
                        <span class="hidden-xs">${(currentUser.name)!}</span>
                    </a>
                    <ul class="dropdown-menu">
                        <#-- The user image in the menu -->
                        <li class="user-header">
                            <i class="fa fa-user fa-5x text-info" aria-hidden="true"></i>
                            <p>
                                ${(currentUser.name)!}
                                <small>登入時間:${(currentUser.datetime)!}</small>
                            </p>
                        </li>
                        <#-- Menu Body -->
<!--
                        <li class="user-body">
                            <div class="row">
                                <div class="col-xs-4 text-center">
                                    <a href="#" title="連結至案件管理">案件管理</a>
                                </div>
                                <div class="col-xs-4 text-center">
                                    <a href="#" title="連結至儀表板">儀表板</a>
                                </div>
                                <div class="col-xs-4 text-center">
                                    <a href="# " title="連結至人員管理">人員管理</a>
                                </div>
                            </div>
                        </li>
-->
                        <#-- Menu Footer-->
                        <li class="user-footer">
                            <div class="pull-left">
                                <a href="<@spring.url "/admin/profile/update" />" class="btn btn-block btn-info" title="基本資料">基本資料</a>
                            </div>
                            <div class="pull-right">
                                <form action="<@spring.url "/admin/logout" />" method="post">
                                <button type="submit" class="btn btn-block btn-danger" title="登出">登出</button>
                                </form>
                            </div>
                        </li>
                    </ul>
                </li>
                <#-- Control Sidebar Toggle Button -->
<!--
                <li>
                    <a href="#" data-toggle="control-sidebar" title="系統設定下拉選單切換"><i class="fa fa-gears"></i></a>
                </li>
-->
            </ul>
        </div>
    </nav>
</header>
