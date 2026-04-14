package Classes;

public class Technician extends User {

	public Technician(int id, String name, String contact, int role, String email) {
		super(id, name, contact, role, email);
	}
	
	@Override
	public String ToString() {
		return "Technician" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
}
