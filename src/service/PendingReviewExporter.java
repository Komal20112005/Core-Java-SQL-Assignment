package service;
import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.io.FileWriter;
import java.io.IOException;

public class PendingReviewExporter{
    public void exportPendingReviews(){
        String sql="SELECT application_id, customer_id, product, "
                  +"requested_amount, submitted_at "
                  +"FROM loan WHERE status = 'UNDER_REVIEW'";
        String fileName="pending_reviews.csv";
        try (Connection con=DBConnection.getConn();
             PreparedStatement ps=con.prepareStatement(sql);
             ResultSet rs=ps.executeQuery();
             FileWriter writer=new FileWriter(fileName)){
            writer.write("Application ID,Customer ID,Product," 
                        +"Requested Amount,Submitted At\n");

            while (rs.next()) {
                writer.write(
                        rs.getInt("application_id")+","
                        + rs.getInt("customer_id")+","
                        + rs.getString("product")+","
                        + rs.getBigDecimal("requested_amount")+","
                        + rs.getTimestamp("submitted_at")+"\n"
                );
            }
            System.out.println("Pending reviews exported to "+fileName);

        } 
        catch(Exception e){
            System.out.println("CSV Export Error: "+e.getMessage());
        }
    }
}
