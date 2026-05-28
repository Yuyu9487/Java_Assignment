package Forms;

import java.awt.Color;
import java.awt.Font;

import javax.swing.*;

import Classes.DateTime;
import Classes.FileManager;
import Classes.Service;
import Classes.User;
import Classes.Appointment;
import Classes.Customer;
import Classes.Technician;

public class CreateAppointmentPanel extends JPanel {
	// Panel basic setting
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 16);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);
	final Font SMALL_FONT = new Font("Verdana", Font.PLAIN, 12);
	
	// Components
	protected JLabel titleLabel;
	protected JLabel customerLabel;
	protected JTextField customerText;
	protected JButton customerButton;
	protected JLabel technicianLabel;
	protected JTextField technicianText;
	protected JButton technicianButton;
	protected JLabel carNumberLabel;
	protected JTextField carNumberText;
	protected JLabel serviceTypeLabel;
	protected JComboBox<String> cmbServiceType;
	protected JLabel priceLabel;
	protected JTextField priceText;
	protected JLabel dateLabel;
	protected JTextField dateText;
	protected JLabel timeLabel;
	protected JTextField timeText;
	
	protected JButton confirmButton;
	protected JButton resetButton;
	protected JButton cancelButton;
	
	protected CounterStaffPanel parent;
	protected JPanel mainPanel;
	protected ChooseUserPanel chooseCustomerPanel;
	protected ChooseUserPanel chooseTechnicianPanel;
	
	protected Customer selectedCustomer;
	protected Technician selectedTechnician;
	protected double price;
	
	public CreateAppointmentPanel(CounterStaffPanel parent) {
		this.parent = parent;
		initializeComponents();
	}
	
	private void setfunctionPanel(JPanel panel) {
		panel.setLocation(0, 0);
		panel.setSize(780, 670);
		panel.setBackground(PANEL_COLOR);
		panel.setLayout(null);
		panel.setVisible(false);
		this.add(panel);
	}
	
	public void changePanel(int panelIndex) {
		if(panelIndex == 0) {
			mainPanel.setVisible(true);
			chooseCustomerPanel.setVisible(false);
			chooseTechnicianPanel.setVisible(false);
		}else if(panelIndex == 1) {
			mainPanel.setVisible(false);
			chooseCustomerPanel.setVisible(true);
			chooseTechnicianPanel.setVisible(false);
			chooseCustomerPanel.loadUserTable();
		}else if(panelIndex == 2) {
			mainPanel.setVisible(false);
			chooseCustomerPanel.setVisible(false);
			chooseTechnicianPanel.setVisible(true);
			chooseTechnicianPanel.loadUserTable();
		}
	}
	
	private void initializeComponents() {
		mainPanel = new JPanel();
		setfunctionPanel(mainPanel);
		mainPanel.setVisible(true);
		
		titleLabel = new JLabel("Create Appointment");
		titleLabel.setLocation(20,0);
		titleLabel.setSize(400,50);
		titleLabel.setFont(TITLE_FONT);
		mainPanel.add(titleLabel);
		
		customerLabel = new JLabel("Customer :");
		customerLabel.setFont(DEFAULT_FONT);
		customerLabel.setLocation(20,60);
		customerLabel.setSize(100, 30);
		mainPanel.add(customerLabel);
		
		customerText = new JTextField();
		customerText.setFont(DEFAULT_FONT);
		customerText.setLocation(120,60);
		customerText.setSize(480, 30);
		customerText.setEditable(false);
		mainPanel.add(customerText);
		
		customerButton = new JButton("Choose Customer");
		customerButton.setFont(DEFAULT_FONT);
		customerButton.setLocation(620, 60);
		customerButton.setSize(150, 30);
		FileManager.addHoverEffect(customerButton, BUTTON_COLOR);
		customerButton.addActionListener(e -> changePanel(1));
		mainPanel.add(customerButton);
		
		technicianLabel = new JLabel("Technician :");
		technicianLabel.setFont(DEFAULT_FONT);
		technicianLabel.setLocation(20,100);
		technicianLabel.setSize(100, 30);
		mainPanel.add(technicianLabel);
		
		technicianText = new JTextField();
		technicianText.setFont(DEFAULT_FONT);
		technicianText.setLocation(120,100);
		technicianText.setSize(480, 30);
		technicianText.setEditable(false);
		mainPanel.add(technicianText);
		
		technicianButton = new JButton("Choose Technician");
		technicianButton.setFont(DEFAULT_FONT);
		technicianButton.setLocation(620, 100);
		technicianButton.setSize(150, 30);
		FileManager.addHoverEffect(technicianButton, BUTTON_COLOR);
		technicianButton.addActionListener(e -> changePanel(2));
		mainPanel.add(technicianButton);
		
		carNumberLabel = new JLabel("Car number plate :");
		carNumberLabel.setFont(DEFAULT_FONT);
		carNumberLabel.setLocation(20,140);
		carNumberLabel.setSize(150, 30);
		mainPanel.add(carNumberLabel);
		
		carNumberText = new JTextField();
		carNumberText.setFont(DEFAULT_FONT);
		carNumberText.setLocation(190,140);
		carNumberText.setSize(580, 30);
		mainPanel.add(carNumberText);
		
		serviceTypeLabel = new JLabel("Appointment Type :");
		serviceTypeLabel.setFont(DEFAULT_FONT);
		serviceTypeLabel.setLocation(20,180);
		serviceTypeLabel.setSize(150, 30);
		mainPanel.add(serviceTypeLabel);
		
		String[] serviceTypes = {"Normal","Major"};
		cmbServiceType = new JComboBox<>(serviceTypes);
		cmbServiceType.setLocation(190, 180);
		cmbServiceType.setSize(100, 30);
		cmbServiceType.setFont(DEFAULT_FONT);
		cmbServiceType.setBackground(BACKGROUND_COLOR);
		cmbServiceType.addActionListener(e -> loadPrice());
		mainPanel.add(cmbServiceType);
		
		priceLabel = new JLabel("Price :");
		priceLabel.setFont(DEFAULT_FONT);
		priceLabel.setLocation(310,180);
		priceLabel.setSize(70, 30);
		mainPanel.add(priceLabel);
		
		priceText = new JTextField();
		priceText.setFont(DEFAULT_FONT);
		priceText.setLocation(400,180);
		priceText.setSize(300, 30);
		priceText.setEditable(false);
		mainPanel.add(priceText);
		
		dateLabel = new JLabel("Date (d/m/y):");
		dateLabel.setFont(DEFAULT_FONT);
		dateLabel.setLocation(20,220);
		dateLabel.setSize(130, 30);
		mainPanel.add(dateLabel);
		
		dateText = new JTextField();
		dateText.setFont(DEFAULT_FONT);
		dateText.setLocation(160,220);
		dateText.setSize(200, 30);
		mainPanel.add(dateText);
		
		timeLabel = new JLabel("Time (h/m):");
		timeLabel.setFont(DEFAULT_FONT);
		timeLabel.setLocation(410,220);
		timeLabel.setSize(130, 30);
		mainPanel.add(timeLabel);
		
		timeText = new JTextField();
		timeText.setFont(DEFAULT_FONT);
		timeText.setLocation(550,220);
		timeText.setSize(200, 30);
		mainPanel.add(timeText);
		
		confirmButton = new JButton("Confirm");
		confirmButton.setFont(DEFAULT_FONT);
		confirmButton.setLocation(20, 590);
		confirmButton.setSize(110, 50);
		FileManager.addHoverEffect(confirmButton, BUTTON_COLOR);
		confirmButton.addActionListener(e -> createAppointment());
		mainPanel.add(confirmButton);
		
		resetButton = new JButton("Reset");
		resetButton.setFont(DEFAULT_FONT);
		resetButton.setLocation(140, 590);
		resetButton.setSize(110, 50);
		FileManager.addHoverEffect(resetButton, BUTTON_COLOR);
		resetButton.addActionListener(e -> reset());
		mainPanel.add(resetButton);
		
		cancelButton = new JButton("Cancel");
		cancelButton.setFont(DEFAULT_FONT);
		cancelButton.setLocation(650, 590);
		cancelButton.setSize(110, 50);
		FileManager.addHoverEffect(cancelButton, BUTTON_COLOR);
		cancelButton.addActionListener(e -> parent.changePanel(4));
		mainPanel.add(cancelButton);
		
		chooseCustomerPanel = new ChooseUserPanel(this, User.Customer);
		setfunctionPanel(chooseCustomerPanel);
		
		chooseTechnicianPanel = new ChooseUserPanel(this, User.Technician);
		setfunctionPanel(chooseTechnicianPanel);
	}
	
	public CounterStaffPanel getParent() {
		return parent;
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
	
	public void createAppointment() {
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
		
		Appointment newAppointment = new Appointment(selectedCustomer.GetId(), parent.getCounterStaff().GetId(), selectedTechnician.GetId(), dateTime, carNumber, cmbServiceType.getSelectedItem().toString());
		if(newAppointment.checkCollision()) {
			JOptionPane.showMessageDialog(null, "The Date is collision to other appointment.", "Date Collision!", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		parent.getCounterStaff().createAppointmnet(newAppointment, price);
		parent.changePanel(4);
		parent.loadAppointmentTable(null);
	}
	
	public void reset() {
		selectedCustomer = null;
		selectedTechnician = null;
		customerText.setText("");
		technicianText.setText("");
		carNumberText.setText("");
		cmbServiceType.setSelectedIndex(0);
		loadPrice();
		dateText.setText(" -");
		timeText.setText(" -");
	}
}
