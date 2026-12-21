package DataAccessObject;

import config.DBConnection;
import model.SystemAlert;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SystemAlertDAO{

    public boolean addAlert(SystemAlert alert){

        String sql = "INSERT INTO system_alerts "
                + "(application_id,alert_type,alert_message) "
                + "VALUES (?, ?, ?)";

        try (Connection con=DBConnection.getConn();
             PreparedStatement ps=con.prepareStatement(sql)){
            ps.setInt(1,alert.getApplicationId());
            ps.setString(2,alert.getAlertType());
            ps.setString(3,alert.getAlertMessage());
            int result=ps.executeUpdate();
            return result>0;
        } 
        catch(SQLException e){
            System.out.println("Alert Error: "+e.getMessage());
            return false;
        }
    }

    public int generateOverdueAlerts(){

        String sql = "INSERT INTO system_alerts "
            + "(application_id, alert_type, alert_message) "
            + "SELECT l.application_id, 'REVIEW_OVERDUE', "
            + "'Loan application is pending review for more than 2 days' "
            + "FROM loan l "
            + "WHERE l.status='UNDER_REVIEW' "
            + "AND DATE(l.submitted_at) < DATE_SUB(CURDATE(), INTERVAL 2 DAY) "
            + "AND NOT EXISTS ("
            + "SELECT 1 FROM system_alerts a "
            + "WHERE a.application_id=l.application_id "
            + "AND a.alert_type='REVIEW_OVERDUE')";

    try(Connection con=DBConnection.getConn();
        PreparedStatement ps=con.prepareStatement(sql)){
        return ps.executeUpdate();
    } 
    catch(SQLException e){
        System.out.println("Overdue Alert Error: "+e.getMessage());
        return 0;
    }
}

    public int countPendingApplications() {

      String sql = "SELECT COUNT(*) FROM loan "
            + "WHERE status='UNDER_REVIEW'";
  
      try(Connection con=DBConnection.getConn();
          PreparedStatement ps=con.prepareStatement(sql);
          ResultSet rs=ps.executeQuery()) {

         if(rs.next()){
            return rs.getInt(1);
        }
    } 
    catch(SQLException e){
        System.out.println("Count Error: "+e.getMessage());
    }
    return 0;
}
}
