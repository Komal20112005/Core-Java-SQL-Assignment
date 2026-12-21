package service;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CoreDataPush {

    public void pushDisbursedLoans(){
        String sql = "INSERT INTO NG_CORE_BANKING "
                + "(customer_id, application_id, name, address, "
                + "date_of_birth, kyc_details, approved_amount, "
                + "disbursed_amount, disbursed_date) "

                + "SELECT c.customer_id, l.application_id, "
                + "c.name, NULL, c.date_of_birth, NULL, "
                + "l.requested_amount, d.amount, d.disbursed_at "

                + "FROM loan l "
                + "JOIN customer c ON l.customer_id = c.customer_id "
                + "JOIN disbursement d ON l.application_id = d.application_id "

                + "WHERE l.status = 'DISBURSED' "
                + "AND NOT EXISTS ("
                + "SELECT 1 FROM NG_CORE_BANKING n "
                + "WHERE n.application_id = l.application_id"
                + ")";

        try (Connection con=DBConnection.getConn();
             PreparedStatement ps=con.prepareStatement(sql)){

            int records=ps.executeUpdate();
            System.out.println(records+" disbursed loan record(s) pushed to NG_CORE_BANKING.");

        } 
        catch(SQLException e){
            System.out.println("Core Banking Push Error: "+e.getMessage());
        }
    }
}
