<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html lang="es">
<head>
	<meta charset="UTF-8">
	<meta name="viewport" content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
	<title>Biblioteca Web</title>
	
	<link rel="stylesheet" href="css/style2.css">
<t:head />
</head>
<body>
 ${message}
	<t:header />	
	<section class="banner">
		<div class="banner-content">
			<h1>Bienvenido a Biblioteca Web</h1>
			<a href="ListadoLibros.jsp">Ver Lista de Libros</a>	
		</div>
	</section>

	<script src="js/jquery-3.1.0.min.js"></script>
	<script src="js/bootstrap.min.js"></script>
	<script src="js/main.js"></script>
<t:footer />
</body>
</html>