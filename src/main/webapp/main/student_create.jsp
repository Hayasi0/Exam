<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>学生登録</title>
</head>
<body>

<h2>学生登録</h2>

<p style="color:red">${error}</p>

<form action="../main/StudentCreateExecute.action" method="post">

学生番号<br>
<input type="text"
       name="no"
       value="${no}"
       maxlength="10"
       required><br><br>

氏名<br>
<input type="text"
       name="name"
       value="${name}"
       maxlength="30"
       required><br><br>

入学年度<br>
<select name="entYear">
<option value="">--------</option>
<option value="2022">2022</option>
<option value="2023">2023</option>
<option value="2024">2024</option>
<option value="2025">2025</option>
<option value="2026">2026</option>
</select><br><br>

クラス<br>
<select name="classNum">
<option value="101">101</option>
<option value="102">102</option>
<option value="201">201</option>
<option value="202">202</option>
</select><br><br>

<input type="submit" value="登録">

</form>

<br>

<a href="../main/StudentList.action">戻る</a>

</body>
</html>