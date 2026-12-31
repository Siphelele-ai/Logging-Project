<%-- 
    Document   : Sign_in
    Created on : 11 Dec 2026, 12:19:25
    Author     : RSS - Siphelele
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style.css"/>
        <title>Sign-in Page</title>
    </head>
    <body>
       
        <div class="container">
            
            <h2 class="class-title">Create an account</h2>
            <form class="card" action="sign-in" method="POST">
                
                <div class="form-group">
                <label for="username">first name</label>
                <input type="text" id="username" name="username"
                       placeholder="Enter your username" required>
                </div>
                
                <div class="form-group">
                <label for="username">Last name</label>
                <input type="text" id="last_name" name="lastname"
                       placeholder="Enter your username" required>
                </div>
                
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
                
                <p class="form-footer">
                Already have an account?
                <a href="${pageContext.request.contextPath}/Login.jsp">Login</a>
                </p>
                
            </form>
            
            
        </div>



        
    </body>
    
</html>
