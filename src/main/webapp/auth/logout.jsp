<%@ page contentType="text/html; charset=UTF-8" %>

<h2>ログアウト</h2>

<%
String done = (String)request.getAttribute("done");
if(done == null){
%>

<p>ログアウトしますか？</p>

<form action="<%= request.getContextPath() %>/auth/Logout.action"
      method="post">

<input type="submit" value="ログアウトする">

</form>

<p>
<a href="<%= request.getContextPath() %>/auth/menu.jsp">
戻る
</a>
</p>

<%
}else{
%>

<p>ログアウトしました。</p>

<p>
<a href="<%= request.getContextPath() %>/auth/Login.action">
ログイン画面へ
</a>
</p>

<%
}
%>