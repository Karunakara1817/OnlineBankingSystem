import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Transaction {

    public void showTransactions(int userId) {

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "SELECT * FROM transactions WHERE sender_id=? OR receiver_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("transaction_id")
                                + " | "
                                + rs.getInt("sender_id")
                                + " -> "
                                + rs.getInt("receiver_id")
                                + " | "
                                + rs.getDouble("amount")
                                + " | "
                                + rs.getTimestamp("transaction_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}