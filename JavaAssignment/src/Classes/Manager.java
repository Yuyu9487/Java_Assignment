package Classes;

public class Manager extends User{
	public Manager(int id, String name, String contact, String email) {
		super(id, name, contact, User.Manager, email);
	}
	
	public Manager(int id, String name, String contact, String email, String password) {
		super(id, name, contact, User.Manager, email, password);
	}
	
	@Override
	public String ToString() {
		return "Manager" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
	
	
	
}
