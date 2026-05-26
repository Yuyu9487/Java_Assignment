package Classes;
import java.io.Serializable;

import javax.swing.JOptionPane;

public class User implements Serializable {
	private static final long serialVersionUID = 1L;

	protected int id;
	protected String name;
	protected String contact;
	protected int role;
	protected String email;
	protected String password;
	
	public static final int Manager = 0;
	public static final int CounterStaff = 1;
	public static final int Technician = 2;
	public static final int Customer = 3;
	
	public User(int id, String name, String contact, int role, String email) {   //overloaded constructor
		this.id = id;
		this.name = name;
		this.contact = contact;
		this.role = role;
		this.email = email;
	}
	
	public User(int id, String name, String contact, int role, String email, String password) {
		this.id = id;
		this.name = name;
		this.contact = contact;
		this.role = role;
		this.email = email;
		this.password = password;
	}
	
	public void editUser(String name, String contact, String email) {
		if (!FileManager.checkValidName(name)) {return;}
		else if (!FileManager.checkValidEmail(email)) {return;}
		else if (!FileManager.checkValidContact(contact)) {return;}
		else if (!FileManager.checkRepeatingEmailOtherThanUser(this,email)) {return;}
		else {
			this.SetName(name);
			this.SetContact(contact);
			this.SetEmail(email);
			FileManager.editUser(this); //update
			JOptionPane.showMessageDialog(null, "Profile Changed Successfully!", "Success!", 1);
		}
	}
	
	public void editPassword(String pass1, String pass2) {
		if (!FileManager.checkSamePassword(pass1, pass2)){return;}
		else {
			if (JOptionPane.showConfirmDialog(null, "Are you sure you want to change password?", "Change Password?", 2) ==0) {
				this.SetPassword(pass1);
				FileManager.editUser(this);//update
				JOptionPane.showMessageDialog(null, "Passwords Changed Successfully!", "Success!", 1);
			}
			//nothing happens if clicked no in message box
		}
	}
	
	//Get Attribute Method
	
	public int GetId() {
		return id;
	}
	
	public String GetName() {
		return name;
	}
	
	public String GetContact() {
		return contact;
	}
	
	public int GetRoleIndex() {
		return role;
	}
	
	public String GetRole() {
		switch(role) {
			case 0:
				return "Manager";
			case 1:
				return "Counter Staff";
			case 2:
				return "Technician";
			case 3:
				return "Customer";
			default:
				return null;
		}
	}
	
	public String GetEmail() {
		return email;
	}
	
	public String GetPassword() {
		return password;
	}
	
	// Set Attribute Method
	
	public void SetId(int id) {
		this.id = id;
	}
	
	public void SetName(String name) {
		this.name = name;
	}
	
	public void SetContact(String contact) {
		this.contact = contact;
	}
	
	public void SetRole(int role) {
		this.role = role;
	}
	
	public void SetEmail(String email) {
		this.email = email;
	}
	
	public void SetPassword(String password) {
		this.password = password;
	}
	
	public String ToString() {
		return "User" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
}
