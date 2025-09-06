<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registro Usuario</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous" />
<script src="https://code.jquery.com/jquery-3.3.1.slim.min.js" integrity="sha384-q8i/X+965DzO0rT7abK41JStQIAqVgRVzpbzo5smXKp4YfRvH+8abtTE1Pi6jizo" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.14.7/dist/umd/popper.min.js" integrity="sha384-UO2eT0CpHqdSJQ6hJty5KVphtPhzWj9WO1clHTMGa3JDZwrnQq4sF86dIHNDz0W1" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/js/bootstrap.min.js" integrity="sha384-JjSmVgyd0p3pXB1rRibZUAYoIIy6OrQ6VrjIEaFf/nJGzIxFDsf4x0xIM+B07jRM" crossorigin="anonymous"></script>

</head>

<body>
<div class="container">
	<h1 class="text-center">Registro de un nuevo Usuario</h1>
		<form 
			class="myFormContainer" 
			action="ServletUsu" 
			method="Post"
		>
		
		  	<div>
			  <label for="nombre">Nombre de Usuario</label>
			  <input 
			  	class="form-control" 
			  	id="nombre" 
			  	type="text" 
			  	name="nombre"			  	
			  />
		  	</div>
		  	<div>
			  <label for="email">Email</label>
			  <input 
			  	class="form-control" 
			  	id="email" 
			  	type="email" 
			  	name="email"		  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Password</label>
			  <input 
			  	class="form-control" 
			  	id="password" 
			  	type="password" 
			  	name="password"			  	
			  />
		 	</div>
		 <br>
		  <button type="submit" class="btn btn-success">Registrar </button>
		</form>
	</div>
</body>
</html>