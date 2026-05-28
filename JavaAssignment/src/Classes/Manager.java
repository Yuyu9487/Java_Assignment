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
	
	public void editCounterStaff(CounterStaff c ) {
		FileManager.editUser(c);
	}
	
	// ── Manage Staff ──
    public void createStaff(User staff) {
        FileManager.writeUser(staff);        // ⬅ FileManager
    }

    public void editStaff(User staff) {
        FileManager.editUser(staff);         // ⬅ FileManager (polymorphism)
    }

    public void deleteStaff(int id) {
        FileManager.removeUser(id);          // ⬅ FileManager
    }

    // ── Set Prices ──
    public void saveService(Service service) {
        FileManager.writeSerives(service);   // ⬅ FileManager
    }

    public Service loadService() {
        return FileManager.readLastService(); // ⬅ FileManager
    }

 
	
}



