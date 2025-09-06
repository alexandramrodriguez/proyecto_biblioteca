package Servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import Mantenimientos.GestionUsuarios;
import Models.User;

/**
 * Servlet implementation class IngresoServlet
 */
public class IngresoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public IngresoServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		String option = (String) request.getParameter("option");
		switch(option) {
			case "logout":
				System.out.println("Sesion antes de invalidar: "+ request.getSession(false));
				request.getSession(false).invalidate();
				System.out.println("Sesion despues de invalidar: "+ request.getSession(false));
				response.sendRedirect("login.jsp");
				break;
			default:
				break;
		} 
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String email = (String) request.getParameter("email");
		String password = (String) request.getParameter("password");
		
		GestionUsuarios gUsr = new GestionUsuarios();

		User user = gUsr.getUser(email);
		//response.getWriter().append("from DB "+ user.getName());
		HttpSession mySession = request.getSession();
		String message = "";
		String url = "";
		//response.getWriter().append(user.getPassword());
		
		if(user!=null && user.getPassword().equals(password)) {
			message = "<script>alert('Bienvenido')</script>";
			url ="Index.jsp";
		} else {
			message = "<script>alert('Usuario o clave incorrecta')</script>";
			url="login.jsp";
		}
		
		request.getSession().setAttribute("message", message);
		request.getSession().setAttribute("user", user);
		response.sendRedirect(url);
	}

}
