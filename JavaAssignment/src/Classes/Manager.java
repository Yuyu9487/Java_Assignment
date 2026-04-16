package Classes;

public class Manager extends User{
	public Manager(int id, String name, String contact, int role, String email) {
		super(id, name, contact, role, email);
	}
	
	public Manager(int id, String name, String contact, int role, String email, String password) {
		super(id, name, contact, role, email, password);
	}
	
	@Override
	public String ToString() {
		return "Manager" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
	
	
	
}
