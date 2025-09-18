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

                            <li class ="active">
                                <a href="WelcomeAdmin.jsp">
                                    <i class="fa fa-tachometer"></i> Dashboard
                                </a>
                            </li>

                            <li>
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

                <h2><i class="fa fa-lightbulb-o" style="line-height: 48px;padding-left: 0;"></i> DataTables </h2>

            </div>
            <!-- /page header -->


            <!-- content main container -->
            <div class="main">

                <!-- row -->
                <div class="row">

                    <!-- col 12 -->
                    <div class="col-md-12">



                        <!-- tile -->
                        <section class="tile transparent">


                            <!-- tile header -->
                            <div class="tile-header transparent">
                                <h1><strong>Employees</strong> Datatable </h1>
                                <div class="controls">
                                    <a href="#" class="minimize"><i class="fa fa-chevron-down"></i></a>
                                    <a href="#" class="refresh"><i class="fa fa-refresh"></i></a>
                                    <a href="#" class="remove"><i class="fa fa-times"></i></a>
                                </div>
                            </div>
                            <!-- /tile header -->

                            <!-- tile body -->
                            <div class="tile-body color transparent-black rounded-corners">

                                <div class="table-responsive">
                                    <table  class="table table-datatable table-custom" id="basicDataTable1">
                                        <thead>
                                        <tr>
                                            <th class="sort-alpha">CIN</th>
                                            <th class="sort-alpha">Name</th>
                                            <th class="sort-alpha">FamilyName</th>
                                            <th class="sort-amount">Address</th>
                                            <th class="sort-numeric">E-mail</th>
                                            <th class="sort-numeric">Role</th>
                                        </tr>
                                        </thead>

                                        <tbody>

                                        <%
                                            try
                                            {

                                                String query="select * from Employee";
                                                ConnectionBD Con = new ConnectionBD();
                                                Con.driver();
                                                Con.OpenConnexion();
                                                ResultSet rs =Con.selectExec(query);
                                                while(rs.next())
                                                {

                                        %>

                                        <tr class="odd gradeX">
                                            <td class="text-center"><%=rs.getString("CIN") %></td>
                                            <td class="text-center"><%=rs.getString("Name") %></td>
                                            <td class="text-center"><%=rs.getString("FamilyName") %></td>
                                            <td class="text-center"><%=rs.getString("Address") %></td>
                                            <td class="text-center"><%=rs.getString("Email") %></td>
                                            <%

                                                String Role="sdq";

                                                if (rs.getInt("NumService") == 1)
                                                {
                                                    Role ="Administrator";
                                                }

                                                if (rs.getInt("NumService") == 2)
                                                {
                                                    Role ="Payment";
                                                }

                                                if (rs.getInt("NumService") == 3)
                                                {
                                                    Role="Contract";
                                                }

                                            %>
                                            <td class="text-center"><%= Role%></td>
                                        </tr>

                                        <%

                                            }
                                        %>
                                        </tbody>

                                    </table>
                                    <%
                                            rs.close();
                                            Con.closeConnection();
                                        }
                                        catch(Exception e)
                                        {
                                            e.printStackTrace();
                                        }
                                    %>
                                </div>
                            </div>
                            <!-- /tile body -->
                        </section>
                        <!-- /tile -->
                        <!-- tile -->
                        <section class="tile transparent">


                            <!-- tile header -->
                            <div class="tile-header transparent">
                                <h1><strong>Vocal</strong> Services </h1>
                                <div class="controls">
                                    <a href="#" class="minimize"><i class="fa fa-chevron-down"></i></a>
                                    <a href="#" class="refresh"><i class="fa fa-refresh"></i></a>
                                    <a href="#" class="remove"><i class="fa fa-times"></i></a>
                                </div>
                            </div>
                            <!-- /tile header -->

                            <!-- tile body -->
                            <div class="tile-body color transparent-black rounded-corners">

                                <div class="table-responsive">
                                    <table  class="table table-datatable table-custom" id="basicDataTable2">
                                        <thead>
                                        <tr>
                                            <th class="sort-alpha">Service ID</th>
                                            <th class="sort-alpha">Description</th>
                                            <th class="sort-amount">Price</th>

                                        </tr>
                                        </thead>
                                        <tbody>

                                        <%
                                            try
                                            {

                                                String query="select * from VocalService";
                                                ConnectionBD Con = new ConnectionBD();
                                                Con.driver();
                                                Con.OpenConnexion();
                                                ResultSet rs =Con.selectExec(query);
                                                while(rs.next())
                                                {

                                        %>

                                        <tr class="odd gradeX">
                                            <td class="text-center"><%=rs.getString("ServiceID") %></td>
                                            <td class="text-center"><%=rs.getString("Description") %></td>
                                            <td class="text-center"><%=rs.getString("Price") %></td>
                                        </tr>

                                        <%

                                            }
                                        %>
                                        </tbody>

                                    </table>
                                    <%
                                            rs.close();
                                            Con.closeConnection();
                                        }
                                        catch(Exception e)
                                        {
                                            e.printStackTrace();
                                        }
                                    %>

                                </div>
                            </div>
                            <!-- /tile body -->
                        </section>
                        <!-- tile -->
                        <section class="tile transparent">


                            <!-- tile header -->
                            <div class="tile-header transparent">
                                <h1><strong>Network</strong> Services </h1>
                                <div class="controls">
                                    <a href="#" class="minimize"><i class="fa fa-chevron-down"></i></a>
                                    <a href="#" class="refresh"><i class="fa fa-refresh"></i></a>
                                    <a href="#" class="remove"><i class="fa fa-times"></i></a>
                                </div>
                            </div>
                            <!-- /tile header -->

                            <!-- tile body -->
                            <div class="tile-body color transparent-black rounded-corners">

                                <div class="table-responsive">
                                    <table  class="table table-datatable table-custom" id="basicDataTable">
                                        <thead>
                                        <tr>
                                            <th class="sort-alpha">ServiceID</th>
                                            <th class="sort-alpha">ISP</th>
                                            <th class="sort-amount">Description</th>
                                            <th class="sort-numeric">Price</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                                        <%
                                            try
                                            {
                                                String query="select * from NetworkService";
                                                Connection Con = new Connection();
                                                Con.driver();
                                                Con.OpenConnexion();
                                                ResultSet rs =Con.selectExec(query);
                                                while(rs.next())
                                                {

                                        %>

                                        <tr class="odd gradeX">
                                            <td class="text-center"><%=rs.getString("ServiceID") %></td>
                                            <td class="text-center"><%=rs.getString("ISP") %></td>
                                            <td class="text-center"><%=rs.getString("Description") %></td>
                                            <td class="text-center"><%=rs.getString("Price") %></td>
                                        </tr>

                                        <%

                                            }
                                        %>
                                        </tbody>

                                    </table>
                                    <%
                                            rs.close();
                                            Con.closeConnection();
                                        }
                                        catch(Exception e)
                                        {
                                            e.printStackTrace();
                                        }
                                    %>
                                </div>
                            </div>
                            <!-- /tile body -->
                        </section>
                    </div>
                    <!-- /col 12 -->
                </div>
                <!-- /row -->
            </div>
            <!-- /content container -->
        </div>
        <!-- Page content end -->
    </div><!-- tab-content -->
</div>

</div>
<!-- Make page fluid-->

</div>
</body>
</html>