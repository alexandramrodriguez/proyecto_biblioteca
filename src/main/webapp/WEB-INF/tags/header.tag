<%@ tag language="java" pageEncoding="ISO-8859-1"%>

<nav class="navbar navbar-default">
<div class="container-fluid">
	<div class="navbar-header">
      <a class="navbar-brand" href="#">The Golden Book</a>
       <span class="navbar-text">
			      ${user.getName()}
			    </span>
    </div>
    <div class="lista">
		<ul class="nav navbar-nav">
			<li><a href="Index.jsp">Inicio</a></li>
			<li><a href="RegistroLibro.jsp">Registrar</a></li>
			<li><a href="ListadoLibros.jsp">Libros</a></li>		
			<li><a href="IngresoServlet?option=logout">Cerrar Sesion</a></li>	
		</ul>
	</div>
</div>
</nav>