<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<html>
<head><title>Login</title></head>
<body>
    <h2>Login</h2>
    <form action="login" method="post">
        <label>Username:</label>
        <input type="text" name="username" required /><br/>
        <label>Password:</label>
        <input type="password" name="password" required /><br/>
        <button type="submit">Login</button>
    </form>

    <%
        String err = (String) request.getAttribute("error");
        if (err != null) {
    %>
        <p style="color:red;"><%= err %></p>
    <%
        }
    %>
</body>
</html>
