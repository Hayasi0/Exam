<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>学生管理</title>
</head>
<body>

<h2>学生管理</h2>

<p>
<a href="../main/StudentCreate.action">新規登録</a>
</p>

<form method="get">

入学年度
<select name="entYear">
<option value="">--------</option>
<option value="2022">2022</option>
<option value="2023">2023</option>
<option value="2024">2024</option>
<option value="2025">2025</option>
<option value="2026">2026</option>
</select>

クラス
<select name="classNum">
<option value="">--------</option>
<option value="101">101</option>
<option value="102">102</option>
<option value="201">201</option>
<option value="202">202</option>
</select>

在学中
<input type="checkbox" name="isAttend">

<button type="submit">絞込み</button>

</form>

<c:choose>

<c:when test="${student.size() > 0}">

<p>検索結果：${student.size()}件</p>

<table border="1">

<tr>
<th>入学年度</th>
<th>学生番号</th>
<th>氏名</th>
<th>クラス</th>
<th>在学中</th>
<th></th>
</tr>

<c:forEach var="s" items="${student}">
<tr>
<td>${s.entYear}</td>
<td>${s.no}</td>
<td>${s.name}</td>
<td>${s.classNum}</td>
<td>
<c:choose>
<c:when test="${s.attend}">○</c:when>
<c:otherwise>×</c:otherwise>
</c:choose>
</td>
<td>
<a href="StudentUpdate.action?no=${s.no}">
変更
</a>
</td>
</tr>
</c:forEach>

</table>

</c:when>

<c:otherwise>
<p>学生情報がありません。</p>
</c:otherwise>

</c:choose>

</body>
</html>