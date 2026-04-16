package Forms;
import Classes.*;
import javax.swing.*;
import javax.swing.JFrame;

import java.awt.*;

public class ManagerPanel extends JPanel{
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	private JPanel menuPanel;
	private JButton profileButton;
	private JPanel secondPanel;
	private JButton second;
	private JTextField textfield;
	
	
	
	public ManagerPanel() {     //mainPanel
		this.setLayout(null);
		this.setVisible(true);
		initializeComponets();
	}
	
	public void initializeComponets() {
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
		menuPanel.setSize(150, 500);
		menuPanel.setBackground(Color.lightGray);
		menuPanel.setLayout(null);
		this.add(menuPanel);
		
		profileButton = new JButton("View Staff");
		profileButton.setLocation(20, 20);
		profileButton.setSize(110, 50);
		profileButton.setBackground(Color.cyan);
		menuPanel.add(profileButton);
		
		profileButton = new JButton("Set Prices");
		profileButton.setLocation(20, 90);
		profileButton.setSize(110, 50);
		profileButton.setBackground(Color.cyan);
		menuPanel.add(profileButton);
		
		profileButton = new JButton("Analyzes Reports");
		profileButton.setLocation(20, 160);
		profileButton.setSize(110, 50);
		profileButton.setBackground(Color.cyan);
		menuPanel.add(profileButton);
		
		profileButton = new JButton("Feedback & comments");
		profileButton.setLocation(20, 230);
		profileButton.setSize(110, 110);
		profileButton.setBackground(Color.cyan);
		menuPanel.add(profileButton);
		
		profileButton = new JButton("Logout");
		profileButton.setLocation(20, 420);
		profileButton.setSize(110, 50);
		profileButton.setBackground(Color.red);
		menuPanel.add(profileButton);
		
		second = new JButton("Go to PANEL 2");
		second.setBounds(50,420,100,100);
		second.setLocation(400,500);
		this.add(second);
		
	
		
		
	
		
	}

	public class SecondPanel extends JPanel{
		
	}
	
	public static void main(String[] args) {
		JFrame frame = new JFrame("Manager");
		frame.setTitle("Manager");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		CardLayout cardLayout = new CardLayout();
		JPanel container = new JPanel(cardLayout);
		
		// Create main (Panel 1) from constructor
		ManagerPanel panel1 = new ManagerPanel();   //ManagerPanel() is the constructor
		frame.setSize(panel1.WIDTH,panel1.HEIGHT);
		frame.add(panel1);
		frame.setVisible(true);
		
		
		//Panel2
		JPanel panel2 = new JPanel();
		panel2.setBackground(Color.cyan);
		panel2.setLayout(null);
		
		JButton back = new JButton("Back to Main Panel");
		back.setBounds(400,300,200,50);
		panel2.add(back);
		
		JLabel label2 = new JLabel("This is Panel2");
		label2.setBounds(400,300,150,50);
		panel2.add(label2);
		
	
		
		//
		container.add(panel1,"panel1");
		container.add(panel2,"panel2");
		
		cardLayout.show(container, "panel1");
		
		//Button Actions
		panel1.second.addActionListener(e -> cardLayout.show(container, "panel2"));
		back.addActionListener(e -> cardLayout.show(container, "panel1"));
		
		frame.add(container);
	
		
		
		
		
		
		
		
		
	
		
		//JFrame frame2 = new JFrame("Frame 2");
		//frame2.setSize(300,200);
		//frame2.setVisible(true);

		

	}
	
	
	
	
}
