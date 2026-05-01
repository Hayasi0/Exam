<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>科目管理</title>
</head>
<body>

<h2>科目管理</h2>

<p>
<a href="SubjectCreate.action">新規登録</a>
</p>

<c:choose>

<c:when test="${subject.size() > 0}">

<p>検索結果：${subject.size()}件</p>

<table border="1">

<tr>
<th>科目コード</th>
<th>科目名</th>
<th></th>
</tr>

<c:forEach var="s" items="${subject}">

<tr>
<td>${s.cd}</td>
<td>${s.name}</td>
<td>
<a href="SubjectUpdate.action?cd=${s.cd}">
変更
</a>
</td>
</tr>

</c:forEach>

</table>

</c:when>

<c:otherwise>

<p>科目情報がありません。</p>

</c:otherwise>

</c:choose>

</body>
</html>