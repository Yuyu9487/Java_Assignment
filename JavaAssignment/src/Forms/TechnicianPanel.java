package Forms;

import java.awt.*;
import javax.swing.*;

public class TechnicianPanel  extends JPanel {
	final int WIDTH = 1000;
	final int HEIGHT = 750;
	final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 24);
	
	public TechnicianPanel() {
		this.setSize(WIDTH, HEIGHT);
		this.setLayout(null);
		initializeComponets();
	}

	public static void main(String[] args) {
		JFrame window = new JFrame();
		TechnicianPanel technicianPanel = new TechnicianPanel();
		window.setTitle("Technician");
		window.setSize(1000, 750);
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setVisible(true);
		window.setLayout(null);
		window.add(technicianPanel);
		technicianPanel.setVisible(true);
	}
	
	public void initializeComponets() {}
}