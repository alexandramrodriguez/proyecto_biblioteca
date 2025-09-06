package Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

import Mantenimientos.GestionLibros;
import Models.Libros;

/**
 * Servlet implementation class ServletLibros
 */
public class ServletLibros extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ServletLibros() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	String opcion = request.getParameter("opcion");
    	if(opcion == null) opcion = "error";
    	switch(opcion) {    	
    		case "s": seleccionar(request,response);break;
    		case "l": listar(request, response); break;
    		case "c": crear(request, response); break;
    		case "a": actualizar(request, response); break;
    		case "e": eliminar(request, response); break;
    		default:
    			response.sendRedirect("Error.jsp");
    			//listar(request, response); break;
    		}
    	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		//listar(request, response);
		service(request, response);
	}
	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		GestionLibros gLib= new GestionLibros(); 
		ArrayList<Libros> listaLib = gLib.listarLibros();
		request.setAttribute("arrayListLibro", listaLib);
		String url = "/ListadoLibros.jsp";
		request.getRequestDispatcher(url).forward(request, response);
	}
	private void crear(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id= Integer.parseInt(request.getParameter("id"));
		String name =  request.getParameter("nombre");
		String author = request.getParameter("author");
		String format = request.getParameter("format");
		double book_depository_stars = Double.parseDouble(request.getParameter("book_depository_stars"));
		double price = Double.parseDouble(request.getParameter("price"));
		String currency = request.getParameter("currency");
		double old_price = Double.parseDouble(request.getParameter("old_price"));
		String isbn = request.getParameter("isbn");
		String category = request.getParameter("category");
		String image = request.getParameter("image");
			
		Libros emp = new Libros(id,name, author, format,book_depository_stars,price,currency,old_price,isbn,category,image);
		GestionLibros gEmp = new GestionLibros();
		gEmp.crearLibro(emp);
		listar(request, response);
	}
	private void eliminar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id =  Integer.parseInt(request.getParameter("id"));
		GestionLibros gEmp = new GestionLibros();
		gEmp.eliminarLibro(id);
		listar(request, response);
	}
	private void seleccionar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id =  Integer.parseInt(request.getParameter("id"));

		GestionLibros gEmp= new GestionLibros(); 
		Libros empleado = gEmp.getLibros(id);
		// Empleado tempEmp = new Empleado("Lehi", "Quincho", 123);
		request.setAttribute("libro", empleado);
		String url = "/RegistroLibro.jsp";
		request.getRequestDispatcher(url).forward(request, response);
	}
	private void actualizar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		int id =  Integer.parseInt(request.getParameter("id"));
		String name =  request.getParameter("nombre");
		String author = request.getParameter("author");
		String format = request.getParameter("format");
		double book_depository_stars = Double.parseDouble(request.getParameter("book_depository_stars"));
		double price = Double.parseDouble(request.getParameter("price"));
		String currency = request.getParameter("currency");
		double old_price = Double.parseDouble(request.getParameter("old_price"));
		String isbn = request.getParameter("isbn");
		String category = request.getParameter("category");
		String image = request.getParameter("image");
		
		Libros empleado = new Libros(id,name,author,format,book_depository_stars, price, currency,old_price,isbn,category,image);
		empleado.setId(id);
		GestionLibros gEmp = new GestionLibros();
		gEmp.actualizarLibro(empleado);
		listar(request, response);	
	}

}
