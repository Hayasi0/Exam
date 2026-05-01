<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>ログイン</title>
</head>
<body>

<h2>ログイン</h2>

<form action="LoginExecute.action" method="post">

<p>
ログイン名<br>
<input type="text" name="id" required>
</p>

<p>
パスワード<br>
<input type="password" name="password" required>
</p>

<p>
<input type="submit" value="ログイン">
</p>

</form>

<c:if test="${not empty error}">
<p style="color:red">${error}</p>
</c:if>

</body>
</html>