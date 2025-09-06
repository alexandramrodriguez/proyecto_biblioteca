package Models;
import java.io.Serializable;

public class Libros implements Serializable{

	private int id;
	private String name;
	private String author;
	private String format;
	private double book_depository_stars;
	private double price;
	private String currency;
	private double old_price;
	private String isbn;
	private String category;
	private String image;
	
	public Libros() {		
	}
	public Libros(int id,String name, String author, String format, double book_depository_stars, double price,
			String currency, double old_price, String isbn, String category, String image) {		
		this.id = id;
		this.name = name;
		this.author = author;
		this.format = format;
		this.book_depository_stars = book_depository_stars;
		this.price = price;
		this.currency = currency;
		this.old_price = old_price;
		this.isbn = isbn;
		this.category = category;
		this.image = image;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getFormat() {
		return format;
	}

	public void setFormat(String format) {
		this.format = format;
	}

	public double getBook_depository_stars() {
		return book_depository_stars;
	}

	public void setBook_depository_stars(double book_depository_stars) {
		this.book_depository_stars = book_depository_stars;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public double getOld_price() {
		return old_price;
	}

	public void setOld_price(double old_price) {
		this.old_price = old_price;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}
}
