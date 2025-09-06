package Mantenimientos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import Interfaces.LibroInterface;
import Models.Libros;
import Utils.MySQLConexion;

public class GestionLibros implements LibroInterface{

	@Override
	public int crearLibro(Libros lib) {
		/// TODO Auto-generated method stub
		int resultado=0;
		Connection con = null;
		PreparedStatement pst= null;
		 try {
			 String sql = "insert into books values(?,?,?,?,?,?,?,?,?,?,?)";
			 con = MySQLConexion.getConecction();
			 pst = con.prepareStatement(sql);
			 pst.setInt(1, lib.getId());
			 pst.setString(2, lib.getName());
			 pst.setString(3, lib.getAuthor());
			 pst.setString(4, lib.getFormat());
			 pst.setDouble(5, lib.getBook_depository_stars());			 
			 pst.setDouble(6, lib.getPrice());
			 pst.setString(7, lib.getCurrency());
			 pst.setDouble(8, lib.getOld_price());
			 pst.setString(9, lib.getIsbn());
			 pst.setString(10, lib.getCategory());
			 pst.setString(11, lib.getImage());
			 resultado=pst.executeUpdate();
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		return resultado;

	}

	@Override
	public ArrayList<Libros> listarLibros() {
		Connection con = null;
		ArrayList<Libros> list = new ArrayList<Libros>();
		 try {
			 String sql = "select * from books";
			 con = MySQLConexion.getConecction();
			 
			 Statement miStatement = con.createStatement();
			 // Ejecutar SQL
			 ResultSet miResultSet = miStatement.executeQuery(sql);
			 // Recorrer result set
			 while(miResultSet.next()) {
				 int id = miResultSet.getInt("id");
				 String name = miResultSet.getString("name");
				 String author = miResultSet.getString("author");
				 String format = miResultSet.getString("format");
				 double book_depository_stars = miResultSet.getDouble("book_depository_stars");
				 double price = miResultSet.getDouble("price");
				 String currency = miResultSet.getString("currency");
				 double old_price = miResultSet.getDouble("old_price");
				 String isbn = miResultSet.getString("isbn");
				 String category = miResultSet.getString("category");
				 String image = miResultSet.getString("image");				

				 Libros emp = new Libros(id,name,author,format,book_depository_stars,price,currency,old_price,isbn,category,image);
				 emp.setId(id);
				 
				 list.add(emp);
			    // System.out.println(miResultSet.getString("name") +" "+ miResultSet.getString("id"));
			 }
			 con.close();
			
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		return list;
	
	}

	@Override
	public Libros getLibros(int id) {
		Connection con = null;
		PreparedStatement pst= null;
		Libros emp = null;
		 try {
			 String sql = "SELECT * FROM books WHERE id = " + id;
			 con = MySQLConexion.getConecction();
			 Statement miStatement = con.createStatement();
			 // Ejecutar SQL
			 ResultSet miResultSet = miStatement.executeQuery(sql);
			 // Recorrer result set
			 miResultSet.next();
			 int idLib = miResultSet.getInt("id");
			 String name = miResultSet.getString("name");
			 String author = miResultSet.getString("author");
			 String format = miResultSet.getString("format");
			 double book_depository_stars = miResultSet.getDouble("book_depository_stars");
			 double price = miResultSet.getDouble("price");
			 String currency = miResultSet.getString("currency");
			 double old_price = miResultSet.getDouble("old_price");
			 String isbn = miResultSet.getString("isbn");
			 String category = miResultSet.getString("category");
			 String image = miResultSet.getString("image");

			 emp = new Libros(id,name,author,format,book_depository_stars,price,currency,old_price,isbn,category,image);
			 emp.setId(idLib);
			 con.close();
			 return emp;
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		return null;
	}

	@Override
	public boolean eliminarLibro(int id) {
		Connection con = null;
		PreparedStatement pst= null;
		 try {
			 String sql = "DELETE FROM books WHERE id = " + id;
			 con = MySQLConexion.getConecction();
			 pst = con.prepareStatement(sql);
			 pst.executeUpdate();
			 return true;
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		return false;
	}

	@Override
	public int actualizarLibro(Libros lib) {
		Connection con = null;
		PreparedStatement pst = null;
		 try {
			 String sql = "UPDATE books SET name=?, author=?, format=?, book_depository_stars=?,price=?,currency=?,old_price=?, isbn=?,category=?,image=? WHERE id=?";
			 con = MySQLConexion.getConecction();
			 pst = con.prepareStatement(sql);
			 pst.setString(1, lib.getName()); // 1 = primer signo de interrogacion ? en el string sql
			 pst.setString(2, lib.getAuthor()); // 2 = primer signo de interrogacion ? en el string sql
			 pst.setString(3, lib.getFormat()); // 3 = primer signo de interrogacion ? en el string sql
			 pst.setDouble(4, lib.getBook_depository_stars()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setDouble(5, lib.getPrice()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setString(6, lib.getCurrency()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setDouble(7, lib.getOld_price()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setString(8, lib.getIsbn()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setString(9, lib.getCategory()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setString(10, lib.getImage()); // 4 = primer signo de interrogacion ? en el string sql
			 pst.setInt(11, lib.getId()); // 4 = primer signo de interrogacion ? en el string sql
			 int response = pst.executeUpdate(); // retorna 1 si actualiza, y 0 si no actualiza
			 con.close();
			 return response;
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		 return 0;
	}

}
