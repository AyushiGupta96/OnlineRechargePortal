<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Recharge page</title>
<link rel="stylesheet" href="css/recharge.css">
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
<div class="main">
<h1>Online Moblie Recharge</h1>
<h1> Recharge Now!</h1>
<form action="<%= request.getContextPath() %>/RechargeServlet" method="post">
Moblie No.:&nbsp;
<input type ="text" name="no" required/><br><br><br>
 Operator:&nbsp;&nbsp;
<select name="operator" style="width:180px">  
<option>--select--</option>
<option>Airtel</option>  
<option>BSNL</option>  
<option>Jio</option>  
<option>Vodafone</option>  
<option>Other</option>  
</select><br><br><br>
Plan:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
&nbsp;<select name="plan" style="width:180px">  
<option>--select--</option>
<option>Prepaid</option>  
<option>Postpaid</option>  
<option>Other</option>  
</select> <br><br><br>
Amount:&nbsp;&nbsp;
<input type="text"name="amt" required/><br><br><br>
Payment:&nbsp;
<select name="payment" style="width:180px">  
<option>--select--</option>
<option>Credit card</option>    
<option>Debit card</option>  
<option>UPI</option>  
<option>Wallets</option>  
<option>Other</option>  
</select><br><br><br>

<tr><input type="submit" align="center" value="Recharge"/></tr><br><br>
<a href="./Customer.jsp">Back</a>
</table>
</form> 
</div>
</body>
</html>