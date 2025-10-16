<%--
  Created by IntelliJ IDEA.
  User: 78027
  Date: 2025/5/19
  Time: 11:46
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>注册界面</title>
</head>
<body>
<form method="post" action="http://localhost:8080/web001_war_exploded/Register">
  用户名:<input type="text" name="name"><br>
  密码:<input type="password" name="pwd"><br>
  确认密码:<input type="password" name="pwd2"><br>
  <input type="submit" value="注册"><input type="reset" value="重新输入">
</form>
</body>
</html>