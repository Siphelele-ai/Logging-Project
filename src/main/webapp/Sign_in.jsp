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
        <link rel="stylesheet" href="popup.css"/>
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

<%
    String successMsg = (String) session.getAttribute("successMsg");
    String errorMsg   = (String) session.getAttribute("errorMsg");
    session.removeAttribute("successMsg");
    session.removeAttribute("errorMsg");
%>
<% if (successMsg != null) { %>
<div class="popup-overlay" id="popup">
    <div class="popup-box success">
        <div class="popup-icon">&#10003;</div>
        <h2>Success</h2>
        <p><%= successMsg %></p>
        <button class="popup-btn" onclick="closePopup()">OK</button>
    </div>
</div>
<% } else if (errorMsg != null) { %>
<div class="popup-overlay" id="popup">
    <div class="popup-box error">
        <div class="popup-icon">&#10005;</div>
        <h2>Oops</h2>
        <p><%= errorMsg %></p>
        <button class="popup-btn" onclick="closePopup()">Try again</button>
    </div>
</div>
<% } %>

<script>
    function closePopup() {
        const p = document.getElementById("popup");
        if (p) p.remove();
    }
    // close when clicking the dark area outside the box
    document.addEventListener("click", e => {
        if (e.target.id === "popup") closePopup();
    });
    // optional: auto-close after 4 seconds
    // setTimeout(closePopup, 4000);
</script>

        
    </body>
    
</html>
