<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Profile</title>
</head>
<body>

<c:if test="${not empty sessionScope.login}">
    <h1>User information:</h1>
    <h2>Login: "${sessionScope.login}"<h2>
     <h2>Password: "${sessionScope.password}"<h2>

    <form action="logout" method="post">
        <input type="submit" value="Logout"/>

    </form>
</c:if>

<c:if test="${empty sessionScope.login}">
    <c:redirect url="login"/>
</c:if>

</body>
</html>