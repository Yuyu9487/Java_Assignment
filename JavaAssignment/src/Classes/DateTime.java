package Classes;
import java.io.Serializable;
import java.time.ZoneId; //for time zone
import java.time.ZonedDateTime; //general
import java.time.format.DateTimeFormatter; //formating
import java.util.*;

public class DateTime implements Serializable {
	private ZonedDateTime Time;
	
	public DateTime() { //default will get currentTime
		Time = ZonedDateTime.now(ZoneId.of("Asia/Kuala_Lumpur"));	
	}
	//create object with custom date/time
	public DateTime(int year, int month, int day, int hour, int minute, int seconds) { 
		editFullTime(year, month, day, hour, minute, seconds);
	}
	//edit the date/time
	public void editFullTime(int year, int month, int day, int hour, int minute, int seconds) {
		try {
            Time = ZonedDateTime.of(year, month, day, hour, minute, seconds, 0, ZoneId.of("Asia/Kuala_Lumpur"));
            System.out.println("Done"); 
        } catch (Exception e) {
        	System.out.println("Failed, please check entered date format."); 
        }
	}
	
	public String getFullTime() { //full
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return Time.format(format);
    }
	
	public String getDate() { //Date
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return Time.format(format);
    }
	
	public String getTime() { //only hours, minute, second
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm:ss");
        return Time.format(format);
    }
	
	public int getYear() {
		return Time.getYear();
	}
	
	public int getMonth() {
		return Time.getMonthValue();
	}
	
	public int getMonthDay() { //return 1-31
		return Time.getDayOfMonth();
	}
	
	public int getYearDay() { //return 1 - 365, easy to compare
		return Time.getDayOfYear();
	}
	
	public int getHour() {
		return Time.getHour();
	}
	
	public int getMinute() {
		return Time.getMinute();
	}
	
	public int getSecond() {
		return Time.getSecond();
	}
//for debug
	public static void main(String[] args) {
//		DateTime time1 = new DateTime(2024,3,5,8,9,10);	
//		System.out.println(time1.getFullTime());
		FileManager.initUsersData();
		FileManager.initPaymentsData();
		Manager m1 = new Manager(FileManager.getUserNextID(), "samy", "110", User.Manager, "s@.","123");
		CounterStaff cs1 = new CounterStaff(FileManager.getUserNextID(), "yuyu", "110", User.CounterStaff, "y@.","123");
		Technician t1 = new Technician(FileManager.getUserNextID(), "guan", "110", User.Technician, "g@.","123");
		Customer c1 = new Customer(FileManager.getUserNextID(), "kwx", "110", User.Customer, "k@.","123");
		Payment p1 = new Payment(1, 1,4, true, 100, new DateTime(), "Card");

		FileManager.writeUser(m1);
		FileManager.writeUser(cs1);
		FileManager.writeUser(t1);
		FileManager.writeUser(c1);
		
		FileManager.writePayment(p1);
		DateTime obj = new DateTime();
		System.out.println(obj.Time.getSecond());
		
		
		
		List<User> users = FileManager.readUsers();
		
		for(User u : users) {
			System.out.println(u.ToString());
		}
		
		List<Payment> payment = FileManager.readPayments();
		
		for(Payment u : payment) {
			System.out.println(u.ToString());
		}
	}
}
