package Forms;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Classes.CounterStaff;
import Classes.Customer;
import Classes.DateTime;
import Classes.FileManager;
import Classes.User;

public class ChooseUserPanel extends JPanel {
	// Panel basic setting
	final Color BACKGROUND_COLOR = new Color(240, 248, 255);
	final Color PANEL_COLOR = new Color(210, 228, 245);
	final Color SKY_BLUE = new Color(135, 206, 235);
	final Color BUTTON_COLOR = new Color(220,255,255);
	
	final Font DEFAULT_FONT = new Font("Verdana", Font.PLAIN, 15);
	final Font DEFAULT_BOLD = new Font("Verdana", Font.BOLD, 16);
	final Font TITLE_FONT = new Font("Verdana", Font.BOLD, 30);
	final Font SMALL_FONT = new Font("Verdana", Font.PLAIN, 12);
	
	private JLabel titleLabel;
	private JLabel nameFilterLabel;
	private JTextField nameFilterText;
	
	private JButton searchButton;
	private JButton confirmButton;
	private JButton cancelButton;
	
	private JTable userTable;
	private JScrollPane userTableScroll;

	private CreateAppointmentPanel parent;
	private int roleIndex;
	private int selectedUserID;
	
	public ChooseUserPanel(CreateAppointmentPanel parent, int roleIndex) {
		this.parent = parent;
		this.roleIndex = roleIndex;
		initializeComponents();
	}
	
	public void loadUserTable() {
		CounterStaff counterStaff = parent.getParent().getCounterStaff();
        String filterName = nameFilterText.getText();
        DefaultTableModel table = null;
        
        if(filterName == null || filterName.isBlank()) table = counterStaff.getUserTable(roleIndex);
        else table = counterStaff.getUserTable(roleIndex, filterName);
        
        if(table != null) {
        	userTable.setModel(table);
        	userTable.getColumnModel().getColumn(0).setPreferredWidth(45);
        	userTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        	userTable.getColumnModel().getColumn(2).setPreferredWidth(300);
        	userTable.getColumnModel().getColumn(3).setPreferredWidth(300);
        } else {
        	System.out.println("Customer Table read action ERROR !!!");
        }
	}
	
	private void initializeComponents() {
		titleLabel = new JLabel("Choose a " + new User(-1, null, null, roleIndex, null).GetRole());
		titleLabel.setLocation(20,0);
		titleLabel.setSize(400,50);
		titleLabel.setFont(TITLE_FONT);
		this.add(titleLabel);
		
		nameFilterLabel = new JLabel("Name :");
		nameFilterLabel.setFont(DEFAULT_FONT);
		nameFilterLabel.setLocation(20,60);
		nameFilterLabel.setSize(100, 30);
		this.add(nameFilterLabel);
		
		nameFilterText = new JTextField();
		nameFilterText.setFont(DEFAULT_FONT);
		nameFilterText.setLocation(120,60);
		nameFilterText.setSize(520, 30);
		nameFilterText.addActionListener(e -> loadUserTable());
		this.add(nameFilterText);
		
		searchButton = new JButton("Search");
		searchButton.setFont(DEFAULT_FONT);
		searchButton.setLocation(660,55);
		searchButton.setSize(100, 40);
		FileManager.addHoverEffect(searchButton, BUTTON_COLOR);
		searchButton.addActionListener(e -> loadUserTable());
		this.add(searchButton);
		
		userTable = new JTable();
		userTable.setRowSelectionAllowed(true);
		userTable.getTableHeader().setReorderingAllowed(false);
		userTable.getTableHeader().setResizingAllowed(false);	
		userTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);//prevent column squeezing tightly
		userTable.setRowHeight(25);
		userTable.setFont(DEFAULT_FONT);
		userTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);//prevent multiple selection
		
		userTableScroll = new JScrollPane(userTable);
		userTableScroll.setBounds(20, 105, 740, 475);
		userTableScroll.getViewport().setBackground(BACKGROUND_COLOR);
		this.add(userTableScroll);
		
		confirmButton = new JButton("Confirm");
		confirmButton.setFont(DEFAULT_FONT);
		confirmButton.setLocation(20,590);
		confirmButton.setSize(120, 40);
		FileManager.addHoverEffect(confirmButton, BUTTON_COLOR);
		confirmButton.addActionListener(e -> {
			int rowIndex = userTable.getSelectedRow();
			if(rowIndex != -1) {
				selectedUserID = -1;
				selectedUserID = Integer.parseInt(userTable.getValueAt(rowIndex, 0).toString());
				parent.setSelectedUser(selectedUserID);
				parent.changePanel(0);
			} else {
				JOptionPane.showMessageDialog(null, "Please choose a user.", "Choose User", JOptionPane.WARNING_MESSAGE);
			}
		});
		this.add(confirmButton);
		
		cancelButton = new JButton("Cancel");
		cancelButton.setFont(DEFAULT_FONT);
		cancelButton.setLocation(660,590);
		cancelButton.setSize(100, 40);
		FileManager.addHoverEffect(cancelButton, BUTTON_COLOR);
		cancelButton.addActionListener(e -> {
			parent.changePanel(0);
		});
		this.add(cancelButton);
	}
}
