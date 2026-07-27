package online_Reservation_System_Dao;

import java.sql.Connection; 
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import online_Reservation_System_Database.DBConnection;
import online_Reservation_System_Model.Reservation;

public class ReservationDao {

    public boolean bookTicket(Reservation reservation) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO reservations "
                    + "(pnr, passenger_name, train_number, train_name, class_type, journey_date, source_station, destination_station) "
                    + "VALUES (?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, reservation.getPnr());
            ps.setString(2, reservation.getPassengerName());
            ps.setInt(3, reservation.getTrainNumber());
            ps.setString(4, reservation.getTrainName());
            ps.setString(5, reservation.getClassType());
            ps.setString(6, reservation.getDateOfJourney());
            ps.setString(7, reservation.getSourceStation());
            ps.setString(8, reservation.getDestinationStation());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

	public Reservation getReservationByPNR(String pnr) {
		Reservation reservation = null;
		
		try {
			Connection con = DBConnection.getConnection();
			
			String sql = "SELECT * FROM reservations WHERE pnr=?";
			
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setString(1, pnr);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				
				reservation = new Reservation();
				
				reservation.setPnr(rs.getString("pnr"));
	            reservation.setPassengerName(rs.getString("passenger_name"));
	            reservation.setTrainNumber(rs.getInt("train_number"));
	            reservation.setTrainName(rs.getString("train_name"));
	            reservation.setClassType(rs.getString("class_type"));
	            reservation.setDateOfJourney(rs.getString("journey_date"));
	            reservation.setSourceStation(rs.getString("source_station"));
	            reservation.setDestinationStation(rs.getString("destination_station"));
			}
			
			rs.close();
			ps.close();
			con.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return reservation;
	}
	
	public boolean cancelReservation(String pnr) {

	    boolean status = false;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM reservations WHERE pnr = ?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, pnr);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            status = true;
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return status;
	}
	

}