<%@page language="java" %>

<html>
    <head>
        <title>My Form</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <h2>Result JSP way is : <%= session.getAttribute("result") %> </h2>
        <h2>Result JSTL way is : ${result} </h2>
    </body>
</html>