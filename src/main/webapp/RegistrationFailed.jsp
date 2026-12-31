<%-- 
    Document   : RegistrationFailed
    Created on : 28 Dec 2026, 13:46:13
    Author     : RSS - Siphelele
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    if(session.getAttribute("registrationFailed") == null){
    response.sendRedirect(request.getContextPath()+"Sign_in.jsp");
    return; 
    }
    session.removeAttribute("registrationFailed");
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css"/>
        <title>An exception occur while register</title>
    </head>
    <body>
        
        <div class="container">
            
            <div class="result-card failed">
                
                <div class="result-icon"> &#10005;</div>
                <h2>Registration failed</h2>
                <p>Account could not be created, Email may already been registered.</p>
                <a class="card-button" href="Sign_in.jsp">try again</a>
            
        </div>
        
    </body>
</html>
