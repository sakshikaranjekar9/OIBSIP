package online_Reservation_System;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import online_Reservation_System_Dao.ReservationDao;
import online_Reservation_System_Model.Reservation;

public class CancellationForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldPNR;
	private JTextField textFieldPassenger;
	private JTextField textFieldTrainNum;
	private JTextField textFieldTrainName;
	private JTextField textFieldClassType;
	private JTextField textFieldDateOfJourney;
	private JTextField textFieldSourceStation;
	private JTextField textFieldDestinationStation;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CancellationForm frame = new CancellationForm();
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
	public CancellationForm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 469, 487);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelCancellationForm = new JLabel("Reservation Cancellation");
		LabelCancellationForm.setFont(new Font("SansSerif", Font.BOLD, 18));
		LabelCancellationForm.setBounds(99, 21, 250, 29);
		contentPane.add(LabelCancellationForm);
		
		JLabel LabelPNRNumber = new JLabel("PNR Number");
		LabelPNRNumber.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelPNRNumber.setBounds(22, 73, 92, 23);
		contentPane.add(LabelPNRNumber);
		
		JLabel LabelPassenger = new JLabel("Passenger");
		LabelPassenger.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelPassenger.setBounds(22, 114, 81, 18);
		contentPane.add(LabelPassenger);
		
		JLabel LabelTrainNumber = new JLabel("Train Number");
		LabelTrainNumber.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelTrainNumber.setBounds(22, 149, 92, 18);
		contentPane.add(LabelTrainNumber);
		
		JLabel LabelTrainName = new JLabel("Train Name");
		LabelTrainName.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelTrainName.setBounds(22, 191, 81, 18);
		contentPane.add(LabelTrainName);
		
		JLabel LabelClassType = new JLabel("Class Type");
		LabelClassType.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelClassType.setBounds(22, 230, 81, 18);
		contentPane.add(LabelClassType);
		
		JLabel LabelDateOfJourney = new JLabel("Date Of Journey");
		LabelDateOfJourney.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelDateOfJourney.setBounds(22, 273, 118, 18);
		contentPane.add(LabelDateOfJourney);
		
		JLabel LabelSourceStation = new JLabel("Source Station");
		LabelSourceStation.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelSourceStation.setBounds(22, 316, 106, 18);
		contentPane.add(LabelSourceStation);
		
		JLabel LabelDestinationStation = new JLabel("Destination Station");
		LabelDestinationStation.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelDestinationStation.setBounds(22, 356, 133, 23);
		contentPane.add(LabelDestinationStation);
		
		textFieldPNR = new JTextField();
		textFieldPNR.setBounds(165, 74, 118, 23);
		contentPane.add(textFieldPNR);
		textFieldPNR.setColumns(10);
		
		JButton btnNewButtonFetch = new JButton("Fetch");
		btnNewButtonFetch.setFont(new Font("SansSerif", Font.BOLD, 14));
		btnNewButtonFetch.setBounds(312, 71, 92, 25);
		contentPane.add(btnNewButtonFetch);
		
		btnNewButtonFetch.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				String pnr = textFieldPNR.getText().trim();
				
				if(pnr.isEmpty()) {
					JOptionPane.showMessageDialog(null, "Enter PNR Number");
					return;
				}
				
				ReservationDao dao =new ReservationDao();
				
				Reservation reservation = dao.getReservationByPNR(pnr);
				
				if(reservation != null) {
					
					textFieldPassenger.setText(reservation.getPassengerName());
					textFieldTrainNum.setText(String.valueOf(reservation.getTrainNumber()));
	                textFieldTrainName.setText(reservation.getTrainName());
	                textFieldClassType.setText(reservation.getClassType());
	                textFieldDateOfJourney.setText(reservation.getDateOfJourney());
	                textFieldSourceStation.setText(reservation.getSourceStation());
	                textFieldDestinationStation.setText(reservation.getDestinationStation());
				}
				else {
					JOptionPane.showMessageDialog(null, "PNR Not Found");
				}
			}
		});
		
		textFieldPassenger = new JTextField();
		textFieldPassenger.setEditable(false);
		textFieldPassenger.setBounds(165, 114, 239, 23);
		contentPane.add(textFieldPassenger);
		textFieldPassenger.setColumns(10);
		
		textFieldTrainNum = new JTextField();
		textFieldTrainNum.setEditable(false);
		textFieldTrainNum.setColumns(10);
		textFieldTrainNum.setBounds(165, 148, 239, 23);
		contentPane.add(textFieldTrainNum);
		
		textFieldTrainName = new JTextField();
		textFieldTrainName.setEditable(false);
		textFieldTrainName.setColumns(10);
		textFieldTrainName.setBounds(165, 190, 239, 23);
		contentPane.add(textFieldTrainName);
		
		textFieldClassType = new JTextField();
		textFieldClassType.setEditable(false);
		textFieldClassType.setColumns(10);
		textFieldClassType.setBounds(165, 229, 239, 23);
		contentPane.add(textFieldClassType);
		
		textFieldDateOfJourney = new JTextField();
		textFieldDateOfJourney.setEditable(false);
		textFieldDateOfJourney.setColumns(10);
		textFieldDateOfJourney.setBounds(165, 272, 239, 23);
		contentPane.add(textFieldDateOfJourney);
		
		textFieldSourceStation = new JTextField();
		textFieldSourceStation.setEditable(false);
		textFieldSourceStation.setColumns(10);
		textFieldSourceStation.setBounds(165, 315, 239, 23);
		contentPane.add(textFieldSourceStation);
		
		textFieldDestinationStation = new JTextField();
		textFieldDestinationStation.setEditable(false);
		textFieldDestinationStation.setColumns(10);
		textFieldDestinationStation.setBounds(165, 357, 239, 23);
		contentPane.add(textFieldDestinationStation);
		
		JButton btnCancellation = new JButton("Confirm Cancellation");
		btnCancellation.setFont(new Font("SansSerif", Font.BOLD, 15));
		btnCancellation.setBounds(130, 394, 199, 29);
		contentPane.add(btnCancellation);
		
		btnCancellation.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				String pnr = textFieldPNR.getText().trim();
				
				if(pnr.isEmpty()) {
					
					JOptionPane.showMessageDialog(null, "Please enter PNR Number");
					
					return;
				}
				
				int choice = JOptionPane.showConfirmDialog(null, "Are you sure you want to cancel this reservation?", "Confirm Cancellation", JOptionPane.YES_NO_OPTION);
				
				if(choice == JOptionPane.YES_OPTION) {
					
					ReservationDao dao = new ReservationDao();
					
					boolean status = dao.cancelReservation(pnr);
					
					if(status) {
						
						JOptionPane.showMessageDialog(null, "Reservation Cancelled Successfully");
						
						//Clear all fields
						textFieldPNR.setText("");
						textFieldPassenger.setText("");
			            textFieldTrainNum.setText("");
			            textFieldTrainName.setText("");
			            textFieldClassType.setText("");
			            textFieldDateOfJourney.setText("");
			            textFieldSourceStation.setText("");
			            textFieldDestinationStation.setText("");

					}else {
						JOptionPane.showMessageDialog(null, "PNR Not Found!");
					}
				}
			}
		});
		

	}
}
