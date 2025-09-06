<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="Models.Libros"%> 
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%
	int ids=0;
	String name="";
	String author="";
	String format="";	
	double book_depository_stars=0;
	double price=0;
	String currency="";
	double old_price=0;
	String isbn="";
	String category="";
	String image="";
	
	Libros empleado =(Libros)request.getAttribute("libro");
	if(empleado!=null){
		 ids=empleado.getId();
		 name=empleado.getName();
		 author=empleado.getAuthor();
		 format=empleado.getFormat();	
		 book_depository_stars=empleado.getBook_depository_stars();
		 price=empleado.getPrice();
		 currency=empleado.getCurrency();
		 old_price=empleado.getOld_price();
		 isbn=empleado.getIsbn();
		 category=empleado.getCategory();	
		 image=empleado.getImage();
	}	
%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
<t:head />
</head>
<body>
	<t:header />
	<div class="container">
		<% 
			String id = (String)request.getParameter("id"); 
			if(id != null){
				%><h1 class="">Actualizar</h1><%
			} else {
				%><h1 class="">Crear</h1><%
			}
		%>
		<form 
			class="myFormContainer" 
			action="ServletLibros?opcion=<%=(id!=null?"a":"c")%>" 
			method="Post"
		>
			<div>
			  <label for="nombre">ID:</label>
			  <input 
			  	class="form-control" 
			  	id="id" 
			  	type="text" 
			  	name="id"
			  	value="<%=ids %>"	
			  				  	
			  />
		 	</div>
			<div>
			  <label for="nombre">Nombre:</label>
			  <input 
			  	class="form-control" 
			  	id="nombre" 
			  	type="text" 
			  	name="nombre"	
			  	value="<%=name %>"		  	
			  />
		 	</div>
		  	<div>
			  <label for="nombre">Autor</label>
			  <input 
			  	class="form-control" 
			  	id="author" 
			  	type="text" 
			  	name="author"
			  	value="<%=author %>"			  	
			  />
		  	</div>
		  	<div>
			  <label for="nombre">Formato</label>
			  <input 
			  	class="form-control" 
			  	id="format" 
			  	type="text" 
			  	name="format"
			  	value="<%=format %>"			  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Calificacion</label>
			  <input 
			  	class="form-control" 
			  	id="book_depository_stars" 
			  	type="text" 
			  	name="book_depository_stars"		
			  	value="<%=book_depository_stars %>"	  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Precio</label>
			  <input 
			  	class="form-control" 
			  	id="price" 
			  	type="text" 
			  	name="price"	
			  	value="<%=price %>"		  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Tipo de Moneda</label>
			  <input 
			  	class="form-control" 
			  	id="currency" 
			  	type="text" 
			  	name="currency"	
			  	value="<%=currency %>"		  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Precio Antiguo</label>
			  <input 
			  	class="form-control" 
			  	id="old_price" 
			  	type="text" 
			  	name="old_price"	
			  	value="<%=old_price %>"		  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Codigo barras</label>
			  <input 
			  	class="form-control" 
			  	id="isbn" 
			  	type="text" 
			  	name="isbn"	
			  	value="<%=isbn %>"		  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Categoria</label>
			  <input 
			  	class="form-control" 
			  	id="category" 
			  	type="text" 
			  	name="category"	
			  	value="<%=category %>"		  	
			  />
		 	</div>
		 	<div>
			  <label for="nombre">Imagen url</label>
			  <input 
			  	class="form-control" 
			  	id="image" 
			  	type="text" 
			  	name="image"	
			  	value="<%=image %>"		  	
			  />
		 	</div>
		  <button type="submit" class="btn btn-success">Guardar</button>
		</form>
	</div>
	<t:footer />
</body>
</html>