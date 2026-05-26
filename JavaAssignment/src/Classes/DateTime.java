package Classes;
import java.io.Serializable;
import java.time.ZoneId; //for time zone
import java.time.ZonedDateTime; //general
import java.time.format.DateTimeFormatter; //formating
import java.time.temporal.ChronoUnit;
import java.util.*;

public class DateTime implements Serializable {
	 private static final long serialVersionUID = 1L;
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
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return Time.format(format);
    }
	
	public String getDate() { //Date
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return Time.format(format);
    }
	
	public String getTime() { //only hours, minute
        DateTimeFormatter format = DateTimeFormatter.ofPattern("HH:mm");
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
	
	public int getYearDay() {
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
	
	public boolean isBefore(DateTime other) { //true means the this.time is already passed other.
		return this.Time.isBefore(other.Time);
	}
	
	public int getHoursApart(DateTime other) {
	    return (int) Math.abs(ChronoUnit.HOURS.between(this.Time, other.Time));
	}
	
	public int getDaysApart(DateTime other) {
	    return (int) Math.abs(ChronoUnit.DAYS.between(this.Time, other.Time));
	}
	
	public ZonedDateTime getZonedDateTime() {
		return Time;
	}
//for debug
	public static void main(String[] args) {
//		DateTime time1 = new DateTime(2024,3,5,8,9,10);	
//		System.out.println(time1.getFullTime());

	}
	
}
