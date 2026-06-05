import java.sql.*;

public class TransactionDAO {

    public boolean transferFunds(
            int senderId,
            int receiverId,
            double amount) {

        try(Connection con =
                DBConnection.getConnection()) {

            con.setAutoCommit(false);

            String debit =
                    "UPDATE users SET balance=balance-? WHERE user_id=?";

            String credit =
                    "UPDATE users SET balance=balance+? WHERE user_id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(debit);

            ps1.setDouble(1,amount);
            ps1.setInt(2,senderId);
            ps1.executeUpdate();

            PreparedStatement ps2 =
                    con.prepareStatement(credit);

            ps2.setDouble(1,amount);
            ps2.setInt(2,receiverId);
            ps2.executeUpdate();

            String trans =
                    "INSERT INTO transactions(sender_id,receiver_id,amount) VALUES(?,?,?)";

            PreparedStatement ps3 =
                    con.prepareStatement(trans);

            ps3.setInt(1,senderId);
            ps3.setInt(2,receiverId);
            ps3.setDouble(3,amount);

            ps3.executeUpdate();

            con.commit();
            return true;

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}