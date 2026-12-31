<%-- 
    Document   : Welcome
    Created on : 20 Dec 2026, 16:07:27
    Author     : RSS - Siphelele
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<% 
   String registeredName = (String) session.getAttribute("registeredName");
   if(registeredName == null){
   response.sendRedirect(request.getContextPath()+"Sign_in.jsp");
   return; //stop the proccess
    }
    session.removeAttribute("registeredName"); //one time user
%>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css"/>
        <title>Successful registration</title>
    </head>
    <body>
        
        <div class="container">
            
            <div class="result-card success">
            
                <div class="result-icon">&#10003;</div>
                
                <h2>Successful registered</h2>
                <p>Your  account has been created, You can now login</p>
                <a class="card-button" href="Login.jsp">Go to login</a>
                
            </div>
            
        </div>
        
    </body>
</html>
