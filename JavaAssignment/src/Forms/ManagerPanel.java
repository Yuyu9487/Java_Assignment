package Forms;

import javax.swing.*;
import javax.swing.JFrame;

import java.awt.*;

public class ManagerPanel extends JPanel{
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	private JPanel menuPanel;
	private JButton profileButton;
	private JButton logoutButton;
	private JLabel profileTitile;
	private JButton second;
	
	
	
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
		
		second = new JButton("Set Price");
		second.setLocation(80,500);
		this.add(second);
	
		
	}

	public class SecondPanel extends JPanel{
		
	}
	
	public static void main(String[] args) {
		ManagerPanel panel = new ManagerPanel();
		JPanel panel2 = new JPanel();
		
		JFrame frame = new JFrame("Manager");
		frame.setSize(panel.WIDTH,panel.HEIGHT);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.add(panel);
		frame.setVisible(true);
		
		//Panel2
		panel.setLayout(null);
		panel2.setBackground(Color.cyan);
		
		
		
		
	
		
		//JFrame frame2 = new JFrame("Frame 2");
		//frame2.setSize(300,200);
		//frame2.setVisible(true);

		

	}
	
	
	
	
}
