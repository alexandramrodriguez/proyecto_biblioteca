package Interfaces;
import Models.User;

public interface UsuarioInterface {
		public int crearUsuario(User user);
		public User getUser(String email);

}
