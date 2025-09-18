<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<body class="bg-1">
<%
    if (session != null) {
        if (session.getAttribute("user") != "admin") {
            response.sendRedirect("login.jsp");

        }
    }
%>

<!-- Preloader -->
<div class="mask"><div id="loader"></div></div>
<!--/Preloader -->

<!-- Wrap all page content here -->
<div id="wrap">


    <!-- Make page fluid -->
    <div class="row">


        <!-- Fixed navbar -->
        <div class="navbar navbar-default navbar-fixed-top navbar-transparent-black mm-fixed-top" role="navigation" id="navbar">



            <!-- Branding -->
            <div class="navbar-header col-md-2">
                <a class="navbar-brand" href="WelcomeAdmin.jsp">
                    <strong>Welcome  </strong>Administrator !
                </a>
                <div class="sidebar-collapse">
                    <a href="#">
                        <i class="fa fa-bars"></i>
                    </a>
                </div>
            </div>
            <!-- Branding end -->


            <!-- .nav-collapse -->
            <div class="navbar-collapse">

                <!-- Sidebar -->
                <ul class="nav navbar-nav side-nav" id="sidebar">

                    <li class="collapsed-content">
                        <ul>
                            <li class="search"><!-- Collapsed search pasting here at 768px --></li>
                        </ul>
                    </li>

                    <li class="navigation" id="navigation">
                        <a href="#" class="sidebar-toggle" data-toggle="#navigation">Navigation <i class="fa fa-angle-up"></i></a>

                        <ul class="menu">

                            <li >
                                <a href="WelcomeAdmin.jsp">
                                    <i class="fa fa-tachometer"></i> Dashboard
                                </a>
                            </li>

                            <li class ="active">
                                <a href="createEmployee.jsp" >
                                    <i class="fa fa-list"></i> Create Employee
                                </a>
                            </li>

                            <li>
                                <a href="createService.jsp" >
                                    <i class="fa fa-list"></i> Create Service
                                </a>
                            </li>

                            <li>
                                <a href="logout.jsp">
                                    <i class="fa fa-tint"></i> Logout
                                </a>
                            </li>


                        </ul>
                    </li>
                </ul>

                <!-- Sidebar end -->

            </div>
            <!--/.nav-collapse -->


        </div>
        <!-- Fixed navbar end -->


        <!-- Page content -->
        <div id="content" class="col-md-12">

            <!-- page header -->
            <div class="pageheader">


                <h2><i class="fa fa-thumb-tack" style="line-height: 48px;padding-left: 1px;"></i> Create Employee



            </div>
            <!-- /page header -->






            <!-- content main container -->
            <div class="main">




                <!-- row -->
                <div class="row">

                    <!-- col 12 -->
                    <div class="col-md-6">



                        <!-- tile -->
                        <section class="tile color transparent-black">



                            <!-- tile header -->
                            <div class="tile-header">
                                <h1><strong>Text</strong> Inputs</h1>
                                <div class="controls">
                                    <a href="#" class="minimize"><i class="fa fa-chevron-down"></i></a>
                                    <a href="#" class="refresh"><i class="fa fa-refresh"></i></a>
                                    <a href="#" class="remove"><i class="fa fa-times"></i></a>
                                </div>
                            </div>
                            <!-- /tile header -->

                            <!-- tile body -->
                            <div class="tile-body">

                                <form action="CreateEmployee" method="post" class="form-horizontal" role="form">

                                    <div class="form-group">
                                        <label for="input01" class="col-sm-4 control-label">CIN</label>
                                        <div class="col-sm-8">
                                            <input type="text" class="form-control" name="CIN">
                                        </div>
                                    </div>

                                    <div class="form-group">
                                        <label for="input01" class="col-sm-4 control-label">Name</label>
                                        <div class="col-sm-8">
                                            <input type="text" class="form-control" name="Name">
                                        </div>
                                    </div>

                                    <div class="form-group">
                                        <label for="input01" class="col-sm-4 control-label">FamilyName</label>
                                        <div class="col-sm-8">
                                            <input type="text" class="form-control" name="FamilyName">
                                        </div>
                                    </div>

                                    <div class="form-group">
                                        <label for="input01" class="col-sm-4 control-label">Address</label>
                                        <div class="col-sm-8">
                                            <input type="text" class="form-control" name="Address" id="input01">
                                        </div>
                                    </div>

                                    <div class="form-group">
                                        <label for="input01" class="col-sm-4 control-label">Email</label>
                                        <div class="col-sm-8">
                                            <input type="text" class="form-control" name="Email">
                                        </div>
                                    </div>


                                    <div class="form-group">
                                        <label for="input02" class="col-sm-4 control-label">Password </label>
                                        <div class="col-sm-8">
                                            <input type="password" class="form-control" id=input02" name="Password">
                                        </div>
                                    </div>


                                    <div class="form-group">
                                        <label  class="col-sm-4 control-label">Select a Service to affect  </label>

                                            <SELECT name="ServiceName">
                                                <OPTION SELECTED> Payment
                                                <OPTION> Contracts
                                                <OPTION> Administrator
                                            </SELECT>
                                    </div>





                                    <div class="form-group form-footer">
                                        <div class="col-sm-offset-4 col-sm-8">
                                            <button  value="Submit" type="submit" class="btn btn-primary">Submit</button>
                                            <button type="reset" class="btn btn-default">Reset</button>
                                        </div>
                                    </div>





                                </form>

                            </div>
                            <!-- /tile body -->




                        </section>
                        <!-- /tile -->




                    </div>


                </div>
            </div>
        </div>
    </div>
</div>



</body>
</html>