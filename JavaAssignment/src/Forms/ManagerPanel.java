package Forms;
import Classes.*;
import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;

//HashMap
import java.util.Map;
import java.util.HashMap;

import java.awt.*;
import java.util.List;
import java.util.ArrayList;


public class ManagerPanel extends JPanel{
	private static final int WIDTH = 1500;     //static = to avoid multiple copies, private = avoid other accidentally use  
	private static final int HEIGHT = 750;
	private static final Font Tittle_Font = new Font("Serif", Font.PLAIN, 24);
	private static final Color colour = Color.lightGray;
	private static final Color BACKGROUND_COLOR = new Color(240, 248, 255); // light blue
	private static final Color MENUPANEL_COLOR = new Color(210, 228, 245);      // darker blue for panels
	private static final Color SKY_BLUE = new Color(135, 206, 235);         // buttons
	private static final Color BUTTON_COLOR = new Color(220, 255, 255);     // general buttons
	
	
	// ===================== COLOR PALETTE =====================
	private static final Color PRIMARY   = new Color(70, 130, 180);  // Steel Blue
	private static final Color LIGHT     = new Color(173, 216, 230); // Light Blue
	private static final Color BG        = new Color(240, 248, 255); // Alice Blue
	private static final Color STRIPE    = new Color(224, 240, 255); // Soft Blue
	private static final Color BORDER    = new Color(176, 196, 222); // Light Steel Blue
	
	//Instances Variable 
	private Map<String, Double> pricesMap; //<like python dictionary>
	
	private JPanel menuPanel;
	private JButton btnMain;

	// each page Panel
	private JPanel setPrices_panel;
	private JPanel staffPanel;
	private JPanel reportsPanel;
	private JPanel feedbackPanel;
	private JPanel contentPanel;
	private JPanel Profile;
	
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
	private JButton btnProfile;
	
	private ImageIcon menuImage;
	private JLabel menuImageLabel;
	
	
	
	
	
	
	public ManagerPanel(User manager) {     //mainPanel
		JFrame window = new JFrame();
	    window.setTitle("Manager");
	    window.setSize(WIDTH, HEIGHT);
	    window.setResizable(false);
	    window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    window.setLayout(null);

	    this.setLayout(null);
	    this.setBounds(0, 0, WIDTH, HEIGHT);
		initializeComponents(manager);
		
		 window.add(this);
		 window.setVisible(true);
	}
	
	private void initializeComponents(User Manager) {
		pricesMap = new HashMap<>();
		
		CardLayout contentLayout = new CardLayout(); 
		contentPanel = new JPanel(contentLayout);
		contentPanel.setBounds(190, 0, WIDTH - 190, HEIGHT);
		this.add(contentPanel);
				
		
				
		menuImage = new ImageIcon();
		menuImageLabel = new JLabel();
		menuImageLabel.setBounds(20, 20, 150, 150);
		FileManager.loadLabelImages("src/Images/logo.png", menuImage, menuImageLabel);
		this.add(menuImageLabel);
		
		this.setBackground(BACKGROUND_COLOR);
		
		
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
		menuPanel.setBackground(MENUPANEL_COLOR);
		this.add(menuPanel);
		
		
		
		
		
		btnViewStaff = new JButton("View Staff");
		btnViewStaff.setLocation(20, 350);
		btnViewStaff.setSize(110, 50);
		btnViewStaff.setBackground(BUTTON_COLOR);
		menuPanel.add(btnViewStaff);
		
		btnPrice = new JButton("Set Prices");
		btnPrice.setLocation(20, 90);
		btnPrice.setSize(110, 50);
		btnPrice.setBackground(BUTTON_COLOR);
		menuPanel.add(btnPrice);

		btnReports = new JButton("<html><center>Analyzes<br>Reports</center></html>");
		btnReports.setLocation(20, 160);
		btnReports.setSize(110, 60);  // ⬅ just increase height for 2 lines
		btnReports.setFont(new Font("Serif", Font.BOLD, 12));
		btnReports.setBackground(BUTTON_COLOR);
		menuPanel.add(btnReports);
		
		
		btnFeedback = new JButton("<html><center>Feedback<br>&<br>comments</center><html>");
		btnFeedback.setLocation(20, 230);
		btnFeedback.setSize(110, 110);
		btnFeedback.setFont(new Font("Serif", Font.BOLD, 14));
		btnFeedback.setBackground(BUTTON_COLOR);
		menuPanel.add(btnFeedback);
		
		btnLogout = new JButton("Logout");
		btnLogout.setLocation(20, 420);
		btnLogout.setSize(110, 50);
		btnLogout.setBackground(BUTTON_COLOR);
		menuPanel.add(btnLogout);
		
		btnProfile = new JButton("Profile");
		btnProfile.setBounds(20, 30,110,50);
		btnProfile.setBackground(BUTTON_COLOR);
		
		menuPanel.add(btnProfile);
		
		
		// ----------------------------------------- Logout --------------------------------------------------------------------
		btnLogout.addActionListener(e -> {
		    int confirm = JOptionPane.showConfirmDialog(null, 
		        "Are you sure you want to logout?", 
		        "Logout", 
		        JOptionPane.YES_NO_OPTION);
		    
		    if (confirm == JOptionPane.YES_OPTION) {
		        // open HomePanel (login screen)
		        new HomePanel();
		        // close the Manager window
		        JFrame window = (JFrame) SwingUtilities.getWindowAncestor(this);
		        window.dispose();
		    }
		});
		
		// ----------------------------------------- Profile  --------------------------------------------------------------------
	
		// ----------------------------------------- Profile Panel --------------------------------------------------------------------
		Profile = new JPanel();
		Profile.setLayout(null);
		Profile.setBackground(BG);

		// === Gradient Header Banner ===
		JPanel profileHeader = new JPanel() {
		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        Graphics2D g2 = (Graphics2D) g;
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        GradientPaint gp = new GradientPaint(0, 0, PRIMARY, getWidth(), 0, LIGHT);
		        g2.setPaint(gp);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
		    }
		};
		profileHeader.setLayout(null);
		profileHeader.setBounds(20, 20, 560, 80);
		profileHeader.setOpaque(false);
		Profile.add(profileHeader);

		JLabel profileIcon = new JLabel("👤");
		profileIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
		profileIcon.setBounds(16, 12, 50, 50);
		profileHeader.add(profileIcon);

		JLabel profileHeaderTitle = new JLabel("Manager Profile");
		profileHeaderTitle.setFont(new Font("Georgia", Font.BOLD, 22));
		profileHeaderTitle.setForeground(Color.WHITE);
		profileHeaderTitle.setBounds(65, 10, 300, 32);
		profileHeader.add(profileHeaderTitle);

		JLabel profileHeaderSub = new JLabel("Your account information");
		profileHeaderSub.setFont(new Font("Georgia", Font.ITALIC, 13));
		profileHeaderSub.setForeground(LIGHT);
		profileHeaderSub.setBounds(65, 44, 300, 22);
		profileHeader.add(profileHeaderSub);

		// === Profile Card ===
		JPanel profileCard = new JPanel(null) {
		    @Override
		    protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        g2.setColor(Color.WHITE);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
		        g2.setColor(BORDER);
		        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
		        g2.dispose();
		    }
		};
		profileCard.setOpaque(false);
		profileCard.setBounds(20, 120, 560, 530);
		Profile.add(profileCard);

		// === Load Images ===
		ImageIcon img1 = new ImageIcon("src/Images/cute.jpg");
		ImageIcon img2 = new ImageIcon("src/Images/just incase u need it.jpg");
		Image scaled1 = img1.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
		Image scaled2 = img2.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);

		// === Circular-looking picture label ===
		JLabel picLabel = new JLabel(new ImageIcon(scaled1));
		picLabel.setBounds(200, 30, 150, 150);
		picLabel.setBorder(BorderFactory.createLineBorder(PRIMARY, 3));
		profileCard.add(picLabel);

		// === Manager Name under picture ===
		JLabel lblManagerName = new JLabel(Manager.GetName(), SwingConstants.CENTER);
		lblManagerName.setFont(new Font("Georgia", Font.BOLD, 20));
		lblManagerName.setForeground(PRIMARY);
		lblManagerName.setBounds(100, 190, 360, 30);
		profileCard.add(lblManagerName);

		JLabel lblManagerRole = new JLabel(Manager.GetRole(), SwingConstants.CENTER);
		lblManagerRole.setFont(new Font("Georgia", Font.ITALIC, 14));
		lblManagerRole.setForeground(Color.GRAY);
		lblManagerRole.setBounds(100, 220, 360, 24);
		profileCard.add(lblManagerRole);

		// === Divider ===
		JSeparator profileDivider = new JSeparator();
		profileDivider.setBounds(30, 258, 500, 2);
		profileDivider.setForeground(BORDER);
		profileCard.add(profileDivider);

		// === Info Rows ===
		String[] infoIcons  = {"🪪", "📧", "📞"};
		String[] infoLabels = {"ID", "Email", "Contact"};
		String[] infoValues = {
		    String.valueOf(Manager.GetId()),
		    Manager.GetEmail(),
		    Manager.GetContact()
		};

		for (int i = 0; i < 3; i++) {
		    int y = 275 + i * 60;

		    JPanel rowStripe = new JPanel() {
		        @Override protected void paintComponent(Graphics g) {
		            g.setColor(STRIPE);
		            ((Graphics2D)g).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		            ((Graphics2D)g).fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
		        }
		    };
		    rowStripe.setLayout(null);
		    rowStripe.setOpaque(false);
		    rowStripe.setBounds(20, y, 520, 44);
		    profileCard.add(rowStripe);

		    JLabel iconLbl = new JLabel(infoIcons[i]);
		    iconLbl.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
		    iconLbl.setBounds(10, 10, 30, 24);
		    rowStripe.add(iconLbl);

		    JLabel keyLbl = new JLabel(infoLabels[i] + ":");
		    keyLbl.setFont(new Font("Georgia", Font.BOLD, 14));
		    keyLbl.setForeground(PRIMARY);
		    keyLbl.setBounds(45, 10, 100, 24);
		    rowStripe.add(keyLbl);

		    JLabel valLbl = new JLabel(infoValues[i]);
		    valLbl.setFont(new Font("Georgia", Font.PLAIN, 14));
		    valLbl.setForeground(Color.DARK_GRAY);
		    valLbl.setBounds(160, 10, 340, 24);
		    rowStripe.add(valLbl);
		}

		// === Switch Picture Button ===
		boolean[] showingFirst = {true};

		JButton btnSwitch = new JButton("🔄  Switch Picture") {
		    @Override
		    protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        GradientPaint gp = new GradientPaint(0, 0, PRIMARY, getWidth(), 0, LIGHT);
		        g2.setPaint(gp);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
		        g2.dispose();
		        super.paintComponent(g);
		    }
		};
		btnSwitch.setBounds(175, 460, 200, 44);
		btnSwitch.setFont(new Font("Georgia", Font.BOLD, 14));
		btnSwitch.setForeground(Color.WHITE);
		btnSwitch.setContentAreaFilled(false);
		btnSwitch.setBorderPainted(false);
		btnSwitch.setFocusPainted(false);
		btnSwitch.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		profileCard.add(btnSwitch);

		// === Switch Logic ===
		btnSwitch.addActionListener(e -> {
		    if (showingFirst[0]) {
		        picLabel.setIcon(new ImageIcon(scaled2));
		    } else {
		        picLabel.setIcon(new ImageIcon(scaled1));
		    }
		    showingFirst[0] = !showingFirst[0];
		});
		
		
		
		
		
		
		
		
		
		// -----------------------------------------Set Prices Panel--------------------------------------------------------------------
		
		setPrices_panel = new JPanel();
		setPrices_panel.setLayout(null);
		setPrices_panel.setName("Set Price Panel");
		setPrices_panel.setBackground(BG);
		 
		// === Gradient Header Banner ===
		JPanel headerBanner = new JPanel() {
		    @Override
		    protected void paintComponent(Graphics g) {
		        super.paintComponent(g);
		        Graphics2D g2 = (Graphics2D) g;
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        GradientPaint gp = new GradientPaint(0, 0, PRIMARY, getWidth(), 0, LIGHT);
		        g2.setPaint(gp);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
		    }
		};
		headerBanner.setLayout(null);
		headerBanner.setBounds(20, 20, 560, 80);
		headerBanner.setOpaque(false);
		setPrices_panel.add(headerBanner);
		 
		JLabel iconLabel = new JLabel("💰");
		iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
		iconLabel.setBounds(16, 12, 50, 50);
		headerBanner.add(iconLabel);
		 
		JLabel PricesTittle = new JLabel("Service Price Management");
		PricesTittle.setFont(new Font("Georgia", Font.BOLD, 22));
		PricesTittle.setForeground(Color.WHITE);
		PricesTittle.setBounds(65, 10, 400, 32);
		headerBanner.add(PricesTittle);
		 
		JLabel subTitle = new JLabel("Configure pricing for all service categories");
		subTitle.setFont(new Font("Georgia", Font.ITALIC, 13));
		subTitle.setForeground(LIGHT);
		subTitle.setBounds(65, 44, 400, 22);
		headerBanner.add(subTitle);
		 
		// === Tab Bar ===
		JPanel tabBar = new JPanel(null);
		tabBar.setBounds(20, 115, 560, 44);
		tabBar.setBackground(STRIPE);
		tabBar.setBorder(BorderFactory.createLineBorder(BORDER, 1));
		setPrices_panel.add(tabBar);
		 
		JLabel tabNormal = new JLabel("💎 Normal Service", SwingConstants.CENTER);
		tabNormal.setBounds(0, 0, 280, 44);
		tabNormal.setFont(new Font("Georgia", Font.BOLD, 14));
		tabNormal.setOpaque(true);
		tabNormal.setBackground(PRIMARY);
		tabNormal.setForeground(Color.WHITE);
		tabNormal.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		tabBar.add(tabNormal);
		 
		JLabel tabMajor = new JLabel(" 🏎️ Major Service", SwingConstants.CENTER);
		tabMajor.setBounds(280, 0, 280, 44);
		tabMajor.setFont(new Font("Georgia", Font.BOLD, 14));
		tabMajor.setOpaque(true);
		tabMajor.setBackground(STRIPE);
		tabMajor.setForeground(PRIMARY);
		tabMajor.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		tabBar.add(tabMajor);
		 
		// Normal Card
		JPanel normalContent = new JPanel(null) {
		    @Override
		    protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        g2.setColor(Color.WHITE);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
		        g2.setColor(BORDER);
		        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
		        g2.dispose();
		    }
		};
		normalContent.setOpaque(false);
		normalContent.setBounds(20, 170, 560, 200);
		setPrices_panel.add(normalContent);
		 
		// Major Card
		JPanel majorContent = new JPanel(null) {
		    @Override
		    protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        g2.setColor(Color.WHITE);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 18, 18);
		        g2.setColor(BORDER);
		        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 18, 18);
		        g2.dispose();
		    }
		};
		majorContent.setOpaque(false);
		majorContent.setBounds(20, 170, 560, 200);
		majorContent.setVisible(false);
		setPrices_panel.add(majorContent);
		 
		// === Row helper styling ===
		Color labelColor = PRIMARY;
		Color rmColor    = PRIMARY;
		Font  labelFont  = new Font("Georgia", Font.BOLD, 14);
		Font  fieldFont  = new Font("Consolas", Font.PLAIN, 14);
		 
		// Normal Services rows
		String[] normalLabels = {"Oil Change", "Wheel Alignment", "Brake Service"};
		JTextField tfOilChange       = new JTextField();
		JTextField tfWheelAlignment  = new JTextField();
		JTextField tfBrakeService    = new JTextField();
		JTextField[] normalFields    = {tfOilChange, tfWheelAlignment, tfBrakeService};
		String[] normalIcons         = {"🛢", "🔄", "🛑"};
		 
		for (int i = 0; i < 3; i++) {
		    int y = 22 + i * 55;
		 
		    JPanel rowStripe = new JPanel() {
		        @Override protected void paintComponent(Graphics g) {
		            g.setColor(STRIPE);
		            g.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
		        }
		    };
		    rowStripe.setLayout(null);
		    rowStripe.setOpaque(false);
		    rowStripe.setBounds(12, y, 534, 44);
		    normalContent.add(rowStripe);
		 
		    JLabel icon = new JLabel(normalIcons[i]);
		    icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
		    icon.setBounds(8, 10, 30, 24);
		    rowStripe.add(icon);
		 
		    JLabel lbl = new JLabel(normalLabels[i]);
		    lbl.setFont(labelFont);
		    lbl.setForeground(labelColor);
		    lbl.setBounds(42, 10, 180, 24);
		    rowStripe.add(lbl);
		 
		    JLabel rm = new JLabel("RM");
		    rm.setFont(new Font("Georgia", Font.BOLD, 13));
		    rm.setForeground(rmColor);
		    rm.setBounds(318, 10, 30, 24);
		    rowStripe.add(rm);
		 
		    normalFields[i].setFont(fieldFont);
		    normalFields[i].setBounds(350, 8, 160, 28);
		    normalFields[i].setBorder(BorderFactory.createCompoundBorder(
		        BorderFactory.createLineBorder(BORDER, 1),
		        BorderFactory.createEmptyBorder(2, 8, 2, 8)));
		    normalFields[i].setBackground(Color.WHITE);
		    rowStripe.add(normalFields[i]);
		}
		 
		// Major Services rows
		String[] majorLabels  = {"Engine Repair", "Suspension Adjustment", "Air Conditioning"};
		JTextField tfEngine          = new JTextField();
		JTextField tfSuspension      = new JTextField();
		JTextField tfAirConditioning = new JTextField();
		JTextField[] majorFields     = {tfEngine, tfSuspension, tfAirConditioning};
		String[] majorIcons          = {"🔩", "🚗", "❄️"};
		 
		for (int i = 0; i < 3; i++) {
		    int y = 22 + i * 55;
		 
		    JPanel rowStripe = new JPanel() {
		        @Override protected void paintComponent(Graphics g) {
		            g.setColor(STRIPE);
		            g.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
		        }
		    };
		    rowStripe.setLayout(null);
		    rowStripe.setOpaque(false);
		    rowStripe.setBounds(12, y, 534, 44);
		    majorContent.add(rowStripe);
		 
		    JLabel icon = new JLabel(majorIcons[i]);
		    icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
		    icon.setBounds(8, 10, 30, 24);
		    rowStripe.add(icon);
		 
		    JLabel lbl = new JLabel(majorLabels[i]);
		    lbl.setFont(labelFont);
		    lbl.setForeground(labelColor);
		    lbl.setBounds(42, 10, 200, 24);
		    rowStripe.add(lbl);
		 
		    JLabel rm = new JLabel("RM");
		    rm.setFont(new Font("Georgia", Font.BOLD, 13));
		    rm.setForeground(rmColor);
		    rm.setBounds(318, 10, 30, 24);
		    rowStripe.add(rm);
		 
		    majorFields[i].setFont(fieldFont);
		    majorFields[i].setBounds(350, 8, 160, 28);
		    majorFields[i].setBorder(BorderFactory.createCompoundBorder(
		        BorderFactory.createLineBorder(BORDER, 1),
		        BorderFactory.createEmptyBorder(2, 8, 2, 8)));
		    majorFields[i].setBackground(Color.WHITE);
		    rowStripe.add(majorFields[i]);
		}
		 
		// === Tab Switch Logic ===
		tabNormal.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mouseClicked(java.awt.event.MouseEvent e) {
		        normalContent.setVisible(true);
		        majorContent.setVisible(false);
		        tabNormal.setBackground(PRIMARY);
		        tabNormal.setForeground(Color.WHITE);
		        tabMajor.setBackground(STRIPE);
		        tabMajor.setForeground(PRIMARY);
		    }
		});
		tabMajor.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mouseClicked(java.awt.event.MouseEvent e) {
		        majorContent.setVisible(true);
		        normalContent.setVisible(false);
		        tabMajor.setBackground(PRIMARY);
		        tabMajor.setForeground(Color.WHITE);
		        tabNormal.setBackground(STRIPE);
		        tabNormal.setForeground(PRIMARY);
		    }
		});
		 
		// === Divider ===
		JSeparator divider = new JSeparator();
		divider.setBounds(20, 385, 560, 2);
		divider.setForeground(BORDER);
		setPrices_panel.add(divider);
		 
		// === Load Prices Runnable ===
		Runnable loadPrices = () -> {
		    try {
		        Service service = FileManager.readLastService();
		        if (service == null) return;
		        tfOilChange.setText(String.valueOf(service.getOilChange()));
		        tfWheelAlignment.setText(String.valueOf(service.getWheelAlignment()));
		        tfBrakeService.setText(String.valueOf(service.getBrakeService()));
		        tfEngine.setText(String.valueOf(service.getengineRepair()));
		        tfSuspension.setText(String.valueOf(service.getSuspensionAdjustment()));
		        tfAirConditioning.setText(String.valueOf(service.getAirConditioning()));
		    } catch (Exception ex) {
		        JOptionPane.showMessageDialog(null, "Failed to reload prices.", "Error", JOptionPane.ERROR_MESSAGE);
		    }
		};
		 
		// === Save Button (styled) ===
		JButton btnSaveNormal = new JButton("💾  Save Prices") {
		    @Override protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        GradientPaint gp = new GradientPaint(0, 0, PRIMARY, getWidth(), 0, LIGHT);
		        g2.setPaint(gp);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
		        g2.dispose();
		        super.paintComponent(g);
		    }
		};
		btnSaveNormal.setBounds(20, 400, 160, 44);
		btnSaveNormal.setFont(new Font("Georgia", Font.BOLD, 14));
		btnSaveNormal.setForeground(Color.WHITE);
		btnSaveNormal.setContentAreaFilled(false);
		btnSaveNormal.setBorderPainted(false);
		btnSaveNormal.setFocusPainted(false);
		btnSaveNormal.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnSaveNormal.addActionListener(e -> {
		    try {
		        Service service = FileManager.readLastService();
		        service.setOilChange(Double.parseDouble(tfOilChange.getText()));
		        service.setWheelAlignment(Double.parseDouble(tfWheelAlignment.getText()));
		        service.setBrakeService(Double.parseDouble(tfBrakeService.getText()));
		        service.setengineRepair(Double.parseDouble(tfEngine.getText()));
		        service.setSuspensionAdjustment(Double.parseDouble(tfSuspension.getText()));
		        service.setAirConditioning(Double.parseDouble(tfAirConditioning.getText()));
		        FileManager.writeSerives(service);
		        JOptionPane.showMessageDialog(null, "Prices Saved!", "Success", 1);
		        loadPrices.run();
		    } catch (Exception ex) {
		        JOptionPane.showMessageDialog(null, "Please enter valid numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
		    }
		});
		setPrices_panel.add(btnSaveNormal);
		 
		// === Load Button (styled) ===
		JButton btnLoadNormal = new JButton("📂  Load Prices") {
		    @Override protected void paintComponent(Graphics g) {
		        Graphics2D g2 = (Graphics2D) g.create();
		        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		        g2.setColor(Color.WHITE);
		        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
		        g2.setColor(PRIMARY);
		        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
		        g2.dispose();
		        super.paintComponent(g);
		    }
		};
		btnLoadNormal.setBounds(200, 400, 160, 44);
		btnLoadNormal.setFont(new Font("Georgia", Font.BOLD, 14));
		btnLoadNormal.setForeground(PRIMARY);
		btnLoadNormal.setContentAreaFilled(false);
		btnLoadNormal.setBorderPainted(false);
		btnLoadNormal.setFocusPainted(false);
		btnLoadNormal.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnLoadNormal.addActionListener(e -> {
		    try {
		        Service service = FileManager.readLastService();
		        if (service == null) JOptionPane.showMessageDialog(null, "No data found");
		        tfOilChange.setText(String.valueOf(service.getOilChange()));
		        tfWheelAlignment.setText(String.valueOf(service.getWheelAlignment()));
		        tfBrakeService.setText(String.valueOf(service.getBrakeService()));
		        tfEngine.setText(String.valueOf(service.getengineRepair()));
		        tfSuspension.setText(String.valueOf(service.getSuspensionAdjustment()));
		        tfAirConditioning.setText(String.valueOf(service.getAirConditioning()));
		        JOptionPane.showMessageDialog(null, "Prices Loaded!", "Success", 1);
		    } catch (Exception ex) {
		        JOptionPane.showMessageDialog(null, "Failed to load prices.", "Error", JOptionPane.ERROR_MESSAGE);
		    }
		});
		setPrices_panel.add(btnLoadNormal);

		
	
	
		contentPanel.add(Profile, "Profile");

		btnProfile.addActionListener(e -> contentLayout.show(contentPanel, "Profile"));
		
		
		
		
		
		
	// ---------------------------------------------------------- View Staff Panel -------------------------------------------------------------
	staffPanel = new JPanel();
	staffPanel.setLayout(null);
	staffPanel.setSize(1000, 1000);
	staffPanel.setBackground(new Color(240, 248, 255));
	staffPanel.setBackground(BACKGROUND_COLOR);

	// Title
	JLabel staffTitle = new JLabel("Staff Management");
	staffTitle.setFont(Tittle_Font);
	staffTitle.setBounds(20, 20, 300, 35);
	staffPanel.add(staffTitle);

	// ── Filter Row ──
	JLabel lblFilter = new JLabel("Filter:");
	lblFilter.setFont(new Font("Serif", Font.PLAIN, 14));
	lblFilter.setBounds(20, 70, 50, 28);
	staffPanel.add(lblFilter);

	String[] roles = {"All Staff", "Manager", "Counter Staff", "Technician"};
	JComboBox<String> roleFilter = new JComboBox<>(roles);
	roleFilter.setFont(new Font("Serif", Font.PLAIN, 14));
	roleFilter.setBounds(75, 70, 160, 28);
	staffPanel.add(roleFilter);

	JButton btnFilter = new JButton("Filter");
	btnFilter.setBounds(245, 70, 80, 28);
	btnFilter.setForeground(Color.WHITE);
	FileManager.addHoverEffect(btnFilter, new Color(100, 149, 237));
	staffPanel.add(btnFilter);

	// Add Staff button (top right)
	JButton btnAddStaff = new JButton("+ Add Staff");
	btnAddStaff.setBounds(630, 65, 130, 35);
	btnAddStaff.setForeground(Color.WHITE);
	btnAddStaff.setOpaque(false);
	FileManager.addHoverEffect(btnAddStaff, Color.MAGENTA);
	staffPanel.add(btnAddStaff);

	// ── Table ──
	String[] columns = {"ID", "Name", "Email", "Contact", "Role"};
	DefaultTableModel staffTableModel = new DefaultTableModel(columns, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};

	JTable staffTable = new JTable(staffTableModel);
	staffTable.setFont(new Font("Serif", Font.PLAIN, 14));
	staffTable.setRowHeight(28);
	staffTable.getTableHeader().setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	staffTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	staffTable.getColumnModel().getColumn(0).setMaxWidth(50);
	staffTable.setBackground(Color.WHITE);
	staffTable.setGridColor(new Color(200, 220, 240));

	
	JScrollPane scroll = new JScrollPane(staffTable);
	scroll.setBounds(20, 110, 950, 450);
	staffPanel.add(scroll);

	// ── Edit / Delete buttons ──
	JButton btnEditStaff = new JButton("Edit Selected");
	btnEditStaff.setBounds(20, 575, 140, 38);
	btnEditStaff.setForeground(Color.WHITE);
	FileManager.addHoverEffect(btnEditStaff, new Color(100, 149, 237));
	staffPanel.add(btnEditStaff);

	JButton btnDeleteStaff = new JButton("Delete Selected");
	btnDeleteStaff.setBounds(175, 575, 150, 38);
	btnDeleteStaff.setForeground(Color.WHITE);
	FileManager.addHoverEffect(btnDeleteStaff, new Color(220, 53, 69));
	staffPanel.add(btnDeleteStaff);

	// ── Helper: load table ──
	Runnable refreshTable = () -> {
	    staffTableModel.setRowCount(0); //avoid duplication, clear all row before adding
	    List<User> users = FileManager.readUsers();       // ⬅ FileManager
	    if (users == null) return;
	    String selected = (String) roleFilter.getSelectedItem(); // we put (String here cause 'getSelectedItem()' is a old 
	    for (User u : users) {
	        int role = u.GetRoleIndex();
	        if (role == User.Customer) continue;
	        boolean show = "All Staff".equals(selected)
	            || ("Manager".equals(selected)      && role == User.Manager)
	            || ("Counter Staff".equals(selected) && role == User.CounterStaff)
	            || ("Technician".equals(selected)    && role == User.Technician);
	        if (show) {
	            staffTableModel.addRow(new Object[]{
	                u.GetId(), u.GetName(), u.GetEmail(), u.GetContact(), u.GetRole()
	            });
	        }
	    }
	};

	refreshTable.run(); // load on start

	// ── Filter action ──
	btnFilter.addActionListener(e -> refreshTable.run());
	btnViewStaff.addActionListener(e -> refreshTable.run()); 

	// ── Add Staff Dialog ──
	btnAddStaff.addActionListener(e -> {
	    JDialog dlg = new JDialog();
	    dlg.setTitle("Add New Staff");
	    dlg.setSize(420, 380);
	    dlg.setModal(true);
	    dlg.setLayout(null);
	    dlg.setLocationRelativeTo(null);

	    // Name
	    JLabel l1 = new JLabel("Name:");
	    l1.setBounds(20, 20, 100, 28); dlg.add(l1);
	    JTextField tfName = new JTextField();
	    tfName.setBounds(130, 20, 250, 28); dlg.add(tfName);

	    // Email
	    JLabel l2 = new JLabel("Email:");
	    l2.setBounds(20, 65, 100, 28); dlg.add(l2);
	    JTextField tfEmail = new JTextField();
	    tfEmail.setBounds(130, 65, 250, 28); dlg.add(tfEmail);

	    // Password
	    JLabel l3 = new JLabel("Password:");
	    l3.setBounds(20, 110, 100, 28); dlg.add(l3);
	    JPasswordField tfPass = new JPasswordField();
	    tfPass.setBounds(130, 110, 250, 28); dlg.add(tfPass);

	    // Contact
	    JLabel l4 = new JLabel("Contact:");
	    l4.setBounds(20, 155, 100, 28); dlg.add(l4);
	    JTextField tfContact = new JTextField();
	    tfContact.setBounds(130, 155, 250, 28); dlg.add(tfContact);

	    // Role
	    JLabel l5 = new JLabel("Role:");
	    l5.setBounds(20, 200, 100, 28); dlg.add(l5);
	    JComboBox<String> cbRole = new JComboBox<>(new String[]{"Manager", "Counter Staff", "Technician"});
	    cbRole.setBounds(100, 200, 160, 28);
	    dlg.add(cbRole);	   

	    // Save button 
	    JButton btnAddNewStaff = new JButton("Add New Staff");
	    btnAddNewStaff.setBounds(130, 270, 120, 38);
	    btnAddNewStaff.setForeground(Color.WHITE);
	    FileManager.addHoverEffect(btnAddNewStaff, new Color(40, 167, 69));
	    dlg.add(btnAddNewStaff);

	    // Cancel button
	    JButton btnCancel = new JButton("Cancel");
	    btnCancel.setBounds(265, 270, 100, 38);
	    FileManager.addHoverEffect(btnCancel, Color.LIGHT_GRAY);
	    dlg.add(btnCancel);

	    btnAddNewStaff.addActionListener(ev -> {
	        String name    = tfName.getText().trim();
	        String email   = tfEmail.getText().trim();
	        String pass    = new String(tfPass.getPassword()).trim();
	        String contact = tfContact.getText().trim();
	        int roleIdx    = cbRole.getSelectedIndex();

	        // Basic validation

	    	if (!FileManager.checkValidName(name)) {return;}
			else if (!FileManager.checkValidEmail(email)) {return;}
			else if (!FileManager.checkValidContact(contact)) {return;}
			else if (!FileManager.checkRepeatingEmail(email)) {return;}
	        
			
	        int newId = FileManager.getUserNextID();
	        User newUser = switch (roleIdx) {
	            case 0  -> new Manager(newId, name, contact, email, pass);
	            case 1  -> new CounterStaff(newId, name, contact, email, pass);
	            default -> new Technician(newId, name, contact, email, pass);
	        };
	        
	        FileManager.writeUser(newUser);                   // ⬅ FileManager
	        JOptionPane.showMessageDialog(dlg, "Staff added!", "Success", JOptionPane.INFORMATION_MESSAGE);
	        refreshTable.run();
	        dlg.dispose();
	    });

	    btnCancel.addActionListener(ev -> dlg.dispose());
	    dlg.setVisible(true);
	});

	// ── Edit Staff Dialog ──
	btnEditStaff.addActionListener(e -> {
	    int row = staffTable.getSelectedRow();
	    if (row < 0) {
	        JOptionPane.showMessageDialog(null, "Please select a staff to edit.", "No Selection", JOptionPane.WARNING_MESSAGE);
	        return;
	    }
	    int id = (int) staffTableModel.getValueAt(row, 0);
	    User u = FileManager.readUserById(id);                // ⬅ FileManager
	    if (u == null) return;

	    JDialog dlg = new JDialog();
	    dlg.setTitle("Edit - " + u.GetName());
	    dlg.setSize(420, 330);
	    dlg.setModal(true);
	    dlg.setLayout(null);
	    dlg.setLocationRelativeTo(null);

	    JLabel l1 = new JLabel("Name:");
	    l1.setBounds(20, 20, 100, 28); dlg.add(l1);
	    JTextField tfName = new JTextField(u.GetName());
	    tfName.setBounds(130, 20, 250, 28); dlg.add(tfName);

	    JLabel l2 = new JLabel("Email:");
	    l2.setBounds(20, 65, 100, 28); dlg.add(l2);
	    JTextField tfEmail = new JTextField(u.GetEmail());
	    tfEmail.setBounds(130, 65, 250, 28); dlg.add(tfEmail);

	    JLabel l3 = new JLabel("Contact:");
	    l3.setBounds(20, 110, 100, 28); dlg.add(l3);
	    JTextField tfContact = new JTextField(u.GetContact());
	    tfContact.setBounds(130, 110, 250, 28); dlg.add(tfContact);

	    JLabel l4 = new JLabel("New Password:");
	    l4.setBounds(20, 155, 110, 28); dlg.add(l4);
	    JPasswordField tfPass = new JPasswordField();
	    tfPass.setBounds(140, 155, 240, 28); dlg.add(tfPass);

	    JLabel note = new JLabel("(leave blank to keep current)");
	    note.setFont(new Font("Serif", Font.ITALIC, 11));
	    note.setForeground(Color.GRAY);
	    note.setBounds(140, 183, 240, 18); dlg.add(note);

	    JButton btnSave = new JButton("Save Changes");
	    btnSave.setBounds(100, 240, 150, 38);
	    btnSave.setForeground(Color.WHITE);
	    FileManager.addHoverEffect(btnSave, new Color(100, 149, 237));
	    dlg.add(btnSave);

	    JButton btnCancel = new JButton("Cancel");
	    btnCancel.setBounds(265, 240, 100, 38);
	    FileManager.addHoverEffect(btnCancel, Color.LIGHT_GRAY);
	    dlg.add(btnCancel);

	    btnSave.addActionListener(ev -> {
	        String name    = tfName.getText().trim();
	        String email   = tfEmail.getText().trim();
	        String contact = tfContact.getText().trim();
	        String pass    = new String(tfPass.getPassword()).trim();

	    	if (!FileManager.checkValidName(name)) {return;}
			else if (!FileManager.checkValidEmail(email)) {return;}
			else if (!FileManager.checkValidContact(contact)) {return;}
			else if (!FileManager.checkRepeatingEmailOtherThanUser(u,email)) {return;}
	        
			else {
	        u.SetName(name);
	        u.SetEmail(email);
	        u.SetContact(contact);
	        if (!pass.isEmpty()) u.SetPassword(pass);

	        FileManager.editUser(u);                          // ⬅ FileManager
	        JOptionPane.showMessageDialog(dlg, "Updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
	        refreshTable.run();
	        dlg.dispose();
			}
	    });

	    btnCancel.addActionListener(ev -> dlg.dispose());
	    dlg.setVisible(true);
	});

	// ── Delete ──
	btnDeleteStaff.addActionListener(e -> {
	    int row = staffTable.getSelectedRow();
	    if (row < 0) {
	        JOptionPane.showMessageDialog(null, "Please select a staff to delete.", "No Selection", JOptionPane.WARNING_MESSAGE);
	        return;
	    }
	    int id = (int) staffTableModel.getValueAt(row, 0);
	    int confirm = JOptionPane.showConfirmDialog(null,
	        "Are you sure you want to delete this staff?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
	    if (confirm == JOptionPane.YES_OPTION) {
	        FileManager.removeUser(id);                       // ⬅ FileManager
	        refreshTable.run();
	        JOptionPane.showMessageDialog(null, "Staff deleted.", "Deleted", JOptionPane.INFORMATION_MESSAGE);
	    }
	});
		
		
	

	
	// ------------------------------------------------------- Reports Panel ----------------------------------------------------------
	reportsPanel = new JPanel();
	reportsPanel.setLayout(null);
	reportsPanel.setSize(WIDTH, HEIGHT);
	reportsPanel.setBackground(new Color(240, 248, 255));

	// Title
	JLabel reportsTitle = new JLabel("Analyze Reports");
	reportsTitle.setFont(Tittle_Font);
	reportsTitle.setBounds(20, 20, 300, 35);
	reportsPanel.add(reportsTitle);


	// ── Summary Cards Row ──────────────────────────────────────────────

	// Card helper background color
	Color cardColor = new Color(255, 255, 255); // top 4 boxes colour 
	Color cardBorder = new Color(180, 210, 240); //outline

	// Total Appointments Card
	JPanel cardAppt = new JPanel(null);
	cardAppt.setBounds(20, 75, 200, 100);
	cardAppt.setBackground(cardColor);
	cardAppt.setBorder(BorderFactory.createLineBorder(cardBorder, 2));
	reportsPanel.add(cardAppt);

	JLabel lblApptTitle = new JLabel("Total Appointments");
	lblApptTitle.setFont(new Font("Serif", Font.BOLD, 13));
	lblApptTitle.setForeground(new Color(100, 100, 100));
	lblApptTitle.setBounds(10, 15, 180, 20);
	cardAppt.add(lblApptTitle);

	JLabel lblApptCount = new JLabel("0");
	lblApptCount.setFont(new Font("Serif", Font.BOLD, 32));
	lblApptCount.setForeground(new Color(52, 100, 160));
	lblApptCount.setBounds(10, 40, 180, 45);
	cardAppt.add(lblApptCount);

	// Total Revenue Card
	JPanel cardRevenue = new JPanel(null);
	cardRevenue.setBounds(240, 75, 200, 100);
	cardRevenue.setBackground(cardColor);
	cardRevenue.setBorder(BorderFactory.createLineBorder(cardBorder, 2));
	reportsPanel.add(cardRevenue);

	JLabel lblRevenueTitle = new JLabel("Total Revenue");
	lblRevenueTitle.setFont(new Font("Serif", Font.BOLD, 13));
	lblRevenueTitle.setForeground(new Color(100, 100, 100));
	lblRevenueTitle.setBounds(10, 15, 180, 20);
	cardRevenue.add(lblRevenueTitle);

	JLabel lblRevenueCount = new JLabel("RM0.00");
	lblRevenueCount.setFont(new Font("Serif", Font.BOLD, 28));
	lblRevenueCount.setForeground(new Color(40, 167, 69));
	lblRevenueCount.setBounds(10, 40, 180, 45);
	cardRevenue.add(lblRevenueCount);

	// Total Staff Card
	JPanel cardStaff = new JPanel(null);
	cardStaff.setBounds(460, 75, 200, 100);
	cardStaff.setBackground(cardColor);
	cardStaff.setBorder(BorderFactory.createLineBorder(cardBorder, 2));
	reportsPanel.add(cardStaff);

	JLabel lblStaffTitle = new JLabel("Total Staff");
	lblStaffTitle.setFont(new Font("Serif", Font.BOLD, 13));
	lblStaffTitle.setForeground(new Color(100, 100, 100));
	lblStaffTitle.setBounds(10, 15, 180, 20);
	cardStaff.add(lblStaffTitle);

	JLabel lblStaffCount = new JLabel("0");
	lblStaffCount.setFont(new Font("Serif", Font.BOLD, 32));
	lblStaffCount.setForeground(new Color(220, 53, 69));
	lblStaffCount.setBounds(10, 40, 180, 45);
	cardStaff.add(lblStaffCount);

	// Total Customers Card
	JPanel cardCustomer = new JPanel(null);
	cardCustomer.setBounds(680, 75, 200, 100);
	cardCustomer.setBackground(cardColor);
	cardCustomer.setBorder(BorderFactory.createLineBorder(cardBorder, 2));
	reportsPanel.add(cardCustomer);

	JLabel lblCustomerTitle = new JLabel("Total Customers");
	lblCustomerTitle.setFont(new Font("Serif", Font.BOLD, 13));
	lblCustomerTitle.setForeground(new Color(100, 100, 100));
	lblCustomerTitle.setBounds(10, 15, 180, 20);
	cardCustomer.add(lblCustomerTitle);

	JLabel lblCustomerCount = new JLabel("0");
	lblCustomerCount.setFont(new Font("Serif", Font.BOLD, 32));
	lblCustomerCount.setForeground(new Color(255, 165, 0));
	lblCustomerCount.setBounds(10, 40, 180, 45);
	cardCustomer.add(lblCustomerCount);

	// ── Appointment Breakdown Table ────────────────────────────────────

	JLabel lblApptBreakdown = new JLabel("Appointment Breakdown");
	lblApptBreakdown.setFont(new Font("Serif", Font.BOLD, 16));
	lblApptBreakdown.setBounds(20, 195, 250, 28);
	reportsPanel.add(lblApptBreakdown);

	String[] apptCols = {"Type", "Count"};
	DefaultTableModel apptModel = new DefaultTableModel(apptCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};
	JTable apptTable = new JTable(apptModel);
	apptTable.setFont(new Font("Serif", Font.PLAIN, 14));
	apptTable.setRowHeight(28);
	apptTable.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));
	apptTable.setBackground(Color.WHITE);
	apptTable.setGridColor(new Color(200, 220, 240));
	apptTable.getColumnModel().getColumn(0).setPreferredWidth(200);
	apptTable.getColumnModel().getColumn(1).setPreferredWidth(80);

	JScrollPane apptScroll = new JScrollPane(apptTable);
	apptScroll.setBounds(20, 228, 430, 160);
	reportsPanel.add(apptScroll);

	// ── Payment Breakdown Table ────────────────────────────────────────

	JLabel lblPayBreakdown = new JLabel("Payment Breakdown");
	lblPayBreakdown.setFont(new Font("Serif", Font.BOLD, 16));
	lblPayBreakdown.setBounds(470, 195, 250, 28);
	reportsPanel.add(lblPayBreakdown);

	String[] payCols = {"Status", "Count", "Amount"};
	DefaultTableModel payModel = new DefaultTableModel(payCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};
	JTable payTable = new JTable(payModel);
	payTable.setFont(new Font("Serif", Font.PLAIN, 14));
	payTable.setRowHeight(28);
	payTable.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));
	payTable.setBackground(Color.WHITE);
	payTable.setGridColor(new Color(200, 220, 240));

	JScrollPane payScroll = new JScrollPane(payTable);
	payScroll.setBounds(470, 228, 480, 160);
	reportsPanel.add(payScroll);

	// ── Staff Breakdown Table ──────────────────────────────────────────

	JLabel lblStaffBreakdown = new JLabel("Staff Breakdown");
	lblStaffBreakdown.setFont(new Font("Serif", Font.BOLD, 16));
	lblStaffBreakdown.setBounds(20, 405, 250, 28);
	reportsPanel.add(lblStaffBreakdown);

	String[] staffCols = {"Role", "Count"};
	DefaultTableModel staffBreakModel = new DefaultTableModel(staffCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};
	JTable staffBreakTable = new JTable(staffBreakModel);
	staffBreakTable.setFont(new Font("Serif", Font.PLAIN, 14));
	staffBreakTable.setRowHeight(28);
	staffBreakTable.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));
	staffBreakTable.setBackground(Color.WHITE);
	staffBreakTable.setGridColor(new Color(200, 220, 240));

	JScrollPane staffBreakScroll = new JScrollPane(staffBreakTable);
	staffBreakScroll.setBounds(20, 438, 430, 130);
	reportsPanel.add(staffBreakScroll);

	// ── Current Prices Table ───────────────────────────────────────────

	JLabel lblPricesBreakdown = new JLabel("Current Service Prices");
	lblPricesBreakdown.setFont(new Font("Serif", Font.BOLD, 16));
	lblPricesBreakdown.setBounds(470, 405, 250, 28);
	reportsPanel.add(lblPricesBreakdown);

	String[] priceCols = {"Service", "Price"};
	DefaultTableModel priceModel = new DefaultTableModel(priceCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};
	JTable priceTable = new JTable(priceModel);
	priceTable.setFont(new Font("Serif", Font.PLAIN, 14));
	priceTable.setRowHeight(28);
	priceTable.getTableHeader().setFont(new Font("Serif", Font.BOLD, 14));
	priceTable.setBackground(Color.WHITE);
	priceTable.setGridColor(new Color(200, 220, 240));

	JScrollPane priceScroll = new JScrollPane(priceTable);
	priceScroll.setBounds(470, 438, 480, 130);
	reportsPanel.add(priceScroll);

	// ── Refresh Button ─────────────────────────────────────────────────

	JButton btnRefresh = new JButton("Refresh Reports");
	btnRefresh.setBounds(20, 585, 170, 38);
	btnRefresh.setForeground(Color.WHITE);
	FileManager.addHoverEffect(btnRefresh, new Color(52, 100, 160));
	reportsPanel.add(btnRefresh);

	// ── Load Data Helper ───────────────────────────────────────────────

	Runnable refreshReports = () -> {
	    // read data
	    List<User> users               = FileManager.readUsers();              // ⬅ FileManager
	    List<Appointment> appointments = FileManager.readAppointments();       // ⬅ FileManager
	    List<Payment> payments         = FileManager.readPayments();           // ⬅ FileManager
	    Service prices  = FileManager.readLastService();             // ⬅ FileManager

	    if (users == null) users = new ArrayList<>();                    //
	    if (appointments == null) appointments = new ArrayList<>();
	    if (payments == null) payments = new ArrayList<>();
	 // REPLACE with this ✅
	    if (prices != null) {
	        priceModel.addRow(new Object[]{"Oil Change",            FileManager.formatPrice(prices.getOilChange())});
	        priceModel.addRow(new Object[]{"Wheel Alignment",       FileManager.formatPrice(prices.getWheelAlignment())});
	        priceModel.addRow(new Object[]{"Brake Service",         FileManager.formatPrice(prices.getBrakeService())});
	        priceModel.addRow(new Object[]{"Engine Repair",         FileManager.formatPrice(prices.getengineRepair())});
	        priceModel.addRow(new Object[]{"Suspension Adjustment", FileManager.formatPrice(prices.getSuspensionAdjustment())});
	        priceModel.addRow(new Object[]{"Air Conditioning",      FileManager.formatPrice(prices.getAirConditioning())});
	    };

	    // ── Summary Cards ──
	    long totalStaff = users.stream().filter(u -> u.GetRoleIndex() != User.Customer).count();
	    long totalCustomers = users.stream().filter(u -> u.GetRoleIndex() == User.Customer).count();

	    lblApptCount.setText(String.valueOf(appointments.size()));
	    lblStaffCount.setText(String.valueOf(totalStaff));
	    lblCustomerCount.setText(String.valueOf(totalCustomers));

	    // ── Revenue ──
	    double totalRevenue = 0;
	    for (Payment p : payments) {
	        if (p.getStatus()) totalRevenue += p.getPrice();                   // ⬅ paid only
	    }
	    lblRevenueCount.setText(FileManager.formatPrice(totalRevenue));        // ⬅ FileManager

	    // ── Appointment Breakdown ──
	    apptModel.setRowCount(0);
	    long pending   = appointments.stream().filter(a -> "Pending".equals(a.getStatus())).count();
	    long ongoing   = appointments.stream().filter(a -> "Ongoing".equals(a.getStatus())).count();
	    long completed = appointments.stream().filter(a -> "Completed".equals(a.getStatus())).count();
	    long normal    = appointments.stream().filter(a -> "Normal".equals(a.getAppointmentType())).count();
	    long major     = appointments.stream().filter(a -> "Major".equals(a.getAppointmentType())).count();

	    apptModel.addRow(new Object[]{"Pending",   pending});
	    apptModel.addRow(new Object[]{"Ongoing",   ongoing});
	    apptModel.addRow(new Object[]{"Completed", completed});
	    apptModel.addRow(new Object[]{"Normal Service", normal});
	    apptModel.addRow(new Object[]{"Major Service",  major});

	    // ── Payment Breakdown ──
	    payModel.setRowCount(0);
	    long paidCount = 0; long unpaidCount = 0;
	    double paidAmt = 0; double unpaidAmt = 0;
	    for (Payment p : payments) {
	        if (p.getStatus()) { paidCount++;   paidAmt   += p.getPrice(); }
	        else               { unpaidCount++; unpaidAmt += p.getPrice(); }
	    }
	    payModel.addRow(new Object[]{"Paid",   paidCount,   FileManager.formatPrice(paidAmt)});   // ⬅ FileManager
	    payModel.addRow(new Object[]{"Unpaid", unpaidCount, FileManager.formatPrice(unpaidAmt)}); // ⬅ FileManager

	    // ── Staff Breakdown ──
	    staffBreakModel.setRowCount(0);
	    long managers     = users.stream().filter(u -> u.GetRoleIndex() == User.Manager).count();
	    long counterStaff = users.stream().filter(u -> u.GetRoleIndex() == User.CounterStaff).count();
	    long technicians  = users.stream().filter(u -> u.GetRoleIndex() == User.Technician).count();

	    staffBreakModel.addRow(new Object[]{"Manager",       managers});
	    staffBreakModel.addRow(new Object[]{"Counter Staff", counterStaff});
	    staffBreakModel.addRow(new Object[]{"Technician",    technicians});

	    // ── Prices Breakdown ──
	    priceModel.setRowCount(0);
	    if (prices != null) {
	        priceModel.addRow(new Object[]{"Oil Change",            FileManager.formatPrice(prices.getOilChange())});
	        priceModel.addRow(new Object[]{"Wheel Alignment",       FileManager.formatPrice(prices.getWheelAlignment())});
	        priceModel.addRow(new Object[]{"Brake Service",         FileManager.formatPrice(prices.getBrakeService())});
	        priceModel.addRow(new Object[]{"Engine Repair",         FileManager.formatPrice(prices.getengineRepair())});
	        priceModel.addRow(new Object[]{"Suspension Adjustment", FileManager.formatPrice(prices.getSuspensionAdjustment())});
	        priceModel.addRow(new Object[]{"Air Conditioning",      FileManager.formatPrice(prices.getAirConditioning())});
	    
	    };
	};

	refreshReports.run(); // load on start
	btnRefresh.addActionListener(e -> {
		refreshReports.run();
		JOptionPane.showMessageDialog(null, "Refresh Successfully!", "SUCCESS",  JOptionPane.INFORMATION_MESSAGE);	
	}); 
	
	
	

	// ----------------------------------------- Feedback Panel -----------------------------------------
	feedbackPanel = new JPanel() {
	    @Override
	    protected void paintComponent(Graphics g) {   // -- import java.awt covers every library of animation
	        super.paintComponent(g);
	        Graphics2D g2 = (Graphics2D) g;
	        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

	        // ── gradient background ──
	        GradientPaint gp = new GradientPaint(
	            0, 0,          new Color(240, 248, 255),   // top = alice blue
	            0, getHeight(), new Color(210, 228, 245)   // bottom = soft blue
	        );
	        g2.setPaint(gp);
	        g2.fillRect(0, 0, getWidth(), getHeight());

	        // ── decorative circles ──
	        g2.setColor(new Color(173, 216, 230, 60)); // light blue transparent
	        g2.fillOval(-50, -50, 300, 300);           // top left circle

	        g2.setColor(new Color(70, 130, 180, 40));  // steel blue transparent
	        g2.fillOval(getWidth() - 200, getHeight() - 200, 350, 350); // bottom right circle

	        g2.setColor(new Color(173, 216, 230, 30));
	        g2.fillOval(getWidth() / 2, 50, 200, 200); // middle top circle
	    }
	};
	feedbackPanel.setLayout(null);
	feedbackPanel.setSize(WIDTH, HEIGHT);
	
	JLabel feedbackTitle = new JLabel("Feedback & Comments");
	feedbackTitle.setFont(Tittle_Font);
	feedbackTitle.setBounds(20, 20, 350, 35);
	feedbackPanel.add(feedbackTitle);
	
	// ── Filter Row ──
	JLabel lblFeedbackFilter = new JLabel("Filter by:");
	lblFeedbackFilter.setFont(new Font("Serif", Font.PLAIN, 14));
	lblFeedbackFilter.setBounds(20, 70, 70, 28);
	feedbackPanel.add(lblFeedbackFilter);

	String[] staffTypeOptions = {"All", "Counter Staff", "Technician"};
	JComboBox<String> feedbackRoleFilter = new JComboBox<>(staffTypeOptions);
	feedbackRoleFilter.setFont(new Font("Serif", Font.PLAIN, 14));
	feedbackRoleFilter.setBounds(95, 70, 160, 28);
	feedbackPanel.add(feedbackRoleFilter);

	// ── ALL COMMENTS TABLE (top) ──
	JLabel lblAllComments = new JLabel("All Comments");
	lblAllComments.setFont(new Font("Serif", Font.BOLD, 16));
	lblAllComments.setBounds(20, 108, 200, 26);
	feedbackPanel.add(lblAllComments);

	String[] commentsCols = {"Staff Name", "Role", "Customer", "Rating", "Comment"};
	DefaultTableModel CommentTableModel = new DefaultTableModel(commentsCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};
	
//---------------------------------------------  Feedback Scroll -------------------------------------------------------
	
	
	//-------------------- Design ------------------------------------
	JPanel feedbackHeader = new JPanel() {
	    @Override
	    protected void paintComponent(Graphics g) {
	        super.paintComponent(g);
	        Graphics2D g2 = (Graphics2D) g;
	        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	        GradientPaint gp = new GradientPaint(0, 0, PRIMARY, getWidth(), 0, LIGHT);
	        g2.setPaint(gp);
	        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
	    }
	};
	
	feedbackHeader.setLayout(null);
	feedbackHeader.setBounds(750, 40, 500, 80);
	feedbackHeader.setOpaque(true);  //Opaque
	feedbackPanel.add(feedbackHeader);
	
	JLabel feedbackHeaderIcon = new JLabel("🔧");
	feedbackHeaderIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
	feedbackHeaderIcon.setBounds(16, 12, 50, 50);
	feedbackHeader.add(feedbackHeaderIcon);

	JLabel feedbackHeaderTitle = new JLabel("Technician Feedbacks");
	feedbackHeaderTitle.setFont(new Font("Georgia", Font.BOLD, 20));
	feedbackHeaderTitle.setForeground(Color.WHITE);
	feedbackHeaderTitle.setBounds(65, 10, 350, 32);
	feedbackHeader.add(feedbackHeaderTitle);

	JLabel feedbackHeaderSub = new JLabel("Feedback submitted by technicians");
	feedbackHeaderSub.setFont(new Font("Georgia", Font.ITALIC, 13));
	feedbackHeaderSub.setForeground(LIGHT);
	feedbackHeaderSub.setBounds(65, 44, 350, 22);
	feedbackHeader.add(feedbackHeaderSub);
	
	// --------------------------- Real Code (Table Setup) --------------------------
	String[] FeedbackCols = {"Staff Name", "Role", "Appointment_ID" , "technician", "feedback"};
	DefaultTableModel FeedbackTableModel = new DefaultTableModel(FeedbackCols,0) {
		public boolean isCellEditable(int r, int c) { return false;}
	};
	
	JTable FeedbackTable = new JTable(FeedbackTableModel);
	FeedbackTable.setFont(new Font("Serif", Font.PLAIN, 14));
	FeedbackTable.setRowHeight(28);
	FeedbackTable.getTableHeader().setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	FeedbackTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	FeedbackTable.setBackground(Color.WHITE);
	FeedbackTable.setGridColor(new Color(200, 220, 240));
	FeedbackTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	FeedbackTable.getColumnModel().getColumn(0).setPreferredWidth(130);
	FeedbackTable.getColumnModel().getColumn(1).setPreferredWidth(110);
	FeedbackTable.getColumnModel().getColumn(2).setPreferredWidth(110);
	FeedbackTable.getColumnModel().getColumn(3).setPreferredWidth(70);
	FeedbackTable.getColumnModel().getColumn(4).setPreferredWidth(390);
	
	JScrollPane FeedbackScroll = new JScrollPane(FeedbackTable);
	FeedbackScroll.setBounds(750,138, 500,464);
	feedbackPanel.add(FeedbackScroll);

	
	Runnable refreshFeedback = () ->{
		FeedbackTableModel.setRowCount(0);
		
		List<Feedback> feedbacks = FileManager.readFeedbacks();  // get all feedbacks
		List<User> users = FileManager.readUsers();            // get all users
		
		if (feedbacks == null) feedbacks = new ArrayList<>();   // give empty ArrayList to avoid crash on For loop
		if (users == null)     users     = new ArrayList<>();
		
		for (Feedback f : feedbacks) {
			
			// ⬅ skip if technician hasn't given feedback yet
		    if (f.getFeedback() == null) continue;
		    if (f.getFeedback().equals("Technician haven't given a feedback yet.")) continue;
		    
			// ── get technician name using technician ID ──
	        User tech = FileManager.readUserById(f.getTechnician());
	        String techName = tech != null ? tech.GetName() : "Unknown";

	        // ── get staff role ──
	        String role = tech != null ? tech.GetRole() : "Unknown";

	        // ── add row to table ──
	        FeedbackTableModel.addRow(new Object[]{
	            techName,               // ⬅ col 0 "Staff Name"
	            role,                   // ⬅ col 1 "Role"
	            f.getAppointmentId(),   // ⬅ col 2 "Appointment_ID"
	            f.getTechnician(),      // ⬅ col 3 "technician"
	            f.getFeedback()         // ⬅ col 4 "feedback"
	        });
		}	
	};
	
	refreshFeedback.run();
	
	
	JTable CommentTable = new JTable(CommentTableModel);
	CommentTable.setFont(new Font("Serif", Font.PLAIN, 14));
	CommentTable.setRowHeight(28);
	CommentTable.getTableHeader().setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	CommentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	CommentTable.setBackground(Color.WHITE);
	CommentTable.setGridColor(new Color(200, 220, 240));
	CommentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	CommentTable.getColumnModel().getColumn(0).setPreferredWidth(130);
	CommentTable.getColumnModel().getColumn(1).setPreferredWidth(110);
	CommentTable.getColumnModel().getColumn(2).setPreferredWidth(110);
	CommentTable.getColumnModel().getColumn(3).setPreferredWidth(70);
	CommentTable.getColumnModel().getColumn(4).setPreferredWidth(390);

	JScrollPane CommentScroll = new JScrollPane(CommentTable);
	CommentScroll.setBounds(20, 138, 700, 220);
	feedbackPanel.add(CommentScroll);

	// ── PER-STAFF SUMMARY TABLE (bottom) ──
	JLabel lblStaffSummary = new JLabel("Per-Staff Rating Summary");
	lblStaffSummary.setFont(new Font("Serif", Font.BOLD, 16));
	lblStaffSummary.setBounds(20, 370, 260, 26);
	feedbackPanel.add(lblStaffSummary);

	String[] summaryCols = {"Staff Name", "Role", "Total Reviews", "Average Rating", "Highest", "Lowest"};
	DefaultTableModel summaryTableModel = new DefaultTableModel(summaryCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};

	JTable summaryTable = new JTable(summaryTableModel);
	summaryTable.setFont(new Font("Serif", Font.PLAIN, 14));
	summaryTable.setRowHeight(28);
	summaryTable.getTableHeader().setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	summaryTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	summaryTable.setBackground(Color.WHITE);
	summaryTable.setGridColor(new Color(200, 220, 240));
	summaryTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	summaryTable.getColumnModel().getColumn(0).setPreferredWidth(160);
	summaryTable.getColumnModel().getColumn(1).setPreferredWidth(130);
	summaryTable.getColumnModel().getColumn(2).setPreferredWidth(110);
	summaryTable.getColumnModel().getColumn(3).setPreferredWidth(170);
	summaryTable.getColumnModel().getColumn(4).setPreferredWidth(80);
	summaryTable.getColumnModel().getColumn(5).setPreferredWidth(80);

	JScrollPane summaryScroll = new JScrollPane(summaryTable);
	summaryScroll.setBounds(20, 400, 700, 200);
	feedbackPanel.add(summaryScroll);

	// ── Refresh Button ──
	JButton btnFeedbackRefresh = new JButton("Refresh");
	btnFeedbackRefresh.setBounds(20, 615, 120, 35);
	btnFeedbackRefresh.setForeground(Color.WHITE);
	FileManager.addHoverEffect(btnFeedbackRefresh, new Color(52, 100, 160));
	feedbackPanel.add(btnFeedbackRefresh);

	// ── Load Data Helper ──
	Runnable refreshComments = () -> {
	    CommentTableModel.setRowCount(0);
	    summaryTableModel.setRowCount(0);

	    List<Appointment> appointments = FileManager.readAppointments();
	    List<User> users = FileManager.readUsers();
	    if (appointments == null) appointments = new ArrayList<>();
	    if (users == null) users = new ArrayList<>();

	    String roleSelected = (String) feedbackRoleFilter.getSelectedItem();

	    // staffKey -> [totalRating, count, highest, lowest]
	    // staffKey = staffId + "_" + roleIndex  (0=CS, 1=Tech)
	    Map<String, int[]>  summaryMap      = new java.util.LinkedHashMap<>();
	    Map<String, String> summaryNameMap  = new java.util.LinkedHashMap<>(); // staffKey -> "Name|Role"

	    for (Appointment a : appointments) {
	        if (!a.getStatus().equals("Completed")) continue;

	        // index 0 = Counter Staff, index 1 = Technician
	        int[] roleIndices   = {0, 1};
	        String[] roleLabels = {"Counter Staff", "Technician"};
	        int[] staffIds      = {a.getCounterStaffId(), a.getTechnicianId()};      //through Appointment.java both of it 

	        for (int ri = 0; ri < 2; ri++) {
	            // apply role filter
	            if (roleSelected.equals("Counter Staff") && ri == 1) continue;
	            if (roleSelected.equals("Technician")    && ri == 0) continue;

	            Comment c = FileManager.getCommentByAppointmentId(a.getAppointmentId(), ri);
	            if (c == null || c.getRating() <= 0) continue;

	            User staff = FileManager.readUserById(staffIds[ri]);
	            User cust  = FileManager.readUserById(a.getCustomerId());
	            String staffName = staff != null ? staff.GetName() : "Unknown";
	            String custName  = cust  != null ? cust.GetName()  : "Unknown";

	            // ── All Comments table row ──
	            CommentTableModel.addRow(new Object[]{
	                staffName,
	                roleLabels[ri],
	                custName,
	                c.getRating() + " / 5",
	                c.getCommentText()
	            });

	            // ── Per-Staff summary accumulation ──
	            String key = staffIds[ri] + "_" + ri;
	            summaryMap.putIfAbsent(key, new int[]{0, 0, 0, 6}); // {total, count, highest, lowest}
	            int[] stats = summaryMap.get(key);
	            stats[0] += c.getRating();
	            stats[1]++;
	            if (c.getRating() > stats[2]) stats[2] = c.getRating();
	            if (c.getRating() < stats[3]) stats[3] = c.getRating();
	            summaryNameMap.put(key, staffName + "|" + roleLabels[ri]);
	        }
	    }

	    // ── Build Per-Staff Summary table rows ──
	    for (Map.Entry<String, int[]> entry : summaryMap.entrySet()) {
	        int[]  stats    = entry.getValue();
	        String nameRole = summaryNameMap.get(entry.getKey());
	        String[] parts  = nameRole.split("\\|");
	        double avg      = (double) stats[0] / stats[1];
	        summaryTableModel.addRow(new Object[]{
	            parts[0],                          // Staff Name
	            parts[1],                          // Role
	            stats[1],                          // Total Reviews
	            String.format("%.1f / 5", avg),    // Average Rating
	            stats[2] + " / 5",                 // Highest
	            stats[3] + " / 5"                  // Lowest
	        });
	    }
	};

	refreshComments.run();
	feedbackRoleFilter.addActionListener(e -> refreshComments.run());
	btnFeedbackRefresh.addActionListener(e -> {
		refreshComments.run();
		JOptionPane.showMessageDialog(null, "Refresh Successfully!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
	
		
	});
	
	
		
		
		
		
		contentPanel.add(setPrices_panel, "Prices");
		contentPanel.add(staffPanel,      "Staff");
		contentPanel.add(reportsPanel,    "Reports");
		contentPanel.add(feedbackPanel,   "Feedback");
		contentPanel.add(Profile, "Profile");
		contentLayout.show(contentPanel, "Profile");
	
		btnViewStaff.addActionListener(e -> contentLayout.show(contentPanel, "Staff"));
		btnPrice.addActionListener(e -> {
			contentLayout.show(contentPanel, "Prices");
			loadPrices.run();
		
		});
		btnReports.addActionListener(e -> contentLayout.show(contentPanel, "Reports"));
		btnFeedback.addActionListener(e -> contentLayout.show(contentPanel, "Feedback"));
		// etc.
		
		
	}

	
	
	
	
	
	public static void main(String[] args) {
		    User testUser = new User(0, "samy", "110", User.Manager, "s@.", "123");
		    new ManagerPanel(testUser);
		

		
		
	

	}
	
	
	
	
}
