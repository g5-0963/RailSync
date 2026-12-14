package dao;

import db.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;

public class PaymentDAO {

    public boolean makePayment(int bookingId,
                               double amount,
                               String paymentMethod) {

        String sql = "INSERT INTO payments " +
                "(booking_id, amount, payment_method, " +
                "payment_status, payment_date) " +
                "VALUES (?, ?, ?, ?, ?)";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, bookingId);

            ps.setDouble(2, amount);

            ps.setString(3, paymentMethod);

            ps.setString(4, "SUCCESS");

            ps.setDate(5,
                    new Date(System.currentTimeMillis()));

            ps.executeUpdate();

            ps.close();
            con.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // REFUND PAYMENT
 

    public boolean refundPayment(int bookingId) {

        String sql =
                "UPDATE payments " +
                "SET payment_status = 'REFUNDED' " +
                "WHERE booking_id = ? " +
                "AND payment_status = 'SUCCESS'";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(
                    1,
                    bookingId
            );

            int rows =
                    ps.executeUpdate();


            if (rows > 0) {

                ps.close();
                con.close();

                System.out.println(
                        "Payment refunded successfully!"
                );

                return true;
            }


            ps.close();
            con.close();

            System.out.println(
                    "Payment not found or already refunded."
            );

        } catch (Exception e) {

            System.out.println(
                    "Error while refunding payment."
            );

            e.printStackTrace();
        }

        return false;
    }
}