package onlineExaminationSystem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;

public class LoginFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldUsername;
	private JPasswordField passwordField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginFrame frame = new LoginFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 424, 311);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelWelcome = new JLabel("Welcome");
		LabelWelcome.setFont(new Font("SansSerif", Font.BOLD, 20));
		LabelWelcome.setBounds(171, 11, 110, 26);
		contentPane.add(LabelWelcome);
		
		JLabel LabelTitle = new JLabel("Online Examination System");
		LabelTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
		LabelTitle.setBounds(102, 43, 243, 19);
		contentPane.add(LabelTitle);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		
		JLabel LabelUsername = new JLabel("Username:");
		LabelUsername.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelUsername.setBounds(44, 92, 102, 26);
		contentPane.add(LabelUsername);
		
		JLabel LabelPassword = new JLabel("Password:");
		LabelPassword.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelPassword.setBounds(44, 136, 102, 26);
		contentPane.add(LabelPassword);
		
		textFieldUsername = new JTextField();
		textFieldUsername.setBounds(171, 94, 174, 26);
		contentPane.add(textFieldUsername);
		textFieldUsername.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(171, 138, 174, 26);
		contentPane.add(passwordField);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.setFont(new Font("SansSerif", Font.BOLD, 18));
		btnLogin.setBounds(75, 204, 102, 33);
		contentPane.add(btnLogin);
		
		JButton btnReset = new JButton("Reset");
		btnReset.setFont(new Font("SansSerif", Font.BOLD, 18));
		btnReset.setBounds(211, 204, 102, 33);
		contentPane.add(btnReset);
		
		btnLogin.addActionListener(e -> login());
		
		btnReset.addActionListener(e -> System.exit(0));
		
		add(panel);
		setVisible(true);

	}

	private void login() {
		
		String username = textFieldUsername.getText();
		String password = new String(passwordField.getPassword());
		
		if(username.equals("student") && password.equals("321")) {
			
			User user = new User(username, password, "student");
			
			dispose();
			
			new ProfileFrame(user);
			
		}else {
			JOptionPane.showMessageDialog(this, "Invalid username or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
		}
	}
}
