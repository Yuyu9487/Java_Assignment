package Forms;
import Classes.*;
import javax.swing.*;
import javax.swing.JFrame;
import java.util.Map;
import java.util.HashMap;

import java.awt.*;

public class ManagerPanel extends JPanel{
	private static final int WIDTH = 1000;     //static = to avoid multiple copies, private = avoid other accidentally use  
	private static final int HEIGHT = 750;
	private static final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	
	//Instances Variable 
	private Map<String, Double> pricesMap; //<like python dictionary>
	
	private JPanel menuPanel;
	private JButton btnMain;

	// each page Panel
	private JPanel setPrices_panel;
	private JPanel staffPanel;
	private JPanel reportsPanel;
	private JPanel feedbackPanel;

	//backButton (for each panel)
	private JButton btnBackStaff;
	private JButton btnBackPrices;
	private JButton btnBackReports;
	private JButton btnBackFeedback;
	
	//Button  (menuPanel)
	private JButton btnPrice;
	private JButton btnViewStaff;
	private JButton btnReports;
	private JButton btnFeedback;
	private JButton btnLogout;
	
	
	
	
	public ManagerPanel() {     //mainPanel
		this.setLayout(null);
		this.setVisible(true);
		initializeComponents();
	}
	
	private void initializeComponents() {
		pricesMap = new HashMap<>();
		
		JLabel profileTitle  = new JLabel("Manager");
		profileTitle.setLocation(20, 20);
		profileTitle.setSize(150, 150);
		this.add(profileTitle);
		
		ImageIcon image = new ImageIcon("manager.png");
		JLabel imagelabel = new JLabel();
		imagelabel.setIcon(image);
		imagelabel.setBounds(400,300,232,232);
		this.add(imagelabel);
		
		//menu Panel settings 
		menuPanel = new JPanel();
		menuPanel.setLocation(20, 190);
		menuPanel.setSize(150, 500);    //or setBounds(20 x,190 y,150 width,500 height)
		menuPanel.setBackground(Color.lightGray);
		menuPanel.setLayout(null);
		this.add(menuPanel);
		
		btnViewStaff = new JButton("View Staff");
		btnViewStaff.setLocation(20, 20);
		btnViewStaff.setSize(110, 50);
		btnViewStaff.setBackground(Color.cyan);
		menuPanel.add(btnViewStaff);
		
		btnPrice = new JButton("Set Prices");
		btnPrice.setLocation(20, 90);
		btnPrice.setSize(110, 50);
		btnPrice.setBackground(Color.cyan);
		menuPanel.add(btnPrice);

		
		btnReports = new JButton("Analyzes Reports");
		btnReports.setLocation(20, 160);
		btnReports.setSize(110, 50);
		btnReports.setBackground(Color.cyan);
		menuPanel.add(btnReports);
		
		btnFeedback = new JButton("Feedback & comments");
		btnFeedback.setLocation(20, 230);
		btnFeedback.setSize(110, 110);
		btnFeedback.setBackground(Color.cyan);
		menuPanel.add(btnFeedback);
		
		btnLogout = new JButton("Logout");
		btnLogout.setLocation(20, 420);
		btnLogout.setSize(110, 50);
		btnLogout.setBackground(Color.red);
		menuPanel.add(btnLogout);
	
		//--------------------------------------------------------------------
		
		
		// -----------------------------------------Set Prices Panel--------------------------------------------------------------------
		setPrices_panel = new JPanel();
		setPrices_panel.setLayout(null);
		setPrices_panel.setLocation(20, 190);
		setPrices_panel.setSize(150, 500);
		          
		btnBackPrices = new JButton("Back to Main Menu");      //back to Main btn
		btnBackPrices.setBounds(20, 20, 180, 40);
		setPrices_panel.add(btnBackPrices);
		
		JLabel lblOilChange = new JLabel("Oil Change");    //Creates Label & TextField
		lblOilChange.setBounds(20,80,150,30);
		JLabel lblWheelAlignment = new JLabel("Wheel Alignment");
		lblWheelAlignment.setBounds(20,120,150,30);
		JLabel lblBrakeService = new JLabel("Brake Service");
		lblOilChange.setBounds(20,160,150,30);
		
		setPrices_panel.add(lblOilChange);
		setPrices_panel.add(lblWheelAlignment);
		setPrices_panel.add(lblBrakeService);
		
		JTextField tfOilChange = new JTextField();
		tfOilChange.setBounds(180, 80, 120, 30);
		JTextField tfWheelAlignment = new JTextField();
		tfWheelAlignment.setBounds(180, 120, 120, 30);
		JTextField tfBrakeService = new JTextField();
		tfBrakeService.setBounds(180, 160, 120, 30);
		
		setPrices_panel.add(tfOilChange);
		setPrices_panel.add(tfWheelAlignment);
		setPrices_panel.add(tfBrakeService);
		

		JButton btnSavePrice = new JButton("Save Prices");   //Save and Load Button
		btnSavePrice.addActionListener(e ->{
			pricesMap.clear(); //clear old prices
			pricesMap.put("Oil Change", Double.parseDouble(tfOilChange.getText()));
			pricesMap.put("Wheel Alignment",Double.parseDouble(tfWheelAlignment.getText()));  //side notes: tf = JTextField only return string so convert string("25.99") -> double number (25.99)
			pricesMap.put("Brake Service",Double.parseDouble(tfBrakeService.getText())); 
			
			
			FileManager.writePrices(pricesMap);
			JOptionPane.showMessageDialog(null, "Prices Saved!", "Success", 1); //pre-build popup from javax.swing.*
		});
		
		
		JButton btnLoadPrice = new JButton("Load Prices");
		btnLoadPrice.addActionListener(e -> {
			pricesMap = FileManager.readPrices(); //loads from file
			if (pricesMap == null) pricesMap = new HashMap<>(); 
			
			tfOilChange.setText(String.valueOf(pricesMap.getOrDefault("Oil Change", 0.0)));
		    tfWheelAlignment.setText(String.valueOf(pricesMap.getOrDefault("Wheel Alignment", 0.0)));
		    tfBrakeService.setText(String.valueOf(pricesMap.getOrDefault("Brake Service", 0.0)));
			
		    JOptionPane.showMessageDialog(null, "Prices Loaded!", "Success", 1);
		
		});
		
		setPrices_panel.add(tfOilChange);		
		
		btnSavePrice.setBounds(20, 220, 130, 40);
		btnLoadPrice.setBounds(170, 220, 130, 40);
		setPrices_panel.add(btnSavePrice);
		setPrices_panel.add(btnLoadPrice);
		
		
		
		
		
		
		
		
		
		
		
		// -----------------------------------------Set Staff panel -----------------------------------------
		staffPanel = new JPanel();
		staffPanel.setLayout(null);
		
		btnBackStaff = new JButton("Back to Main Menu");     //back to main btn
		btnBackStaff.setBounds(20,20,180,40);
		staffPanel.add(btnBackStaff);
		
		//Reports Panel
		reportsPanel = new JPanel();
		reportsPanel.setLayout(null);
		
		btnBackReports = new JButton("Back to Main Menu");    //back to main btn
		btnBackReports.setBounds(20, 20, 180, 40);
		reportsPanel.add(btnBackReports);

		//feedback Panel
		feedbackPanel = new JPanel();
		feedbackPanel.setLayout(null);
		
		btnBackFeedback = new JButton("Back to Main Menu");     //back to main btn
		btnBackFeedback.setBounds(20, 20, 180, 40);
		feedbackPanel.add(btnBackFeedback);
		
		
	}

	
	public static void main(String[] args) {
		JFrame frame = new JFrame("Manager");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		ManagerPanel panel1 = new ManagerPanel();   //ManagerPanel() is the constructor
		frame.setSize(panel1.WIDTH,panel1.HEIGHT);
		
		
	
		//2)
		CardLayout cardLayout = new CardLayout();   //TV too add how many channel it has 
		JPanel container = new JPanel(cardLayout);
		
	
		
		
		
		// Create main (Panel 1) from constructor
		
		
		
		container.add(panel1, "Main"); 
		container.add(panel1.staffPanel, "Staff");
		container.add(panel1.setPrices_panel, "Prices");
		container.add(panel1.reportsPanel, "Reports");
		container.add(panel1.feedbackPanel, "Feedback");
		
		//container back Main menu
	
	
		
		//add action
		panel1.btnBackStaff.addActionListener(e -> cardLayout.show(container, "Main"));
		panel1.btnBackPrices.addActionListener(e -> cardLayout.show(container, "Main")); 
		panel1.btnBackReports.addActionListener(e -> cardLayout.show(container, "Main")); 
		panel1.btnBackFeedback.addActionListener(e -> cardLayout.show(container, "Main")); 
		
		
		//add action
		panel1.btnViewStaff.addActionListener(e -> cardLayout.show(container, "Staff"));
		panel1.btnPrice.addActionListener(e -> cardLayout.show(container, "Prices"));
		panel1.btnReports.addActionListener(e -> cardLayout.show(container, "Reports"));
		panel1.btnFeedback.addActionListener(e -> cardLayout.show(container, "Feedback"));
		

		
		//
		

		frame.add(container);
		frame.setVisible(true);
	

		
		
	

	}
	
	
	
	
}
