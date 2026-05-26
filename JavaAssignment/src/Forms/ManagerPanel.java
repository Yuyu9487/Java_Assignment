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
	private static final int WIDTH = 2000;     //static = to avoid multiple copies, private = avoid other accidentally use  
	private static final int HEIGHT = 750;
	private static final Font Tittle_Font = new Font("Serif", Font.PLAIN, 24);
	private static final Color colour = Color.lightGray;
	private static final Color BACKGROUND_COLOR = new Color(240, 248, 255); // light blue
	private static final Color MENUPANEL_COLOR = new Color(210, 228, 245);      // darker blue for panels
	private static final Color SKY_BLUE = new Color(135, 206, 235);         // buttons
	private static final Color BUTTON_COLOR = new Color(220, 255, 255);     // general buttons
	
	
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
	
	private ImageIcon menuImage;
	private JLabel menuImageLabel;
	
	
	
	
	
	public ManagerPanel(User Manager) {     //mainPanel
		this.setLayout(null);
		this.setVisible(true);
		initializeComponents(Manager);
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
		
		
		
		// -----------------------------------------Set Prices Panel--------------------------------------------------------------------
		setPrices_panel = new JPanel();               //Panel
		setPrices_panel.setLayout(null);
		setPrices_panel.setLocation(400, 190);
		setPrices_panel.setSize(400, 1000 );
		setPrices_panel.setName("Set Price Panel");
		setPrices_panel.setBackground(BACKGROUND_COLOR);
		
		JPanel normalContent = new JPanel();
		normalContent.setLayout(null);
		normalContent.setBounds(20, 170, 600, 400);  // below the tabs
		normalContent.setBackground(BACKGROUND_COLOR);
		setPrices_panel.add(normalContent);

		JPanel majorContent = new JPanel();
		majorContent.setLayout(null);
		majorContent.setBounds(20, 170, 600, 400);  // same position
		majorContent.setBackground(BACKGROUND_COLOR);
		majorContent.setVisible(false);  // hidden by default
		setPrices_panel.add(majorContent);
		
		
		
		//label
		JLabel PricesTittle = new JLabel("Set Services Prices");
		PricesTittle.setFont(Tittle_Font);
		PricesTittle.setBounds(10,20,250,30);
		setPrices_panel.add(PricesTittle);
		                        
		                                                       // Normal & Major tab
		
		JLabel tabNormal = new JLabel("Normal Service",SwingConstants.CENTER);
		tabNormal.setBounds(20, 130, 150, 35);
		tabNormal.setOpaque(true);
		tabNormal.setBackground(colour);
		tabNormal.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		setPrices_panel.add(tabNormal);
		
		JLabel tabMajor = new JLabel("Major Service", SwingConstants.CENTER);
		tabMajor.setBounds(175, 130, 150, 35);
		tabMajor.setOpaque(true);
		tabMajor.setBackground(Color.LIGHT_GRAY);  // inactive color
		tabMajor.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		setPrices_panel.add(tabMajor);
		
		tabNormal.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mouseClicked(java.awt.event.MouseEvent e) {
		        normalContent.setVisible(true);
		        majorContent.setVisible(false);
		        tabNormal.setBackground(Color.CYAN);    // active
		        tabMajor.setBackground(Color.LIGHT_GRAY); // inactive
		    }
		});
		
		tabMajor.addMouseListener(new java.awt.event.MouseAdapter() {
		    public void mouseClicked(java.awt.event.MouseEvent e) {
		        majorContent.setVisible(true);
		        normalContent.setVisible(false);
		        tabMajor.setBackground(Color.CYAN);     // active
		        tabNormal.setBackground(Color.LIGHT_GRAY); // inactive
		    }
		});
		
		
		                                          //(Normal Services) 
		
		JLabel lblOilChange = new JLabel("Oil Change");   
		JLabel lblWheelAlignment = new JLabel("Wheel Alignment");
		JLabel lblBrakeService = new JLabel("Brake Service");
		
		lblOilChange.setBounds(20,20,150,30);
		lblWheelAlignment.setBounds(20,60,150,30);
		lblBrakeService.setBounds(20,100,150,30);
		
		normalContent.add(lblOilChange);
		normalContent.add(lblWheelAlignment);
		normalContent.add(lblBrakeService);
		
		JTextField tfOilChange = new JTextField();
		JTextField tfWheelAlignment = new JTextField();
		JTextField tfBrakeService = new JTextField();
		
		tfOilChange.setBounds(220, 20, 120, 30);
		tfWheelAlignment.setBounds(220, 60, 120, 30);
		tfBrakeService.setBounds(220, 100, 120, 30);
		
		normalContent.add(tfOilChange);
		normalContent.add(tfWheelAlignment);
		normalContent.add(tfBrakeService);
		

		
		                                             // (Major Services)
		
		JLabel lblEngine = new JLabel("Engine Repair");    
		JLabel lblSuspension = new JLabel("Suspension Adjustment");
		JLabel lblAirConditioning = new JLabel("Air Conditioning");
		
		
		lblEngine.setBounds(20, 20, 150, 30);         
		lblSuspension.setBounds(20, 60, 180, 30);     
		lblAirConditioning.setBounds(20, 100, 150, 30); 

		majorContent.add(lblEngine);
		majorContent.add(lblSuspension);
		majorContent.add(lblAirConditioning);
		
		JTextField tfEngine = new JTextField();
		JTextField tfSuspension = new JTextField();
		JTextField tfAirConditioning = new JTextField();

		tfEngine.setBounds(220, 20, 120, 30);         
		tfSuspension.setBounds(220, 60, 120, 30);   
		tfAirConditioning.setBounds(220, 100, 120, 30); 
		
		majorContent.add(tfEngine);
		majorContent.add(tfSuspension);
		majorContent.add(tfAirConditioning);
		
	                                             //Save and Load Button
	//Save		
	JButton btnSaveNormal = new JButton("Save Prices");   
	btnSaveNormal.addActionListener(e -> {
	    try {
	        Map<String, Double> existing = FileManager.readPrices();
	        if (existing == null) existing = new HashMap<>();
	        existing.put("Oil Change", Double.parseDouble(tfOilChange.getText()));
	        existing.put("Wheel Alignment", Double.parseDouble(tfWheelAlignment.getText()));
	        existing.put("Brake Service", Double.parseDouble(tfBrakeService.getText()));
	        FileManager.writePrices(existing);
	        pricesMap = existing;
	        JOptionPane.showMessageDialog(null, "Prices Saved!", "Success", 1);
	    }
	    catch (Exception ex) {
	        JOptionPane.showMessageDialog(null, "Please enter valid numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
	    }
	});
	
	JButton btnSaveMajor = new JButton("Save Prices");   
	btnSaveMajor.addActionListener(e -> {
	    try {
	        Map<String, Double> existing = FileManager.readPrices();
	        if (existing == null) existing = new HashMap<>();
	        existing.put("Engine Repair", Double.parseDouble(tfEngine.getText()));
	        existing.put("Suspension Adjustment", Double.parseDouble(tfSuspension.getText()));
	        existing.put("Air Conditioning", Double.parseDouble(tfAirConditioning.getText()));
	        FileManager.writePrices(existing);
	        pricesMap = existing;
	        JOptionPane.showMessageDialog(null, "Prices Saved!", "Success", 1);
	    }
	    catch (Exception ex) {
	        JOptionPane.showMessageDialog(null, "Please enter valid numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
	    }
	});
	
	
	//Load 
	JButton btnLoadNormal = new JButton("Load Prices");
	btnLoadNormal.addActionListener(e -> {
	pricesMap = FileManager.readPrices(); //loads from file
	if (pricesMap == null) pricesMap = new HashMap<>(); 
	try {
	tfOilChange.setText(String.valueOf(pricesMap.getOrDefault("Oil Change", 0.0)));
	tfWheelAlignment.setText(String.valueOf(pricesMap.getOrDefault("Wheel Alignment", 0.0)));
	tfBrakeService.setText(String.valueOf(pricesMap.getOrDefault("Brake Service", 0.0)));
	JOptionPane.showMessageDialog(null, "Prices Loaded!", "Success", 1);
	}
	catch (Exception ex) 
	{
	JOptionPane.showMessageDialog(null,"Please enter a valid numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
	}
	});
	
	JButton btnLoadMajor = new JButton("Load Prices");
	btnLoadMajor.addActionListener(e -> {
	pricesMap = FileManager.readPrices(); //loads from file
	if (pricesMap == null) pricesMap = new HashMap<>(); 
	try {
	tfEngine.setText(String.valueOf(pricesMap.getOrDefault("Engine Repair", 0.0)));
	tfSuspension.setText(String.valueOf(pricesMap.getOrDefault("Suspension Adjustment", 0.0)));
	tfAirConditioning.setText(String.valueOf(pricesMap.getOrDefault("Air Conditioning", 0.0)));
	JOptionPane.showMessageDialog(null, "Prices Loaded!", "Success", 1);
	}
	catch (Exception ex) 
	{
	JOptionPane.showMessageDialog(null,"Please enter a valid numbers only.", "Error", JOptionPane.ERROR_MESSAGE);
	}
	});
	
	
	
	btnSaveNormal.setBounds(20, 220, 130, 40);
	btnLoadNormal.setBounds(170, 220, 130, 40);
	
	btnSaveMajor.setBounds(20, 220, 130, 40);
	btnLoadMajor.setBounds(170, 220, 130, 40);
	
	normalContent.add(btnSaveNormal);
	normalContent.add(btnLoadNormal);

	majorContent.add(btnSaveMajor);
	majorContent.add(btnLoadMajor);
		
	
	
		
		
		
		
		
		
		
	// ---------------------------------------------------------- Staff Panel -------------------------------------------------------------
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
	        if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || contact.isEmpty()) {
	            JOptionPane.showMessageDialog(dlg, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        int newId = FileManager.getUserNextID();          // ⬅ FileManager
	        User newUser;
	        switch (roleIdx) {
	            case 0:  newUser = new Manager(newId,      name, contact, User.Manager,      email, pass); break;
	            case 1:  newUser = new CounterStaff(newId, name, contact, User.CounterStaff, email, pass); break;
	            default: newUser = new Technician(newId,   name, contact, User.Technician,   email, pass); break;
	        }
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

	        if (name.isEmpty() || email.isEmpty() || contact.isEmpty()) {
	            JOptionPane.showMessageDialog(dlg, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        u.SetName(name);
	        u.SetEmail(email);
	        u.SetContact(contact);
	        if (!pass.isEmpty()) u.SetPassword(pass);

	        FileManager.editUser(u);                          // ⬅ FileManager
	        JOptionPane.showMessageDialog(dlg, "Updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
	        refreshTable.run();
	        dlg.dispose();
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
	    Map<String, Double> prices     = FileManager.readPrices();             // ⬅ FileManager

	    if (users == null) users = new ArrayList<>();
	    if (appointments == null) appointments = new ArrayList<>();
	    if (payments == null) payments = new ArrayList<>();
	    if (prices == null) prices = new HashMap<>();

	    // ── Summary Cards ──
	    long totalStaff = users.stream()
	        .filter(u -> u.GetRoleIndex() != User.Customer).count();
	    long totalCustomers = users.stream()
	        .filter(u -> u.GetRoleIndex() == User.Customer).count();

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
	    for (Map.Entry<String, Double> entry : prices.entrySet()) {
	        priceModel.addRow(new Object[]{
	            entry.getKey(), FileManager.formatPrice(entry.getValue())      // ⬅ FileManager
	        });
	    }
	};

	refreshReports.run(); // load on start
	btnRefresh.addActionListener(e -> refreshReports.run());
	
	
	
	

	// ----------------------------------------- Feedback Panel -----------------------------------------
	feedbackPanel = new JPanel();
	feedbackPanel.setLayout(null);
	feedbackPanel.setSize(WIDTH,HEIGHT);
	feedbackPanel.setBackground(BACKGROUND_COLOR);
	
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

	String[] feedbackCols = {"Staff Name", "Role", "Customer", "Rating", "Comment"};
	DefaultTableModel feedbackTableModel = new DefaultTableModel(feedbackCols, 0) {
	    public boolean isCellEditable(int r, int c) { return false; }
	};

	JTable feedbackTable = new JTable(feedbackTableModel);
	feedbackTable.setFont(new Font("Serif", Font.PLAIN, 14));
	feedbackTable.setRowHeight(28);
	feedbackTable.getTableHeader().setFont(new Font("Trebuchet MS", Font.BOLD, 14));
	feedbackTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	feedbackTable.setBackground(Color.WHITE);
	feedbackTable.setGridColor(new Color(200, 220, 240));
	feedbackTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	feedbackTable.getColumnModel().getColumn(0).setPreferredWidth(130);
	feedbackTable.getColumnModel().getColumn(1).setPreferredWidth(110);
	feedbackTable.getColumnModel().getColumn(2).setPreferredWidth(110);
	feedbackTable.getColumnModel().getColumn(3).setPreferredWidth(70);
	feedbackTable.getColumnModel().getColumn(4).setPreferredWidth(390);

	JScrollPane feedbackScroll = new JScrollPane(feedbackTable);
	feedbackScroll.setBounds(20, 138, 950, 220);
	feedbackPanel.add(feedbackScroll);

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
	summaryScroll.setBounds(20, 400, 950, 200);
	feedbackPanel.add(summaryScroll);

	// ── Refresh Button ──
	JButton btnFeedbackRefresh = new JButton("Refresh");
	btnFeedbackRefresh.setBounds(20, 615, 120, 35);
	btnFeedbackRefresh.setForeground(Color.WHITE);
	FileManager.addHoverEffect(btnFeedbackRefresh, new Color(52, 100, 160));
	feedbackPanel.add(btnFeedbackRefresh);

	// ── Load Data Helper ──
	Runnable refreshFeedback = () -> {
	    feedbackTableModel.setRowCount(0);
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
	        int[] staffIds      = {a.getCounterStaffId(), a.getTechnicianId()};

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
	            feedbackTableModel.addRow(new Object[]{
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

	refreshFeedback.run();
	feedbackRoleFilter.addActionListener(e -> refreshFeedback.run());
	btnFeedbackRefresh.addActionListener(e -> refreshFeedback.run());
	
	
		
		
		
		
		contentPanel.add(setPrices_panel, "Prices");
		contentPanel.add(staffPanel,      "Staff");
		contentPanel.add(reportsPanel,    "Reports");
		contentPanel.add(feedbackPanel,   "Feedback");
	
		btnViewStaff.addActionListener(e -> contentLayout.show(contentPanel, "Staff"));
		btnPrice.addActionListener(e -> contentLayout.show(contentPanel, "Prices"));
		btnReports.addActionListener(e -> contentLayout.show(contentPanel, "Reports"));
		btnFeedback.addActionListener(e -> contentLayout.show(contentPanel, "Feedback"));
		// etc.
		
		
	}

	
	
	
	
	
	public static void main(String[] args) {
		JFrame frame = new JFrame("Manager");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		User testUser = new User(0, "samy", "110", User.Manager, "s@.", "123");
		ManagerPanel panel1 = new ManagerPanel(testUser);
		
		frame.setSize(panel1.WIDTH,panel1.HEIGHT);
		frame.add(panel1);
		frame.setVisible(true);
		
	
		//2)
		CardLayout cardLayout = new CardLayout();   //TV too add how many channel it has 
		JPanel container = new JPanel(cardLayout);
		
	
		
		
		
		// Create main (Panel 1) from constructor
		
		
		
		
		
	
		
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
		

		
		//Set Prices action


		frame.add(panel1);
		frame.setVisible(true);
	

		
		
	

	}
	
	
	
	
}
