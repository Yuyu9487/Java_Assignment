package Classes;

public class CounterStaff extends User{

	public CounterStaff(int id, String name, String contact, int role, String email) {
		super(id, name, contact, role, email);
	}
	
	public CounterStaff(int id, String name, String contact, int role, String email, String password) {
		super(id, name, contact, role, email, password);
	}
	
	@Override
	public String ToString() {
		return "Counter Staff" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
}
