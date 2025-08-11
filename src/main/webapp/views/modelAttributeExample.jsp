<%@page language="java" %>

<html>
    <head>
        <title>My Form</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <h2>Alien Creation Form!!!</h2>

        <form action="addAlien">
            <label for "aid">Enter Id :</label>
            <input type="text" id="aid" name="aid"><br/>
            <label for "aname">Enter Name :</label>
            <input type="text" id="aname" name="aname"><br/>
            <input type="submit" value="Submit">
        </form>
    </body>
</html>