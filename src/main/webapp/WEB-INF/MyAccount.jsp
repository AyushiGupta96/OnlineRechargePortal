<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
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
            border-radius: 80%; 
            box-shadow: 34em 54em 3px 4px red, 38vw -4vh 2px 5px lightgreen, 
                -20vw -148vh 8px 4px green, -39vw 38vh 4px 10px pink, 
                -42vw -11vh 4px 13px green, 12vw 15vh 3px 3px grey, 
                42vw 6vh 3px 2px yellow, -8vw 9vh 0px 2px blue, 
                34vw -38vh 1px 0px red, -17vw 45vh 3px 1px lightgreen, 
                22vw -36vh 3px 10px red, -42vw 1vh 1px 0px yellow, 
                42vw -26vh 3px 10px purple, 36vh 5px 10px red; 
        } 
    </style>
</head>
<body>
<div class="img"></div>
<form action="" align="center">
<h1 align="center">Online Moblie Recharge</h1>
<li>   
  <ul><a href ="./Recharge.jsp" align="center"> Recharge </a></ul> 
   <ul><a href ="./checkbalance.jsp" align="center"> Check Balance </a></ul>
   <ul><a href ="./Transaction.jsp" align="center"> Transaction </a></ul>
   <ul><a href ="./Feedback.jsp" align="center"> Compliants </a></ul>
   
   <ul><a href="./Customer.jsp">Logout</a></ul>
   </li>
</body>
</html>