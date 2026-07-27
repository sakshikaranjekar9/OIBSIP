package online_Reservation_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import online_Reservation_System_Database.DBConnection;

public class Train {

    public String getTrainName(int trainNumber) {

        String trainName = null;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT train_name FROM trains WHERE train_number = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, trainNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                trainName = rs.getString("train_name");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return trainName;
    }
}
