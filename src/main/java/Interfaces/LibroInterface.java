package Interfaces;
import java.util.ArrayList;
import Models.Libros;

public interface LibroInterface {
	public int crearLibro(Libros lib);
	public ArrayList<Libros> listarLibros();
	public Libros getLibros(int id);
	public boolean eliminarLibro(int id);
	public int actualizarLibro(Libros lib);

}
