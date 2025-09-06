<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css">
  </head>
  <body>
    <form  action="IngresoServlet" method="POST" class="form-login">
      <h5>Iniciar sesión</h5>
      
      <input class="controls" type="email" id="email" name="email" value="" placeholder="Correo">
      <input class="controls" type="password" id="password" name="password" value="" placeholder="Contraseña">      
      <input class="buttons" type="submit" name="" value="Ingresar">
       <p><a href="RegistrarUsuario.jsp">Regístrate</a></p>
      </div>
    </form >
    ${message}
  </body>
</html>