package DataAccessObject;

import config.DBConnection;
import model.UtilityRun;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;

public class UtilityRunDAO{

    public boolean saveRun(UtilityRun run){
        String sql = "INSERT INTO utility_run "
                + "(started_at, completed_at, result, "
                + "applications_processed, alerts_created, error_message) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try(Connection con=DBConnection.getConn();
             PreparedStatement ps=con.prepareStatement(sql)){
            ps.setTimestamp(1,Timestamp.valueOf(run.getStartedAt()));
            ps.setTimestamp(2,Timestamp.valueOf(run.getCompletedAt()));
            ps.setString(3,run.getResult());
            ps.setInt(4,run.getApplicationsProcessed());
            ps.setInt(5,run.getAlertsCreated());
            ps.setString(6,run.getErrorMessage());
            return ps.executeUpdate()>0;
        } 
        catch(SQLException e){
            System.out.println("Utility Run Error: "+e.getMessage());
            return false;
        }
    }
}
