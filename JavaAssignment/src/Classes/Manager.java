package Classes;

public class Manager extends User{
	public Manager(int id, String name, int contact, int role, String email) {
		super(id, name, contact, role, email);
	}
	
	@Override
	public String ToString() {
		return "Manager" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
	
	
	
}
