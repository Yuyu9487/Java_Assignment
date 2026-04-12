package Forms;

import javax.swing.*;
import java.awt.*;

public class ManagerPanel extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	public ManagerPanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
	}

	public static void main(String[] args) {
		JFrame window = new JFrame();
		ManagerPanel managerPanel = new ManagerPanel();
		window.setTitle("Manager");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(managerPanel);
		managerPanel.setVisible(true);
	}
	
	public void initializeComponets() {}
}
