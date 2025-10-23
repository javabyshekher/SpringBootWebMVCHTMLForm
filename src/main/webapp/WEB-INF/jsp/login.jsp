<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
</head>
<body>
    <form action = "./authenticate"  method="post">
       <table>
          <tr>
            <td> Username </td>
            <td> <input type="text" name="username"> </td>
          </tr>
          <tr>
             <td> Password </td>
             <td> <input type="password" name="password"> </td>
          </tr>
       </table>
       <button type="submit">LOGIN</button>
    </form>
</body>
</html>