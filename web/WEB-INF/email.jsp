<%@ page contentType="text/html;charset=UTF-8" import="static exercises.Html.escape" %>
<%
    String email = escape(request.getAttribute("email"));
    String first = escape(request.getAttribute("firstName"));
    String last = escape(request.getAttribute("lastName"));
%>
<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width,initial-scale=1">
  <title>Email List</title>
  <link rel="stylesheet" href="style.css">
</head>
<body>
<main>
  <header>Java Web &nbsp; / &nbsp; 07</header>
  <% if (Boolean.TRUE.equals(request.getAttribute("joined"))) { %>
    <h1>Thanks for joining our email list</h1>
    <dl>
      <dt>Email</dt><dd><%=email%></dd>
      <dt>First name</dt><dd><%=first%></dd>
      <dt>Last name</dt><dd><%=last%></dd>
    </dl>
    <a href="emailList">Return to the form</a>
  <% } else { %>
    <h1>Join our email list</h1>
    <% if (request.getAttribute("error") != null) { %>
      <p role="alert"><%=escape(request.getAttribute("error"))%></p>
    <% } %>
    <form method="post" action="emailList">
      <input type="hidden" name="action" value="add">
      <label>Email<input type="email" autocomplete="email" name="email" placeholder="you@example.com" maxlength="120" value="<%=email%>" required></label>
      <div class="names">
        <label>First name<input name="firstName" autocomplete="given-name" maxlength="80" value="<%=first%>" required></label>
        <label>Last name<input name="lastName" autocomplete="family-name" maxlength="80" value="<%=last%>" required></label>
      </div>
      <button type="submit">Join now</button>
    </form>
  <% } %>
</main>
</body>
</html>
