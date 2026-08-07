package onlineExaminationSystem;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;

public class ProfileFrame extends JFrame {
	
	private User user;

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldDisplayName;
	private JPasswordField passwordField;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					ProfileFrame frame = new ProfileFrame();
//					frame.setVisible(true);
//				} catch (Exception e) {
//					e.printStackTrace();
//				}
//			}
//		});
//	}

	/**
	 * Create the frame.
	 */
	public ProfileFrame(User user) {
		this.user = user;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 350);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelStudentProfile = new JLabel("Student Profile");
		LabelStudentProfile.setFont(new Font("SansSerif", Font.BOLD, 20));
		LabelStudentProfile.setBounds(147, 11, 150, 26);
		contentPane.add(LabelStudentProfile);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		
		JLabel Labelwelcome = new JLabel("Welcome," + user.getDisplayName());
		Labelwelcome.setFont(new Font("SansSerif", Font.BOLD, 14));
		Labelwelcome.setBounds(38, 60, 191, 19);
		contentPane.add(Labelwelcome);
		
		JLabel LabelDisplayname = new JLabel("Display Name:");
		LabelDisplayname.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelDisplayname.setBounds(38, 116, 118, 19);
		contentPane.add(LabelDisplayname);
		
		JLabel LabelPassword = new JLabel("New Password: ");
		LabelPassword.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelPassword.setBounds(38, 158, 132, 19);
		contentPane.add(LabelPassword);
		
		textFieldDisplayName = new JTextField();
		textFieldDisplayName.setBounds(195, 116, 191, 26);
		contentPane.add(textFieldDisplayName);
		textFieldDisplayName.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(195, 159, 191, 26);
		contentPane.add(passwordField);
		
		JButton btnUpdateProfile = new JButton("Update Profile");
		btnUpdateProfile.setFont(new Font("SansSerif", Font.BOLD, 18));
		btnUpdateProfile.setBounds(38, 224, 165, 33);
		contentPane.add(btnUpdateProfile);
		
		JButton btnStartExam = new JButton("Start Exam");
		btnStartExam.setFont(new Font("SansSerif", Font.BOLD, 18));
		btnStartExam.setBounds(229, 224, 157, 33);
		contentPane.add(btnStartExam);
		
		btnUpdateProfile.addActionListener(e -> updateProfile());
		
		btnStartExam.addActionListener(e -> startExam());
		
		getContentPane().add(panel);
		setVisible(true);
		
	}


	private void updateProfile() {
		
		String displayName = textFieldDisplayName.getText().trim();
		String password = new String(passwordField.getPassword());
		
		if(displayName.isEmpty() || password.isEmpty()) {
			
			JOptionPane.showMessageDialog(this, "Please fill all fields.", "Warning", JOptionPane.WARNING_MESSAGE);
			
			return;
		}
		
		user.setDisplayName(displayName);
		user.setPassword(password);
		
		JOptionPane.showMessageDialog(this, "Profile updated successfully!");
		
	}
	
	private void startExam() {
		dispose();
		new ExamFrame(user);
	}

}
