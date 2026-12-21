package config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection{
    private static final String url="jdbc:mysql://localhost:3306/loanapp";
    private static final String username="root";
    private static final String password=System.getenv("DB_PASSWORD");

    public static Connection getConn(){
    Connection conn=null;

    try{
        conn=DriverManager.getConnection(url,username,password);
        System.out.println("Database connection successful.");
    }
    catch(SQLException e){
        System.out.println("Database connection failed!");
        System.out.println(e.getMessage());
    }
    return conn;
  }
  public static void main(String[] args) {
    Connection conn=DBConnection.getConn();
    try{
        if(conn!=null){
            System.out.println("Connection to DB success");
        }
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }
  }
}