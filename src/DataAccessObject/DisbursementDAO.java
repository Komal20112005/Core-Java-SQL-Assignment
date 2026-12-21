package DataAccessObject;

import config.DBConnection;
import model.Disbursement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisbursementDAO {
    ApplicationHistoryDAO historyDAO = new ApplicationHistoryDAO();
    public boolean disburseLoan(Disbursement d) {

        Connection con = null;

        try {
            con = DBConnection.getConn();

            // Start transaction
            con.setAutoCommit(false);

            // Step 1: Check whether loan is approved
            String checkSQL =
                    "SELECT status FROM loan WHERE application_id = ? FOR UPDATE";

            PreparedStatement checkPS = con.prepareStatement(checkSQL);
            checkPS.setInt(1, d.getApplicationId());

            ResultSet rs = checkPS.executeQuery();

            if (!rs.next() || !"APPROVED".equals(rs.getString("status"))) {
                System.out.println("Only approved loans can be disbursed.");
                con.rollback();
                return false;
            }

            rs.close();
            checkPS.close();

            // Step 2: Insert disbursement record
            String insertSQL =
                    "INSERT INTO disbursement "
                    + "(application_id, amount, disbursed_at, referencee) "
                    + "SELECT application_id, requested_amount, CURRENT_TIMESTAMP, ? "
                    + "FROM loan WHERE application_id = ?";

            PreparedStatement insertPS = con.prepareStatement(insertSQL);
            insertPS.setString(1, d.getReferencee());
            insertPS.setInt(2, d.getApplicationId());

            insertPS.executeUpdate();
            insertPS.close();

            // Step 3: Update loan status
            String updateSQL =
                    "UPDATE loan SET status = 'DISBURSED' "
                    + "WHERE application_id = ? AND status = 'APPROVED'";

            PreparedStatement updatePS = con.prepareStatement(updateSQL);
            updatePS.setInt(1, d.getApplicationId());

            int updatedRows = updatePS.executeUpdate();
updatePS.close();

if (updatedRows != 1) {
    con.rollback();
    System.out.println("Loan status could not be updated.");
    return false;
}
            updatePS.close();
            boolean historySaved = historyDAO.addHistory(
    con,
    d.getApplicationId(),
    "APPROVED",
    "DISBURSED",
    "SYSTEM",
    "Loan disbursed successfully"
);

if (!historySaved) {
    con.rollback();
    return false;
}

            // Commit transaction
            con.commit();

            System.out.println("Loan disbursed successfully!");
            return true;

        } catch (SQLException e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println("Disbursement Error: " + e.getMessage());
            return false;

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}