package onlineExaminationSystem;

import java.awt.EventQueue; 
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class ResultFrame extends JFrame {

	private User user;
	private List<Question> questions;
	private long timeTakenSeconds;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int score;

	/**
	 * Launch the application.
	 */
//	public static void main(String[] args) {
//		EventQueue.invokeLater(new Runnable() {
//			public void run() {
//				try {
//					ResultFrame frame = new ResultFrame();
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
	public ResultFrame(User user, List<Question>questions, long timeTakenSeconds) {
		
		this.user = user;
		this.questions = questions;
		this.timeTakenSeconds = timeTakenSeconds;
		
		createGUI();
		setVisible(true);

	}

	private void createGUI() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 430, 411);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
//		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelExamresult = new JLabel("Examination Result");
		LabelExamresult.setFont(new Font("SansSerif", Font.BOLD, 20));
		LabelExamresult.setBounds(116, 22, 203, 40);
		contentPane.add(LabelExamresult);
		
		JLabel LabelStudent = new JLabel("Student: " + user.getDisplayName());
		LabelStudent.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelStudent.setBounds(24, 73, 154, 14);
		contentPane.add(LabelStudent);
		
		int score = calculateScore();
		JLabel LabelScore = new JLabel("Score: " + score + " out of " + questions.size());
		LabelScore.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelScore.setBounds(23, 117, 267, 20);
		contentPane.add(LabelScore);
		
		long minutes = timeTakenSeconds / 60;
		long seconds = timeTakenSeconds % 60;
		
		JLabel LabelTimelbl = new JLabel(String.format("Time Taken: %02d minutes %02d seconds", minutes, seconds));
		LabelTimelbl.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelTimelbl.setBounds(24, 158, 283, 14);
		contentPane.add(LabelTimelbl);
		
		int correct = score;
		JLabel LabelCorrectAns = new JLabel("Correct answers:  " + correct);
		LabelCorrectAns.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelCorrectAns.setBounds(24, 187, 250, 27);
		contentPane.add(LabelCorrectAns);
		
		int incorrect = questions.size() - correct;
		JLabel LabelIncorrectAns = new JLabel("Incorrect answers: " + incorrect);
		LabelIncorrectAns.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelIncorrectAns.setBounds(24, 225, 231, 20);
		contentPane.add(LabelIncorrectAns);
		
		JLabel LabelBreakdown = new JLabel("Question Breakdown:");
		LabelBreakdown.setFont(new Font("SansSerif", Font.BOLD, 15));
		LabelBreakdown.setBounds(24, 269, 171, 20);
		contentPane.add(LabelBreakdown);
		
		JTextArea breakdownArea = new JTextArea();
		breakdownArea.setFont(new Font("SansSerif", Font.BOLD, 13));
//		breakdownArea.setBounds(205, 235, 178, 22);
		breakdownArea.setEditable(false);
		contentPane.add(breakdownArea);
		
		StringBuilder breakdown = new StringBuilder();
		
		for(int i = 0; i<questions.size(); i++) {
			Question question = questions.get(i);
			
			breakdown.append("Question ").append(i + 1).append(" - ");
			
			if(question.isCorrect()) {
				breakdown.append("correct");
			}else {
				breakdown.append("Incorrect");
			}
			breakdown.append("\n");
		}
		
		breakdownArea.setText(breakdown.toString());
		
		JScrollPane scrollPane = new JScrollPane(breakdownArea);
		scrollPane.setBounds(205, 268, 178, 70);
		contentPane.add(scrollPane);
		
		JButton btnLogout = new JButton("Logout");
		btnLogout.setFont(new Font("SansSerif", Font.BOLD, 18));
		btnLogout.setBounds(33, 316, 108, 33);
		contentPane.add(btnLogout);
		
		btnLogout.addActionListener(e -> logout());
		getContentPane().add(contentPane);
		
		
	}
	

	private int calculateScore() {
		int score =0;
		
		for(Question question: questions) {
			if(question.isCorrect()) {
				score++;
			}
		}
		return score;
	}
	

	private void logout() {
		int result = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
		
		if(result == JOptionPane.YES_OPTION) {
			dispose();
			
			new LoginFrame();
		}
	}
}
