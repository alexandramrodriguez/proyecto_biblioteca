package Mantenimientos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import Interfaces.UsuarioInterface;
import Models.User;
import Utils.MySQLConexion;

public class GestionUsuarios implements UsuarioInterface {

	@Override
	public int crearUsuario(User user) {
		/// TODO Auto-generated method stub
		int resultado=0;
		Connection con = null;
		PreparedStatement pst= null;
		 try {
			 String sql = "insert into user values(null,?,?,?)";
			 con = MySQLConexion.getConecction();
			 pst = con.prepareStatement(sql);
			 pst.setString(1, user.getName());
			 pst.setString(2, user.getEmail());
			 pst.setString(3, user.getPassword());
			 
			 resultado=pst.executeUpdate();
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		return resultado;	
}

	@Override
	public User getUser(String email) {
		Connection con = null;
		PreparedStatement pst= null;
		User usr = null;
		 try {
			 String sql = "SELECT * FROM user WHERE email = '" +  email+"'";
			 con = MySQLConexion.getConecction();
			 Statement miStatement = con.createStatement();
			 // Ejecutar SQL
			 ResultSet miResultSet = miStatement.executeQuery(sql);
			 // Recorrer result set
			 miResultSet.next();
			 int userId = miResultSet.getInt("id");
			 String userName = miResultSet.getString("name");
			 String userEmail = miResultSet.getString("email");
			 String userPassword = miResultSet.getString("password");

			 usr = new User(userId,userName,userEmail,userPassword);
			 con.close();
			 return usr;
		 }
		 catch(Exception error) {
			 System.out.println(error.getMessage());
		 }
		return null;
	}
	
	
}
