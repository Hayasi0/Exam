<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>科目登録</title>
</head>
<body>

<h2>科目登録</h2>

<c:if test="${error != null}">
<p style="color:red;">
${error}
</p>
</c:if>

<form action="SubjectCreateExecute.action" method="post">

<p>
科目コード
<input type="text"
       name="cd"
       value="${cd}"
       required
       maxlength="3">
</p>

<p>
科目名
<input type="text"
       name="name"
       value="${name}"
       required>
</p>

<p>
<button type="submit">登録</button>
</p>

</form>

<p>
<a href="SubjectList.action">戻る</a>
</p>

</body>
</html>