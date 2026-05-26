package Classes;

import java.util.List;

import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;

public class Technician extends User {

	private static final long serialVersionUID = 1L;
	public Technician(int id, String name, String contact, String email) {
		super(id, name, contact, User.Technician, email);
	}
	
	public Technician(int id, String name, String contact, String email, String password) {
		super(id, name, contact, User.Technician, email, password);
	}
	
	public Technician(int id, String name, String contact, int role, String email, String password) {
		super(id, name, contact, role, email, password);
	}
	
	public void editAppointment(Appointment app, String status) {
		app.setStatus(status);
		app.setCheckedTech(true);
		FileManager.editAppointment(app);
	}
	
	public void editFeedback(int appID, String feedbackText) {
		Feedback newfeed = FileManager.getFeedbackByAppointmentId(appID);
		newfeed.setFeedback(feedbackText);
		FileManager.editFeedback(newfeed);
	}
	
	//load appointment
	public DefaultTableModel loadAppointmentInfo (JComboBox<String> timeFilter, JComboBox<String> appFilter) {
		String[] column = {"ID","Date","Time","Number Plate","Appointment Type","Appointment Status","Customer Rating","Gave Feedback?","Counter Staff Name"};
		List<Appointment> appointments = FileManager.readAppointmentsSortedByDate();
		DefaultTableModel model = new DefaultTableModel(column,0){ //prevent editing, enabled can't be used cause it cause it be cannot select
			@Override
		    public boolean isCellEditable(int row, int column) {
		        return false;
		    }
		};
	    DateTime now = new DateTime();
		for (Appointment appointment : appointments) {
			if (appointment.getTechnicianId() == this.GetId()) {//filter
				int timeFilterIndex = timeFilter.getSelectedIndex();
				if (timeFilterIndex != 0) {
					int daysApart = now.getDaysApart(appointment.getDate());
	                boolean isOverdue = appointment.getDate().isBefore(now);
	                switch (timeFilterIndex) {
	                    case 1 -> { if (daysApart > 7 || isOverdue) continue; } //skip more than 7 days or is before
	                    case 2 -> { if (daysApart > 30 || isOverdue) continue; } //30
	                    case 3 -> { if (!isOverdue) continue; } //is before, already late
	                }
				}
				appFilter.setEnabled(true);
				if (timeFilterIndex == 3) {
					appFilter.setSelectedIndex(0);
					appFilter.setEnabled(false);
					if (appointment.getStatus().equals("Completed")) {
						continue;
					}
				}
				if (!appFilter.getSelectedItem().equals("Any") && !appFilter.getSelectedItem().equals(appointment.getStatus()) ) {
					continue;
				}
				int ratingScore = FileManager.getCommentByAppointmentId(appointment.getAppointmentId(), 1).getRating();
				String ratingStars = "☆☆☆☆☆";
				switch (ratingScore) {
					case 1 -> { ratingStars = "★☆☆☆☆";}
					case 2 -> { ratingStars = "★★☆☆☆";}
					case 3 -> { ratingStars = "★★★☆☆";}
					case 4 -> { ratingStars = "★★★★☆";}
					case 5 -> { ratingStars = "★★★★★";}
				}
				String feedbackStatus = "No";
				if (!FileManager.getFeedbackByAppointmentId(appointment.getAppointmentId()).getFeedback().equals("Technician haven't given a feedback yet.")) {
					feedbackStatus = "Yes";
				}
				model.addRow(new Object[] {
						appointment.getAppointmentId(),
						appointment.getDate().getDate(),
						appointment.getDate().getTime(),
						appointment.getNumberPlate(),
						appointment.getAppointmentType(),
						appointment.getStatus(),
						ratingStars,
						feedbackStatus,
						FileManager.readUserById(appointment.getCounterStaffId()).GetName(),
					});	
			}
		}
		return model;
	}
	
	@Override
	public String ToString() {
		return "Technician" + ", id: " + id + ", name: " + name + ", contact: " + contact +
				", role: " + GetRole() + ", email: " + email;
	}
}
