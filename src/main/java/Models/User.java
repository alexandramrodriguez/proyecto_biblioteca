package Models;

public class User {
	private int userID;
	private String name;
	private String email;
	private String password;
	
	public User(int id, String _name, String _email, String _password) {
		userID = id;
		name = _name;
		email = _email;
		password = _password;
	}
	public User(String name2, String email2, String password2) {
		name = name2;
		email = email2;
		password = password2;
		
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getUserID() {
		return userID;
	}
	public void setUserID(int userID) {
		this.userID = userID;
	}
	
	
	
}
