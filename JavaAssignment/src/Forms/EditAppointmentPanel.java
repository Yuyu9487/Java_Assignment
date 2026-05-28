package Forms;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import Classes.Appointment;
import Classes.Customer;
import Classes.DateTime;
import Classes.FileManager;
import Classes.Service;
import Classes.Technician;
import Classes.User;

public class EditAppointmentPanel extends CreateAppointmentPanel {
	private Appointment editingAppointment;
	public EditAppointmentPanel(CounterStaffPanel parent) {
		super(parent);
		initializeComponent();
	}
	
	private void initializeComponent() {
		titleLabel.setText("Edit Appointment");
		confirmButton.removeActionListener(confirmButton.getActionListeners()[0]);
		resetButton.removeActionListener(resetButton.getActionListeners()[0]);
		confirmButton.addActionListener(e -> editAppointment());
		resetButton.addActionListener(e -> reset());
	}
	
	private void setfunctionPanel(JPanel panel) {
		panel.setLocation(0, 0);
		panel.setSize(780, 670);
		panel.setBackground(PANEL_COLOR);
		panel.setLayout(null);
		panel.setVisible(false);
		this.add(panel);
	}
	
	public void loadAppointment(int appointmentId) {
		editingAppointment = FileManager.readAppointmentById(appointmentId);
		if(editingAppointment == null) {
			JOptionPane.showMessageDialog(null, "Can't open appointment.", "Appointment Problem!", JOptionPane.ERROR_MESSAGE);
			parent.changePanel(4);
			return;
		}
		if(!editingAppointment.getStatus().equals("Pending")) {
			JOptionPane.showMessageDialog(null, "This appointment is not pending, can't edit it", "Appointment Past!", JOptionPane.ERROR_MESSAGE);
			parent.changePanel(4);
			return;
		}
		
		reset();
	}
	
	protected void loadNameText() {
		if(selectedCustomer == null) customerText.setText(" - ");
		else customerText.setText(selectedCustomer.GetName());
		if(selectedTechnician == null) technicianText.setText(" - ");
		else technicianText.setText(selectedTechnician.GetName());
	}
	
	public void loadPrice() {
		Service service = FileManager.readLastService();
		if(cmbServiceType.getSelectedIndex() == 0) price = service.getNormalServicePrice();
		else price = service.getMajorServicePrice();
		
		priceText.setText(FileManager.formatPrice(price));
	}
	
	public void setSelectedUser(int userID) {
		User user = FileManager.readUserById(userID);
		if(user.GetRoleIndex() == User.Customer) {
			selectedCustomer = (Customer) user;
		} else if(user.GetRoleIndex() == User.Technician) {
			selectedTechnician = (Technician) user;
		}
		loadNameText();
	}
	
	public void editAppointment() {
		String carNumber = carNumberText.getText();
		if(carNumber.isBlank() || carNumber == null) {
			JOptionPane.showMessageDialog(null, "Please enter car number.", "Enter Car Number!", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		DateTime dateTime = parent.getCounterStaff().covertStringToDateTime(dateText.getText(), timeText.getText());
		if(dateTime == null) return;
		
		if(selectedCustomer == null) {
			JOptionPane.showMessageDialog(null, "Please select a customer again.", "Choose Customer!", JOptionPane.ERROR_MESSAGE);
			return;
		}
		if(selectedTechnician == null) {
			JOptionPane.showMessageDialog(null, "Please select a technician again.", "Choose Technician!", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		Appointment newAppointment = new Appointment(editingAppointment.getAppointmentId(), selectedCustomer.GetId(), parent.getCounterStaff().GetId(), selectedTechnician.GetId(), dateTime, carNumber, cmbServiceType.getSelectedItem().toString(), editingAppointment.getStatus());
		if(newAppointment.checkCollision()) {
			JOptionPane.showMessageDialog(null, "The Date is collision to other appointment.", "Date Collision!", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		parent.getCounterStaff().editAppointmnet(newAppointment, price);
		parent.changePanel(4);
		parent.loadAppointmentTable(null);
	}
	
	public void reset() {
		User customer = FileManager.readUserById(editingAppointment.getCustomerId());
		User technician = FileManager.readUserById(editingAppointment.getTechnicianId());
		
		if(customer == null) selectedCustomer = null;
		else selectedCustomer = (Customer)customer;
		if(technician == null) selectedTechnician = null;
		else selectedTechnician = (Technician)technician;
		loadNameText();
		
		carNumberText.setText(editingAppointment.getNumberPlate());
		
		if(editingAppointment.getAppointmentType().equals("Normal")) cmbServiceType.setSelectedIndex(0);
		else cmbServiceType.setSelectedIndex(1);
		
		dateText.setText(editingAppointment.getDate().getDate());
		timeText.setText(editingAppointment.getDate().getTime());
	}
}
