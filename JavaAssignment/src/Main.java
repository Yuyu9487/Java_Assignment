import java.util.*;

import Classes.FileManager;
import Classes.Manager;
import Classes.User;

public class Main {
	public static void main(String[] args) {
		testFileManager();
	}
	
	public static void testFileManager() {
		Manager m1 = new Manager(FileManager.getUserNextID(), "m1", "110", User.Manager, "email1");
//		CounterStaff c1 = new CounterStaff(1, "c1", 110, User.CounterStaff, "email2");
//		Customer c2 = new Customer(2, "c2", 110, User.Customer, "email3");
//		Technician t1 = new Technician(3, "t1", 110, User.Technician, "email4");
		
		FileManager.writeUser(m1);
		
		List<User> users = FileManager.readUsers();
		
		for(User u : users) {
			System.out.println(u.ToString());
		}
	}
}
