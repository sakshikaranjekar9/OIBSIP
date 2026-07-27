package online_Reservation_System;

import java.awt.EventQueue;     

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import online_Reservation_System_Dao.LoginDao;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;


public class Login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldUsername;
	private JPasswordField passwordField;

	// Launch Application
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelUsername = new JLabel("Username:");
		LabelUsername.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelUsername.setBounds(52, 50, 103, 27);
		contentPane.add(LabelUsername);
		
		JLabel LabelPassword = new JLabel("Password:");
		LabelPassword.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelPassword.setBounds(52, 107, 103, 27);
		contentPane.add(LabelPassword);
		
		textFieldUsername = new JTextField();
		textFieldUsername.setBounds(190, 52, 160, 27);
		contentPane.add(textFieldUsername);
		textFieldUsername.setColumns(10);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String username = textFieldUsername.getText();
				String password = String.valueOf(passwordField.getPassword());

				LoginDao dao = new LoginDao();

				if (dao.validateLogin(username, password)) {

				    JOptionPane.showMessageDialog(null, "Login Successful");

				    ReservationForm reservation = new ReservationForm();
				    reservation.setVisible(true);

				    dispose();

				} else {

				    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
				}
				
			}
		});
		btnLogin.setFont(new Font("SansSerif", Font.BOLD, 17));
		btnLogin.setBounds(81, 167, 110, 36);
		contentPane.add(btnLogin);
		
		JButton btnReset = new JButton("Reset");
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textFieldUsername.setText(null);
				passwordField.setText(null);
			}
		});
		btnReset.setFont(new Font("SansSerif", Font.BOLD, 17));
		btnReset.setBounds(227, 167, 110, 36);
		contentPane.add(btnReset);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(190, 107, 160, 25);
		contentPane.add(passwordField);
		
		JLabel lblNewLabel_2 = new JLabel("Online Reservation");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_2.setBounds(135, 11, 178, 14);
		contentPane.add(lblNewLabel_2);
		
		

	}
	
	
	
}
