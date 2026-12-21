package DataAccessObject;
import config.DBConnection;
import model.Customer;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class CustomerDOA{
    public boolean addCustomer(Customer c){
    try{
        Connection conn=DBConnection.getConn();
        String sql="INSERT INTO customer(name,date_of_birth,mobile) VALUES(?,?,?)";
        PreparedStatement p=conn.prepareStatement(sql);
        p.setString(1,c.getName());
        p.setDate(2,Date.valueOf(c.getDob()));
        p.setString(3,c.getMobile());
        int result=p.executeUpdate();
        p.close();
        conn.close();
        if(result>0){
            System.out.println("Customer added successfully");
            return true;
        }
    }
    catch(SQLException e){
        System.out.println(e.getMessage());
    }
    return false;
}

// Search customer by ID
public void searchById(int id) {

    try {
        Connection con = DBConnection.getConn();

        String sql = "SELECT * FROM CUSTOMER WHERE customer_id=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {
            System.out.println("Customer ID: " + rs.getInt("customer_id"));
            System.out.println("Name: " + rs.getString("name"));
            System.out.println("DOB: " + rs.getDate("date_of_birth"));
            System.out.println("Mobile: " + rs.getString("mobile"));
        }
        else{
        System.out.println("Customer not found");
        }
        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }
}

// Search customer by name
public void searchByName(String name) {

    try {
        Connection con = DBConnection.getConn();

        String sql = "SELECT * FROM CUSTOMER WHERE name LIKE ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + name + "%");

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {
            do{
            System.out.println(rs.getInt("customer_id") + " "
                    + rs.getString("name") + " "
                    + rs.getString("mobile"));
        }while(rs.next());
    }
        else{
            System.out.println("Customer not found");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }
}

// Search customer by mobile
public void searchByMobile(String mobile) {

    try {
        Connection con = DBConnection.getConn();

        String sql = "SELECT * FROM CUSTOMER WHERE mobile=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, mobile);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {
            System.out.println(rs.getInt("customer_id") + " "
                    + rs.getString("name") + " "
                    + rs.getString("mobile"));
        }
        else{
            System.out.println("Customer not found");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }
}

}