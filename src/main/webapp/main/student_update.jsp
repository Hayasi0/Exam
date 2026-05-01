<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="bean.Student" %>

<%
Student s = (Student)request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>学生情報変更</title>
</head>
<body>

<h2>学生情報変更</h2>

<form action="StudentUpdateExecute.action" method="post">

<table border="1">

<tr>
<th>入学年度</th>
<td>
<input type="text" name="entYear"
value="<%= s.getEntYear() %>">
</td>
</tr>

<tr>
<th>学生番号</th>
<td>
<input type="text" name="no"
value="<%= s.getNo() %>" readonly>
</td>
</tr>

<tr>
<th>氏名</th>
<td>
<input type="text" name="name"
value="<%= s.getName() %>">
</td>
</tr>

<tr>
<th>クラス</th>
<td>
<input type="text" name="classNum"
value="<%= s.getClassNum() %>">
</td>
</tr>

<tr>
<th>在学中</th>
<td>
<input type="checkbox"
name="attend"
<%= s.isAttend() ? "checked" : "" %>>
</td>
</tr>

</table>

<br>

<button type="submit">変更</button>

</form>

<p>
<a href="StudentList.action">戻る</a>
</p>

</body>
</html>