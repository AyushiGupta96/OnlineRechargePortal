<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
		<meta charset="ISO-8859-1">
		<title>Online Moblie Recharge | Login</title>
		<link rel="stylesheet" href="css/design1.css">
		<style> 
        body { 
            background-color: lightblue; 
        } 
   
        .img { 
            top: 60%; 
            left: 40%; 
            bottom: 50%; 
            height: 12px; 
            width: 12px; 
            background-color: white; 
            border-radius: 80%; s+
            
            
            box-shadow: 34em 54em 3px 4px red, 38vw -4vh 2px 5px lightgreen, 
                -20vw -148vh 8px 4px green, -39vw 38vh 4px 10px pink, 
                -42vw -11vh 4px 13px green, 12vw 15vh 3px 3px grey, 
                42vw 6vh 3px 2px yellow, -8vw 9vh 0px 2px blue, 
                34vw -38vh 1px 0px red, -17vw 45vh 3px 1px lightgreen, 
                22vw -36vh 3px 10px red, -42vw 1vh 1px 0px yellow, 
                42vw -26vh 3px 10px purple, 36vh 5px 10px red; 
        } 
    </style> 
<body>
<% String str = (String)session.getAttribute("fname"); 
		if(str!=null) request.getRequestDispatcher("recharge.jsp").forward(request, response);%>
<div class ="img"></div>
      <div class="main">
            <h1>Online Moblie Recharge</h1>
            <h3>Enter your login credentials</h3>
            <form action="">
                  <label for="first">
                        Username:
                  </label>
                  <input type="text" id="first" name="first" placeholder="Enter your Username" required>

                  <label for="password">
                        Password:
                  </label>
                  <input type="password" id="password" name="password"  placeholder="Enter your Password" required>

                  <div class="wrap">
                        <button type="submit" onclick="save()">
                              Login
                        </button>
                  </div>
            </form>
            <p>Not registered?
                  <a href="register.jsp" >
                        Create an account   </a>
                         <a href="Home.jsp" >
                        Home </a>
                        
            </p>
      </div>
</body>
</html>