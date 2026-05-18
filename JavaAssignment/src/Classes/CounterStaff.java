package Classes;

import java.util.List;

import javax.swing.table.DefaultTableModel;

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
	
	public DefaultTableModel getCustomrTable() {
		String[] column = {"ID","Name","Contact","Email"};
		List<User> users = FileManager.readUsers();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (User user : users) {
			// filter users with role index
			if (user.GetRoleIndex() == User.Customer) {
				model.addRow(new Object[] {
						user.GetId(),
						user.GetName(),
						user.GetContact(),
						user.GetEmail()
					});
			}
		}
		return model;
	}
	
	public DefaultTableModel getCustomrTable(String filterName) {
		String[] column = {"ID","Name","Contact","Email"};
		List<User> users = FileManager.readUsers();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
		for (User user : users) {
			// filter users with role index
			if (user.GetRoleIndex() == User.Customer) {
				if(filterName.isBlank() || user.GetName().contains(filterName))
				{
					model.addRow(new Object[] {
							user.GetId(),
							user.GetName(),
							user.GetContact(),
							user.GetEmail()
						});
				}
			}
		}
		return model;
	}
}
