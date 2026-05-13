package Forms;
import Classes.*;
import javax.swing.*;
import javax.swing.JFrame;

import java.awt.*;

public class ManagerPanel extends JPanel{
	private static final int WIDTH = 1000;     //static = to avoid multiple copies, private = avoid other accidentally use  
	private static final int HEIGHT = 750;
	private static final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	private JPanel menuPanel;
	private JButton btnNext;
	private JButton btnMain;

	//Panel
	private JPanel setPrices_panel;
	private JPanel staffPanel;
	private JPanel reportsPanel;
	private JPanel feedbackPanel;

	//backButton
	private JButton btnBackStaff;
	private JButton btnBackPrices;
	private JButton btnBackReports;
	private JButton btnBackFeedback;
	
	//Button 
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
		
		JLabel profileTitle  = new JLabel("Manager");
		profileTitle.setLocation(20, 20);
		profileTitle.setSize(150, 150);
		this.add(profileTitle);
		
		ImageIcon image = new ImageIcon("manager.png");
		JLabel imagelabel = new JLabel();
		imagelabel.setIcon(image);
		imagelabel.setBounds(400,300,232,232);
		this.add(imagelabel);
		
		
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
		
		btnNext = new JButton("Go to PANEL 2");
		btnNext.setSize(100,100);
		btnNext.setLocation(50,420);
		this.add(btnNext);
		

		//backButton
		btnBackStaff = new JButton("Back to Main Menu");
		btnBackStaff.setBounds(20,20,180,40);
		
		//Panel
		setPrices_panel = new JPanel();
		setPrices_panel.setLayout(null);
		setPrices_panel.setLocation(20, 190);
		setPrices_panel.setSize(150, 500);
		           //btn
		btnBackPrices = new JButton("Back to Main Menu");
		btnBackPrices.setBounds(20, 20, 180, 40);
		setPrices_panel.add(btnBackPrices);
		
		
		staffPanel = new JPanel();
		staffPanel.setLayout(null);
		staffPanel.add(btnBackStaff);
		
		reportsPanel = new JPanel();
		reportsPanel.setLayout(null);

		          //btn
		btnBackReports = new JButton("Back to Main Menu");
		btnBackReports.setBounds(20, 20, 180, 40);
		reportsPanel.add(btnBackReports);

		feedbackPanel = new JPanel();
		feedbackPanel.setLayout(null);
		    //btn
		btnBackFeedback = new JButton("Back to Main Menu");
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
