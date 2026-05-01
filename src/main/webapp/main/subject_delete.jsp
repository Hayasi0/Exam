<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<title>科目削除</title>
</head>
<body>

<h2>科目削除</h2>

<p>以下の科目を削除しますか？</p>

<table border="1">

<tr>
<th>科目コード</th>
<td>${subject.cd}</td>
</tr>

<tr>
<th>科目名</th>
<td>${subject.name}</td>
</tr>

</table>

<form action="SubjectDeleteExecute.action" method="post">

<input type="hidden" name="cd" value="${subject.cd}">

<p>
<input type="submit" value="削除">
<a href="SubjectList.action">戻る</a>
</p>

</form>

</body>
</html>