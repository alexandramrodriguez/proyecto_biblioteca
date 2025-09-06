<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<%@page import="java.util.ArrayList"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Lista de Libros</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous" />
<script src="https://code.jquery.com/jquery-3.3.1.slim.min.js" integrity="sha384-q8i/X+965DzO0rT7abK41JStQIAqVgRVzpbzo5smXKp4YfRvH+8abtTE1Pi6jizo" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.14.7/dist/umd/popper.min.js" integrity="sha384-UO2eT0CpHqdSJQ6hJty5KVphtPhzWj9WO1clHTMGa3JDZwrnQq4sF86dIHNDz0W1" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/js/bootstrap.min.js" integrity="sha384-JjSmVgyd0p3pXB1rRibZUAYoIIy6OrQ6VrjIEaFf/nJGzIxFDsf4x0xIM+B07jRM" crossorigin="anonymous"></script>
<t:head />
<!-- dataTables -->
	<link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/1.13.1/css/jquery.dataTables.css">
	<script type="text/javascript" charset="utf8" src="https://cdn.datatables.net/1.13.1/js/jquery.dataTables.js"></script>
</head>


<body>
<style>
.orderna{
display: inline-block;
}
</style>
	<t:header />
	<div class="container">
	<div class="rowContainer">
	</br>
		<h1 class="text-center">Listado de Libros</h1>
		</br></br>
		<div class="ordena">
		<a href="RegistroLibro.jsp">
			<button class="btn btn-primary">Agregar</button>
		</a></br></br>
		<div>
		<form action="ServletLibros?opcion=l" method="Post">
			<button id="boton" class="btn btn-secondary" type="submit">Listar</button>
		</form></div>
	</div>
	</br>
	<table class="table" id="mainTable">
	  <thead>
	    <tr>
	      <th scope="col">#</th>
	      <th scope="col">Nombre</th>
	      <th scope="col">Autor</th>
	      <th scope="col">Formato</th>
	      <th scope="col">Estrellas</th>
	      <th scope="col">Precio</th>
	      <th scope="col">Moneda</th>
	      <th scope="col">Precio Anterior</th>
	      <th scope="col">Codigo Barras</th>
	      <th scope="col">Categoria</th>
	      <th scope="col">Imagen</th>
	      <th colspan="col">Acciones</th>
	    </tr>
	  </thead>
	  	
	  <tbody>	   
		<c:forEach items="${arrayListLibro}" var="libro">
		    <tr>
			  <td>${libro.getId()}</td>
			  <td scope="row">${libro.getName()}</td>
		      <td>${libro.getAuthor()}</td>
		      <td>${libro.getFormat()}</td>
		      <td>${libro.getBook_depository_stars()}</td>
		      <td>${libro.getPrice()}</td>
		      <td>${libro.getCurrency()}</td>
		      <td>${libro.getOld_price()}</td>
		      <td>${libro.getIsbn()}</td>
		      <td>${libro.getCategory()}</td>
			  <td>
			    <img src="${libro.getImage()}" alt="portada"
			         style="width:80px; height:100px; object-fit:cover; display:block; margin:0 auto;">
			  </td>
		      <td>
		      	<a href="ServletLibros?opcion=s&id=${libro.getId()}">
		      		<button class="btn btn-success">Actualizar</button>
		      	</a>
		      	</br>
		      	</br>
		      	<a href="ServletLibros?opcion=e&id=${libro.getId()}">
		      		<button class="btn btn-danger">Eliminar</button>
		      	</a>
		      </td>
		    </tr>
		</c:forEach> 
	
	  </tbody>
	</table>
</div>
	<%
		String id = (String)request.getParameter("id");			 
		
	%>

<script>
		$(document).ready( function () {
		    $('#mainTable').DataTable();
		} );
		
</script>
<t:footer />
</body>
</html>