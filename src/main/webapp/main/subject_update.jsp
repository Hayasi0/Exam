<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>科目変更</title>
</head>
<body>

<h2>科目変更</h2>

<c:if test="${error != null}">
<p style="color:red;">
${error}
</p>
</c:if>

<form action="SubjectUpdateExecute.action" method="post">

<input type="hidden" name="cd" value="${subject.cd}">

<table border="1">

<tr>
<th>科目コード</th>
<td>${subject.cd}</td>
</tr>

<tr>
<th>科目名</th>
<td>
<input type="text"
       name="name"
       value="${subject.name}"
       required>

<c:if test="${nameError != null}">
<div style="color:red;">
${nameError}
</div>
</c:if>

</td>
</tr>

</table>

<p>
<input type="submit" value="更新">
<a href="SubjectList.action">戻る</a>
</p>

</form>

</body>
</html>