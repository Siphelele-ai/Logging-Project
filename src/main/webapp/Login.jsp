<%-- 
    Document   : Login
    Created on : 08 Dec 2026, 12:10:20
    Author     : RSS - Siphelele
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <!-- connect this page to CSS styling -->
        <link rel="stylesheet" href="style.css"/>
        
        <title>Login Page</title>
    </head>
    <body>
        
        <div class="container">
            
            <h2 class="class title">Login</h2>
            <form class="card" action="login" method="POST">
                
            <div class="form-group">
                <label for="email">Email</label>
                <input type="email" id="email" name="email"
                       placeholder="you@example.com" required>
                </div>
                
                <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password"
                       placeholder="At least 8 characters" required minlength="8">
                </div>
                
                <button type="submit" class="card-button">Submit</button>
                

                
            </form>
            
        </div>
        <%-- end of your .container --%>

        <c:if test="${not empty sessionScope.successMessage}">
            <div class="overlay" id="popup">
                <div class="popup-box">
                    <h3>Success</h3>
                    <p><c:out value="${sessionScope.successMessage}"/></p>
                    <button type="button"
                            onclick="document.getElementById('popup').style.display='none'">OK</button>
                </div>
            </div>
            <c:remove var="successMessage" scope="session"/>
        </c:if>

    </body>
        
    
</html>
