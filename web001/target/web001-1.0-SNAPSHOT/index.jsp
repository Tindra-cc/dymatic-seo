<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册登录</title>
    <h1>注册登录</h1>
</head>
<body>
<a href="http://localhost:8080/web001_war_exploded/Register.jsp">注册</a>
<form method="post" action="http://localhost:8080/web001_war_exploded/Login">
    账号:<input type="text" name="id"><br>
    密码:<input type="password" name="pwd"><br>
    <input type="submit" value="登录"><input type="reset" value="重新输入">
</form>
</body>
</html>
