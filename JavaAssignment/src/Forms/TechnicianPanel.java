package Forms;
import Classes.*;
import java.util.Date;
import java.awt.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TechnicianPanel extends JPanel {


//    CardLayout cl = new CardLayout();
//    JPanel container = new JPanel(cl);

    JPanel profilePanel, AppointmentPanel, CommentPanel, StatusPanel, FeedbackPanel;

    final int WINDOW_WIDTH = 600;
    final int WINDOW_HEIGHT = 800;

    private JLabel profileTitle;
    
    final Font DEFAULT_FONT = new Font("Serif", Font.PLAIN, 15);
	final Font TITLE_FONT = new Font("Serif", Font.PLAIN, 30);

    private JPanel menuPanel;
    private JButton profileButton;
    private JButton AppointmentButton;
    private JButton StatusButton;
    private JButton FeedbackButton;
    private JButton LogoutButton;
    
    // Profile
 	private JLabel profileTitleLabel;
 	private JLabel profileDescriptionLabel;
 	private JLabel profileNameLabel;
 	private JLabel profileEmailLabel;
 	private JLabel profileContactLabel;
 	private JLabel profilePasswordLabel1;
 	private JLabel profilePasswordLabel2;
 	private JLabel profileIdLabel;
 	private JLabel profileStatusLabel;
 	
 	private JTextField profileTbName;
 	private JTextField profileTbEmail;
 	private JTextField profileTbContact;
 	private JTextField profileTbPassword1;
 	private JTextField profileTbPassword2;
 	private JTextField profileTbId;
 	private JTextField profileTbStatus;
 	
 	private JButton profileEditButton;
 	private JButton profileSaveButton;
 	private JButton profileChangePasswordButton;
 	private JButton profileChangePasswordSaveButton;
 	private JButton profileChangePasswordCancelButton;

 	// Appointment
 	private JLabel appointmentTitleLabel;
 	private JLabel appointmentDateLabel;
 	private JButton commentGoBackButton;
 	private JButton appointmentDateSelectButton;
 	
 	//Status
 	private JLabel statusTitleLabel;
 	private JButton statusSelectButton;
 	private JLabel statusDateLabel;
 	private JButton statusDateSelectButton;
 	private JLabel statusCusId;
 	private JButton statusApplyButton;
 	
 	//feedback
 	private JLabel feedbackTitleLabel;
 	private JLabel feedbackCusId;
 	private JButton feedbackSelectButton;
 	private JLabel feedbackFeedLabel;
 	private JButton feedbackSubmitButton;
 	
 	
 	private User technician;
 	
    //main panel
    public TechnicianPanel(User technician) {
        setLayout(null);
        setBounds(0, 0, 1000, 750);
        
        //store the technician info from User
        this.technician = technician;
        
        initializeComponents();
        JFrame window = new JFrame();
        window.setTitle("Technician");
        window.setSize(1000, 750);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLayout(null);
        window.add(this);
        window.setVisible(true);
    }
    
    private void hideAllPanel() {
    	profilePanel.setVisible(false);
    	AppointmentPanel.setVisible(false);
    	StatusPanel.setVisible(false);
    	FeedbackPanel.setVisible(false);
    }

    public void initializeComponents() {
    	profilePanel = new JPanel();
    	
        profileTitle = new JLabel("Profile");
        profileTitle.setBounds(20, 20, 150, 30);
        this.add(profileTitle);

        menuPanel = new JPanel();
        menuPanel.setBounds(20, 190, 150, 500);
        menuPanel.setLayout(null);
        menuPanel.setBackground(Color.lightGray);
        this.add(menuPanel);
        
        

        profileButton = new JButton("Profile");
        profileButton.setBounds(20, 20, 110, 50);
        profileButton.setBackground(Color.cyan);
        menuPanel.add(profileButton);
        

        AppointmentButton = new JButton("Appointment");
        AppointmentButton.setBounds(20, 90, 110, 50);
        AppointmentButton.setBackground(Color.cyan);
        menuPanel.add(AppointmentButton);

        StatusButton = new JButton("Status");
        StatusButton.setBounds(20, 160, 110, 50);
        StatusButton.setBackground(Color.cyan);
        menuPanel.add(StatusButton);

        FeedbackButton = new JButton("Feedback");
        FeedbackButton.setBounds(20, 230, 110, 50);
        FeedbackButton.setBackground(Color.cyan);
        menuPanel.add(FeedbackButton);
        
//        LogoutButton = new JButton("LogOut");
//        LogoutButton.setBounds(20,310,110,50);
//        LogoutButton.setBackground(Color.cyan);
//        menuPanel.add(LogoutButton);
//        
//        LogoutButton.addActionListener(e -> {
//            cl.show(container, "Home");
//        });
        
        LogoutButton = new JButton("Logout");
        LogoutButton.setLocation(20, 420);
        LogoutButton.setSize(110, 50);
        LogoutButton.setBackground(Color.cyan);
        LogoutButton.addActionListener(e -> {
			if (JOptionPane.showConfirmDialog(null, "Do you want to Logout?","Logout?",2) == 0){
				JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
				frame.dispose();
				new HomePanel();
			}
		});
		menuPanel.add(LogoutButton);
        
     // Profile Panel Components
        profilePanel.setVisible(false);
        profilePanel.setLayout(null);
        profilePanel.setBounds(200,20,760,650);
        
        this.add(profilePanel);
        
        //when profile button click 
        profileButton.addActionListener(e -> {
			profilePanel.setVisible(!profilePanel.isVisible());
		});
		menuPanel.add(profileButton);
        
		//profile panel - label stuff
     	profileTitleLabel = new JLabel("Profile");
    	profileTitleLabel.setLocation(20,0);
     	profileTitleLabel.setSize(200,50);
     	profileTitleLabel.setFont(TITLE_FONT);
     	profilePanel.add(profileTitleLabel);
     	
     		
     	profileDescriptionLabel = new JLabel("Edit Profile");
     	profileDescriptionLabel.setLocation(20, 30);
     	profileDescriptionLabel.setSize(200, 50);
     	profileDescriptionLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileDescriptionLabel);
     		
     	profileNameLabel = new JLabel("Name :");
     	profileNameLabel.setLocation(20, 70);
     	profileNameLabel.setSize(200, 50);
     	profileNameLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileNameLabel);
     		
     	profileTbName = new JTextField();
     	profileTbName.setSize(740, 30);
     	profileTbName.setLocation(20, 110);
     	profileTbName.setFont(DEFAULT_FONT);
     	profileTbName.enable(false);
     	profilePanel.add(profileTbName);
     		
     	profileIdLabel = new JLabel("ID: ");
     	profileIdLabel.setLocation(20, 150);
     	profileIdLabel.setSize(200,50);
     	profileIdLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileIdLabel);
     	
     	profileTbId = new JTextField();
     	profileTbId.setSize(740,30);
     	profileTbId.setLocation(20,190);
     	profileTbId.setFont(DEFAULT_FONT);
     	profileTbId.enable(false);
     	profilePanel.add(profileTbId);
     	
     	profileEmailLabel = new JLabel("Email :");
     	profileEmailLabel.setLocation(20, 240);
     	profileEmailLabel.setSize(200, 50);
     	profileEmailLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileEmailLabel);
     		
     	profileTbEmail = new JTextField();
     	profileTbEmail.setSize(740, 30);
     	profileTbEmail.setLocation(20, 280);
     	profileTbEmail.setFont(DEFAULT_FONT);
     	profileTbEmail.enable(false);
     	profilePanel.add(profileTbEmail);
     		
     	profileContactLabel = new JLabel("Contact :");
     	profileContactLabel.setLocation(20, 320);
     	profileContactLabel.setSize(200, 50);
     	profileContactLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileContactLabel);
     		
     	profileTbContact = new JTextField();
     	profileTbContact.setSize(740, 30);
     	profileTbContact.setLocation(20, 360);
     	profileTbContact.setFont(DEFAULT_FONT);
     	profileTbContact.enable(false);
     	profilePanel.add(profileTbContact);
     	
     	profileStatusLabel = new JLabel("Status: ");
     	profileStatusLabel.setLocation(20,400);
     	profileStatusLabel.setSize(200,50);
     	profileStatusLabel.setFont(DEFAULT_FONT);
     	profilePanel.add(profileStatusLabel);
     	
     	profileTbStatus = new JTextField();
     	profileTbStatus.setSize(740,30);
     	profileTbStatus.setLocation(20,440);
     	profileTbStatus.setFont(DEFAULT_FONT);
     	profileTbStatus.enable(false);
     	profilePanel.add(profileTbStatus);
     		
     	profileEditButton = new JButton("Edit");
     	profileEditButton.setSize(120,50);
     	profileEditButton.setLocation(640, 600);
     	profileEditButton.setFont(DEFAULT_FONT);
     	profileEditButton.setVisible(true);
     	profileEditButton.addActionListener(e ->{
     		profileTbName.enable(true);
     		profileTbEmail.enable(true);
     		profileTbContact.enable(true);
     		profileSaveButton.setVisible(true);
     		profileEditButton.setVisible(false);
     		profileChangePasswordButton.setVisible(false);
     	});
     	profilePanel.add(profileEditButton);
     		
     	profileSaveButton = new JButton("Save");
     	profileSaveButton.setSize(120, 50);
     	profileSaveButton.setLocation(640, 600);
     	profileSaveButton.setFont(DEFAULT_FONT);
     	profileSaveButton.setVisible(false);
     	profileSaveButton.addActionListener(e ->{
     		profileTbName.enable(false);
     		profileTbEmail.enable(false);
     		profileTbContact.enable(false);
     		profileSaveButton.setVisible(false);
     		profileEditButton.setVisible(true);
     		profileChangePasswordButton.setVisible(true);
     	});
     	profilePanel.add(profileSaveButton);
     		
     	//change password
     	profileChangePasswordButton = new JButton("Change Password");
     	profileChangePasswordButton.setSize(120, 50);
     	profileChangePasswordButton.setLocation(500, 600);
     	profileChangePasswordButton.setFont(new Font("Serif", Font.PLAIN, 12));
     	profileChangePasswordButton.setVisible(true);
     	profileChangePasswordButton.addActionListener(e ->{
     		profileNameLabel.setVisible(false);
     		profileEmailLabel.setVisible(false);
     		profileContactLabel.setVisible(false);
     		profileIdLabel.setVisible(false);
     		profileStatusLabel.setVisible(false);
     		
     		profileTbName.setVisible(false);
     		profileTbEmail.setVisible(false);
     		profileTbContact.setVisible(false);
     		profileTbId.setVisible(false);
     		profileTbStatus.setVisible(false);
     		profileSaveButton.setVisible(false);
     		profileEditButton.setVisible(false);
     		profileChangePasswordButton.setVisible(false);
     		profilePasswordLabel1.setVisible(true);
     		profilePasswordLabel2.setVisible(true);
     		profileTbPassword1.setVisible(true);
     		profileTbPassword2.setVisible(true);
     		profileChangePasswordSaveButton.setVisible(true);
     		profileChangePasswordCancelButton.setVisible(true);
     			
     	});
     	profilePanel.add(profileChangePasswordButton);
     		
 		profilePasswordLabel1 = new JLabel("New Password :");
 		profilePasswordLabel1.setLocation(20, 70);
 		profilePasswordLabel1.setSize(200, 50);
 		profilePasswordLabel1.setFont(DEFAULT_FONT);
 		profilePasswordLabel1.setVisible(false);
 		profilePanel.add(profilePasswordLabel1);
 		
 		profileTbPassword1 = new JTextField();
 		profileTbPassword1.setSize(740, 30);
 		profileTbPassword1.setLocation(20, 110);
 		profileTbPassword1.setFont(DEFAULT_FONT);
 		profileTbPassword1.setVisible(false);
 		profilePanel.add(profileTbPassword1);
 		
 		profilePasswordLabel2 = new JLabel("Confirm New Password:");
 		profilePasswordLabel2.setLocation(20, 150);
 		profilePasswordLabel2.setSize(200, 50);
 		profilePasswordLabel2.setFont(DEFAULT_FONT);
 		profilePasswordLabel2.setVisible(false);
 		profilePanel.add(profilePasswordLabel2);
 		
 		profileTbPassword2 = new JTextField();
 		profileTbPassword2.setSize(740, 30);
 		profileTbPassword2.setLocation(20, 190);
 		profileTbPassword2.setFont(DEFAULT_FONT);
 		profileTbPassword2.setVisible(false);
 		profilePanel.add(profileTbPassword2);
 		
 		//save password button
 		profileChangePasswordSaveButton = new JButton("Save Password");
 		profileChangePasswordSaveButton.setSize(120, 50);
 		profileChangePasswordSaveButton.setLocation(500, 350);
 		profileChangePasswordSaveButton.setFont(new Font("Serif", Font.PLAIN, 12));
 		profileChangePasswordSaveButton.setVisible(false);
 		profileChangePasswordSaveButton.addActionListener(e ->{
 			if (profileTbPassword1.getText().isBlank()|| profileTbPassword2.getText().isBlank()){
 				JOptionPane.showMessageDialog(null, "Please enter password!", "Change Password Failed!", 2);
 			}
 			else if (!profileTbPassword1.getText().equals(profileTbPassword2.getText())){
 				JOptionPane.showMessageDialog(null, "Passwords must be the same!", "Change Password Failed!", 2);
 			}
 			else {
 				if (JOptionPane.showConfirmDialog(null, "Are you sure you want to change password?", "Change Password?", 2) ==0) {
 					JOptionPane.showMessageDialog(null, "Passwords Changed Successfully!", "Success!", 1);
 				}
 				profileNameLabel.setVisible(true);
 				profileEmailLabel.setVisible(true);
 				profileContactLabel.setVisible(true);
 				profileTbName.setVisible(true);
 				profileTbEmail.setVisible(true);
 				profileTbContact.setVisible(true);
 				profileSaveButton.setVisible(false);
 				profileEditButton.setVisible(true);
 				profileChangePasswordButton.setVisible(true);
 				profilePasswordLabel1.setVisible(false);
 				profilePasswordLabel2.setVisible(false);
 				profileTbPassword1.setVisible(false);
 				profileTbPassword2.setVisible(false);
 				profileChangePasswordSaveButton.setVisible(false);
 				profileChangePasswordCancelButton.setVisible(false);
 				profileTbPassword1.setText(null);
 				profileTbPassword2.setText(null);
 			}
 			
 		});
 		profilePanel.add(profileChangePasswordSaveButton);
 		
 		profileChangePasswordCancelButton = new JButton("Cancel");
 		profileChangePasswordCancelButton.setSize(120,50);
 		profileChangePasswordCancelButton.setLocation(640, 350);
 		profileChangePasswordCancelButton.setFont(DEFAULT_FONT);
 		profileChangePasswordCancelButton.setVisible(false);
 		profileChangePasswordCancelButton.addActionListener(e ->{
 			profileNameLabel.setVisible(true);
 			profileEmailLabel.setVisible(true);
 			profileContactLabel.setVisible(true);
 			profileStatusLabel.setVisible(true);
 			profileIdLabel.setVisible(true);
 			
 			profileTbName.setVisible(true);
 			profileTbEmail.setVisible(true);
 			profileTbContact.setVisible(true);
 			profileTbId.setVisible(true);
 			profileTbStatus.setVisible(true);
 			
 			profileSaveButton.setVisible(false);
 			profileEditButton.setVisible(true);
 			profileChangePasswordButton.setVisible(true);
 			profilePasswordLabel1.setVisible(false);
 			profilePasswordLabel2.setVisible(false);
 			profileTbPassword1.setVisible(false);
 			profileTbPassword2.setVisible(false);
 			profileChangePasswordSaveButton.setVisible(false);
 			profileChangePasswordCancelButton.setVisible(false);
 			profileTbPassword1.setText(null);
 			profileTbPassword2.setText(null);
 		});
 		profilePanel.add(profileChangePasswordCancelButton);
 		GetProfileInfo(this.technician);
 		
 	// appointment Panel Components
 		AppointmentPanel = new JPanel();
 		
 		AppointmentPanel.setVisible(false);
 		AppointmentPanel.setLayout(null);
 		AppointmentPanel.setBounds(200,20,760,650);
        
        this.add(AppointmentPanel);
        
        //when profile button click 
        
        AppointmentButton.addActionListener(e -> {
        	hideAllPanel();
        	AppointmentPanel.setVisible(true);
		});
        
		menuPanel.add(AppointmentButton);
 		
		
		//appointment - label stuff
		appointmentTitleLabel = new JLabel("Appointment");
		appointmentTitleLabel.setLocation(20,0);
		appointmentTitleLabel.setSize(200,50);
		appointmentTitleLabel.setFont(TITLE_FONT);
		AppointmentPanel.add(appointmentTitleLabel);
		
		appointmentDateLabel = new JLabel("Select Date");
		appointmentDateLabel.setLocation(20,40);
		appointmentDateLabel.setSize(200,50);
		appointmentDateLabel.setFont(DEFAULT_FONT);
		AppointmentPanel.add(appointmentDateLabel);
		
		JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
		JSpinner.DateEditor editor = new JSpinner.DateEditor(dateSpinner, "yyyy-MM-dd");
		dateSpinner.setEditor(editor);
		dateSpinner.setLocation(20,90);
		dateSpinner.setSize(100,60);
		AppointmentPanel.add(dateSpinner);
		
		appointmentDateSelectButton = new JButton("Select");
		appointmentDateSelectButton.setLocation(150, 100);
		appointmentDateSelectButton.setSize(80, 50);
		appointmentDateSelectButton.setBackground(Color.cyan);
		AppointmentPanel.add(appointmentDateSelectButton);
		
		//add table
//		String[] columns = {
//			    "ID", "Customer Name", "Number Plate", "Date", "Time",
//			    "Appointment Type", "Status", "Customer Comment"
//			};
//
//			DefaultTableModel model = new DefaultTableModel(columns, 0);
//			JTable appointmentTable = new JTable(model);
//
//			JScrollPane scrollPane = new JScrollPane(appointmentTable);
//			scrollPane.setBounds(20, 180, 700, 300);
//
//			AppointmentPanel.add(scrollPane);
//			
//		List<Appointment> appointments = FileManager.readAppointments();
//		for (Appointment appointment : appointments) {
//			if (appointment.getCustomerId() == customer.GetId() && appointment.getStatus() == true) {
//				model.addRow(new Object[] {
//					appointment.getAppointmentId(), //get appointment id
//					FileManager.readAppointmentById(appointment.getAppointmentId()).getNumberPlate(), //get number plate
//					appointment.getPaymentDate().getFullTime(),//time and date
//					appointment.getAppointmentType(),//appointment type
//					appointment.getStatus(),//status
//					comment.getCommentText)//customer comment
//				});
//			}
//		}
//		return model;
		
		// 其他组件初始化（profile panel, menu panel 等）

	    // 创建 JTable
	    String[] columns = {"ID", "Customer Name", "Number Plate", "Date", "Time", "Appointment Type", "Status", "Customer Comment"};
	    DefaultTableModel model = new DefaultTableModel(columns, 0);
	    JTable appointmentTable = new JTable(model);
//
//	    // 设置表格的滚动面板
	    JScrollPane scrollPane = new JScrollPane(appointmentTable);
	    scrollPane.setBounds(20, 180, 700, 300);  // 设置表格的大小和位置
	    AppointmentPanel.add(scrollPane);

	    //undone appointment table
//	    // 向表格中添加数据（假设通过读取文件填充）
//	    List<Appointment> appointments = FileManager.readAppointments();
//	    for (Appointment app : appointments) {
//	        model.addRow(new Object[]{
//	            app.getAppointmentId(),
//				FileManager.readUserById(appointment.getCustomerId()).GetName(),
//	            app.getNumberPlate(),
//	            app.getDate(), // 假设 DateTime 已经有 toString() 方法
//	            "Time",  // 这里你需要处理具体时间字段
//	            app.getAppointmentType(),
//	            app.getStatus(),
//	            "View"  // 这一列会显示为按钮
//	        });
//	    }
//
//	    // 为 View 按钮设置 Renderer
//	    appointmentTable.getColumnModel().getColumn(7).setCellRenderer(
//	    	    new DefaultTableCellRenderer() {
//	    	    	@Override
//	    	    	public Component getTableCellRendererComponent(
//	    	    	        JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
//
//	    	    	    // 给该列添加按钮
//	    	    	    JButton button = new JButton("View");
//	    	    	    return button;
//	    	    	}
//	    	    }
//	    	);
//	    
//	    // 为点击 "View" 按钮添加 MouseListener
//	    appointmentTable.addMouseListener(new java.awt.event.MouseAdapter() {
//	        public void mouseClicked(java.awt.event.MouseEvent e) {
//	            int row = appointmentTable.getSelectedRow();
//	            int col = appointmentTable.getSelectedColumn();
//
//	            if (col == 7) {  // "Customer Comment"列
//	                System.out.println("Clicked View");
//
//	                hideAllPanel();  // 隐藏其他 panel
//	                CommentPanel.setVisible(true);  // 显示 CommentPanel
//	            }
//	        }
//	    });
//			
////			//add table button for comment
////			appointmentTable.getColumnModel().getColumn(7).setCellRenderer(
////				    new javax.swing.table.DefaultTableCellRenderer() {
////				        @Override
////				        public Component getTableCellRendererComponent(
////				                JTable table, Object value,
////				                boolean isSelected, boolean hasFocus,
////				                int row, int column) {
////
////				            JButton button = new JButton("View");
////				            return button;
////				        }
////				    }
////				);
//			
//	    appointmentTable.addMouseListener(new java.awt.event.MouseAdapter() {
//	        public void mouseClicked(java.awt.event.MouseEvent e) {
//
//	            int row = appointmentTable.getSelectedRow();
//	            int col = appointmentTable.getSelectedColumn();
//
//	            // 检查是否点击的是 "Customer Comment" 列
//	            if (col == 7) {
//	                System.out.println("Clicked View");
//
//	                // 隐藏所有面板
//	                hideAllPanel();
//
//	                // 显示 CommentPanel
//	                CommentPanel.setVisible(true);
//
//	                // 获取点击的行数据
//	                String appointmentId = appointmentTable.getValueAt(row, 0).toString();
//
//	                // 根据 ID 加载评论
//	                loadComment(appointmentId);
//	            }
//	        }
//	    });
		
//			
//		
		//comment Panel Components
		CommentPanel = new JPanel();
		CommentPanel.setLayout(new BorderLayout()); // 可以根据需要调整布局
		CommentPanel.setBounds(200,20,760,650);
		CommentPanel.setVisible(false);
		this.add(CommentPanel);
//		
		//status Panel Components
    	StatusPanel = new JPanel();
    	
    	StatusPanel = new JPanel();
 		
    	StatusPanel.setVisible(false);
    	StatusPanel.setLayout(null);
    	StatusPanel.setBounds(200,20,760,650);
        
        this.add(StatusPanel);
        
        //when profile button click 
        
        StatusButton.addActionListener(e -> {
        	hideAllPanel();
        	StatusPanel.setVisible(true);
		});
        
		menuPanel.add(StatusButton);
 		
		
		//status - label stuff
		statusTitleLabel = new JLabel("Status");
		statusTitleLabel.setLocation(20,0);
		statusTitleLabel.setSize(200,50);
		statusTitleLabel.setFont(TITLE_FONT);
		StatusPanel.add(statusTitleLabel);
		
		statusCusId = new JLabel("Customer ID:");
		statusCusId.setLocation(20,80);
		statusCusId.setSize(200,50);
		statusCusId.setFont(DEFAULT_FONT);
		StatusPanel.add(statusCusId);
		
		JSpinner dateSpinner2 = new JSpinner(new SpinnerDateModel());
		JSpinner.DateEditor editor2 = new JSpinner.DateEditor(dateSpinner2, "yyyy-MM-dd");
		dateSpinner2.setEditor(editor2);
		dateSpinner2.setLocation(20,130);
		dateSpinner2.setSize(100,60);
		StatusPanel.add(dateSpinner2);
		
		statusDateSelectButton = new JButton("Select");
		statusDateSelectButton.setLocation(150, 130);
		statusDateSelectButton.setSize(80, 50);
		statusDateSelectButton.setBackground(Color.cyan);
		StatusPanel.add(statusDateSelectButton);
		
		String[] columns2 = {"ID", "Customer Name", "Number Plate", "Date", "Time", "Appointment Type", "Status"};
	    DefaultTableModel model2 = new DefaultTableModel(columns2, 0);
	    JTable statusTable = new JTable(model2);
//
//	    // 设置表格的滚动面板
	    JScrollPane scrollPane2 = new JScrollPane(statusTable);
	    scrollPane2.setBounds(20, 200, 700, 300);  // 设置表格的大小和位置
	    StatusPanel.add(scrollPane2);
	    
	    statusApplyButton = new JButton("Apply");
	    statusApplyButton.setLocation(500, 500);
	    statusApplyButton.setSize(80, 50);
	    statusApplyButton.setBackground(Color.cyan);
		StatusPanel.add(statusApplyButton);
		
		//feedback Panel Components
		FeedbackPanel = new JPanel();
		
		FeedbackPanel.setVisible(false);
		FeedbackPanel.setLayout(null);
		FeedbackPanel.setBounds(200,20,760,650);

		this.add(FeedbackPanel);

		FeedbackButton.addActionListener(e -> {
		    hideAllPanel();
		    FeedbackPanel.setVisible(true);
		});
		
		
		feedbackTitleLabel = new JLabel("Feedback");
		feedbackTitleLabel.setLocation(20,0);
		feedbackTitleLabel.setSize(200,50);
		feedbackTitleLabel.setFont(TITLE_FONT);
		FeedbackPanel.add(feedbackTitleLabel);
		
		feedbackCusId = new JLabel("Customer ID:");
		feedbackCusId.setLocation(20,80);
		feedbackCusId.setSize(200,50);
		feedbackCusId.setFont(DEFAULT_FONT);
		FeedbackPanel.add(feedbackCusId);
		
		JSpinner dateSpinner3 = new JSpinner(new SpinnerDateModel());
		JSpinner.DateEditor editor3 = new JSpinner.DateEditor(dateSpinner3, "yyyy-MM-dd");
		dateSpinner3.setEditor(editor3);
		dateSpinner3.setLocation(20,130);
		dateSpinner3.setSize(100,60);
		FeedbackPanel.add(dateSpinner3);
		
		feedbackSelectButton = new JButton("Select");
		feedbackSelectButton.setLocation(150, 130);
		feedbackSelectButton.setSize(80, 50);
		feedbackSelectButton.setBackground(Color.cyan);
		FeedbackPanel.add(feedbackSelectButton);
		
		feedbackFeedLabel = new JLabel("Feedback");
		feedbackFeedLabel.setLocation(20,200);
		feedbackFeedLabel.setSize(200,50);
		feedbackFeedLabel.setFont(DEFAULT_FONT);
		FeedbackPanel.add(feedbackFeedLabel);
		
		
//		
 	}
//    
//    private void loadComment(String appointmentId) {
//        // 读取评论数据并显示
//        try {
//            BufferedReader br = new BufferedReader(new FileReader("comments.dat"));
//            String line;
//
//            while ((line = br.readLine()) != null) {
//                String[] data = line.split(",");
//                if (data[0].equals(appointmentId)) {
//                    String comment = data[2];  // 假设评论存储在第 3 列
//                    JLabel commentLabel = new JLabel("Comment: " + comment);
//                    commentLabel.setBounds(20, 50, 500, 30);
//
//                    CommentPanel.removeAll();   // 清空面板
//                    CommentPanel.add(commentLabel);
//
//                    CommentPanel.revalidate();
//                    CommentPanel.repaint();
//
//                    break;
//                }
//            }
//
//            br.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    
    
    //profile - get
    private void GetProfileInfo(User technician) {
		profileTbName.setText(technician.GetName());
		profileTbEmail.setText(technician.GetEmail());
		profileTbContact.setText(technician.GetContact());
		profileTbId.setText(String.valueOf(technician.GetId()));
	}
    

    public static void main(String[] args) {
    }
}