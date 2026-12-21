
package DataAccessObject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ApplicationHistoryDAO {

    public boolean addHistory(Connection con, int applicationId,
            String oldStatus, String newStatus,
            String changedBy, String remarks) {

        try {
            String sql = "INSERT INTO application_history "
                    + "(application_id, old_status, new_status, changed_by, remarks) "
                    + "VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, applicationId);
            ps.setString(2, oldStatus);
            ps.setString(3, newStatus);
            ps.setString(4, changedBy);
            ps.setString(5, remarks);

            int result = ps.executeUpdate();

            ps.close();

            return result > 0;

        } catch (SQLException e) {
            System.out.println("History Error: " + e.getMessage());
            return false;
        }
    }
}
