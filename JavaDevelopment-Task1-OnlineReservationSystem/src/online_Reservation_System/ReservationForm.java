package online_Reservation_System;

import java.awt.EventQueue;   
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import online_Reservation_System_Dao.ReservationDao;
import online_Reservation_System_Model.Reservation;
import online_Reservation_System_Util.PNRGenerator;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.DefaultComboBoxModel;

public class ReservationForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldPassengerName;
	private JTextField textFieldTrainNumber;
	private JTextField textFieldTrainName;
	private JTextField textFieldDateOfJourney;
	private JTextField textFieldSourceStation;
	private JTextField textFieldDestinationStation;

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ReservationForm frame = new ReservationForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	
	public ReservationForm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 496, 477);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel LabelTRS = new JLabel("Train Reservation Form");
		LabelTRS.setFont(new Font("SansSerif", Font.BOLD, 17));
		LabelTRS.setBounds(125, 37, 264, 30);
		contentPane.add(LabelTRS);
		
		//Passenger Name
		JLabel LabelPassengerName = new JLabel("Passenger Name: ");
		LabelPassengerName.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelPassengerName.setBounds(41, 97, 141, 30);
		contentPane.add(LabelPassengerName);
		
		//Train Number
		JLabel LabelTrainNumber = new JLabel("Train Number: ");
		LabelTrainNumber.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelTrainNumber.setBounds(41, 138, 141, 20);
		contentPane.add(LabelTrainNumber);
		
		//Train Name
		JLabel LabelTrainName = new JLabel("Train Name: ");
		LabelTrainName.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelTrainName.setBounds(41, 169, 141, 29);
		contentPane.add(LabelTrainName);
		
		//Class Type
		JLabel LabelClassType = new JLabel("Class Type:");
		LabelClassType.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelClassType.setBounds(41, 205, 141, 29);
		contentPane.add(LabelClassType);
		
		//Date of Journey
		JLabel LabelDateOfJourney = new JLabel("Date of Journey(yyyy-MM-dd):");
		LabelDateOfJourney.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelDateOfJourney.setBounds(41, 240, 196, 30);
		contentPane.add(LabelDateOfJourney);
		
		//Source Station
		JLabel LabelSourceStation = new JLabel("Source Station: ");
		LabelSourceStation.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelSourceStation.setBounds(41, 276, 141, 29);
		contentPane.add(LabelSourceStation);
		
		//Destination
		JLabel LabelDestinationStation = new JLabel("Destination Station: ");
		LabelDestinationStation.setFont(new Font("SansSerif", Font.BOLD, 13));
		LabelDestinationStation.setBounds(41, 309, 170, 29);
		contentPane.add(LabelDestinationStation);
		
		//Text Fields
		
		//Passenger name text
		textFieldPassengerName = new JTextField();
		textFieldPassengerName.setBounds(245, 103, 201, 20);
		contentPane.add(textFieldPassengerName);
		textFieldPassengerName.setColumns(10);
		
		//Train number text
		textFieldTrainNumber = new JTextField();
		textFieldTrainNumber.setColumns(10);
		textFieldTrainNumber.setBounds(245, 139, 201, 20);
		contentPane.add(textFieldTrainNumber);
		
		//Train name text
		textFieldTrainName = new JTextField();
		textFieldTrainName.setColumns(10);
		textFieldTrainName.setBounds(245, 174, 201, 20);
		contentPane.add(textFieldTrainName);
		textFieldTrainName.setEditable(false);
		
		//Journey date text
		textFieldDateOfJourney = new JTextField();
		textFieldDateOfJourney.setColumns(10);
		textFieldDateOfJourney.setBounds(245, 246, 201, 20);
		contentPane.add(textFieldDateOfJourney);
		
		//Source station text
		textFieldSourceStation = new JTextField();
		textFieldSourceStation.setColumns(10);
		textFieldSourceStation.setBounds(247, 281, 199, 20);
		contentPane.add(textFieldSourceStation);
		
		//Destination station text
		textFieldDestinationStation = new JTextField();
		textFieldDestinationStation.setColumns(10);
		textFieldDestinationStation.setBounds(247, 314, 199, 20);
		contentPane.add(textFieldDestinationStation);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {
				"-- Select Class --",
				"Sleeper",
				"AC 3 Tier",
				"AC 2 Tier",
				"First Class"
				}));
		comboBox.setBounds(245, 209, 201, 22);
		contentPane.add(comboBox);
		
		
		JButton btnBookTicket = new JButton("Book Ticket");
		btnBookTicket.setFont(new Font("SansSerif", Font.BOLD, 15));
		btnBookTicket.setBounds(98, 364, 125, 33);
		contentPane.add(btnBookTicket);
		
		JButton btnReset = new JButton("Reset");
		btnReset.setFont(new Font("SansSerif", Font.BOLD, 15));
		btnReset.setBounds(253, 364, 113, 33);
		contentPane.add(btnReset);
		
		JButton btnCancelTicket = new JButton("Cancel Ticket");
		btnCancelTicket.setFont(new Font("SansSerif", Font.BOLD, 15));
		btnCancelTicket.setBounds(159, 408, 156, 30);
		contentPane.add(btnCancelTicket);
		
		btnCancelTicket.addActionListener(new ActionListener() {

		    @Override
		    public void actionPerformed(ActionEvent e) {

		        CancellationForm cancellation = new CancellationForm();

		        cancellation.setVisible(true);

		        dispose();       // closes ReservationForm

		    }

		});
		
		textFieldTrainNumber.addFocusListener(new FocusAdapter() {

		    @Override
		    public void focusLost(FocusEvent e) {

		        String trainNo = textFieldTrainNumber.getText().trim();

		        if (!trainNo.isEmpty()) {

		            try {

		                int trainNumber = Integer.parseInt(trainNo);

		                Train train = new Train();

		                String trainName = train.getTrainName(trainNumber);

		                if (trainName != null) {

		                	textFieldTrainName.setText(trainName);

		                } else {

		                	textFieldTrainName.setText("");

		                    JOptionPane.showMessageDialog(
		                            null,
		                            "Train Number not found!"
		                    );
		                }

		            } catch (NumberFormatException ex) {

		                JOptionPane.showMessageDialog(
		                        null,
		                        "Please enter a valid numeric Train Number."
		                );

		                textFieldTrainNumber.requestFocus();
		            }
		        }
		    }
		});
		
		
		
		btnBookTicket.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//Passenger Name
				if(textFieldPassengerName.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Passenger name is required!");
					textFieldPassengerName.requestFocus();
					return;
				}
						
				//Train Number
				if(textFieldTrainNumber.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Train Number is required.");
					textFieldTrainNumber.requestFocus();
					return;
				}
				
				// Class Type
				if (comboBox.getSelectedIndex() == 0) {
				    JOptionPane.showMessageDialog(null, "Please select a Class Type.");
				    comboBox.requestFocus();
				    return;
				}

				// Date of Journey
				if (textFieldDateOfJourney.getText().trim().isEmpty()) {
				    JOptionPane.showMessageDialog(null, "Journey Date is required.");
				    textFieldDateOfJourney.requestFocus();
				    return;
				}

				// Date format (yyyy-MM-dd)
				if (!textFieldDateOfJourney.getText().matches("\\d{4}-\\d{2}-\\d{2}")) {
				    JOptionPane.showMessageDialog(null, "Invalid Date Format.\nPlease enter date as yyyy-MM-dd\nExample: 2026-08-12");
				    textFieldDateOfJourney.requestFocus();
				    return;
				}

				// Source Station
				if (textFieldSourceStation.getText().trim().isEmpty()) {
				    JOptionPane.showMessageDialog(null, "Source Station is required.");
				    textFieldSourceStation.requestFocus();
				    return;
				}

				// Destination Station
				if (textFieldDestinationStation.getText().trim().isEmpty()) {
				    JOptionPane.showMessageDialog(null, "Destination Station is required.");
				    textFieldDestinationStation.requestFocus();
				    return;
				}
				

				    Reservation reservation = new Reservation();

				    reservation.setPnr(PNRGenerator.generatePNR());

				    reservation.setPassengerName(textFieldPassengerName.getText());

				    reservation.setTrainNumber(Integer.parseInt(textFieldTrainNumber.getText()));

				    reservation.setTrainName(textFieldTrainName.getText());

				    reservation.setClassType(comboBox.getSelectedItem().toString());

				    reservation.setDateOfJourney(textFieldDateOfJourney.getText());

				    reservation.setSourceStation(textFieldSourceStation.getText());

				    reservation.setDestinationStation(textFieldDestinationStation.getText());

				    ReservationDao dao = new ReservationDao();

				    boolean status = dao.bookTicket(reservation);

				    if(status){

				        JOptionPane.showMessageDialog(
				                null,
				                "Reservation Successful\n\n"
				                +"PNR : "+reservation.getPnr()
				                +"\nPassenger : "+reservation.getPassengerName()
				                +"\nTrain : "+reservation.getTrainName()
				                +"\nJourney Date : "+reservation.getDateOfJourney()
				                +"\nSource : "+reservation.getSourceStation()
				                +"\nDestination : "+reservation.getDestinationStation()
				        );

				    }else{

				        JOptionPane.showMessageDialog(null,"Reservation Failed.");

				    }
		}
		});
		
		
		btnReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				textFieldPassengerName.setText("");

				textFieldTrainNumber.setText("");

				textFieldTrainName.setText("");

				comboBox.setSelectedIndex(0);

				textFieldDateOfJourney.setText("");

				textFieldSourceStation.setText("");

			    textFieldDestinationStation.setText("");

			    textFieldPassengerName.requestFocus();
			}
		});
		
	}
}
