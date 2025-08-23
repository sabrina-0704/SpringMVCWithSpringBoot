<%@page language="java" %>

<html>
<head>
    <link rel="stylesheet" type="text/css" href="../../resources/static/style.css">
</head>
</body>

<!--     using plain Java  this will only work if you use session object-->
<%--<h2>Result is:<%= session.getAttribute("result") %></h2>--%>


<!--  using jstl tags this works using model-->
<h2>Result is: ${result}  </h2>

</body>
</html>