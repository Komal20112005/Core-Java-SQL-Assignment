package DataAccessObject;
import config.DBConnection;
import model.LoanApplication;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class LoanDAO {
ApplicationHistoryDAO historyDAO = new ApplicationHistoryDAO();
public boolean addLoan(LoanApplication loan,
        BigDecimal interestRate,
        BigDecimal emi,
        BigDecimal foir) {

    String sql = "INSERT INTO loan "
            + "(customer_id, product, Branch_Code, Branch_Name, "
            + "requested_amount, tenure_months, monthly_income, "
            + "existing_monthly_obligations, annual_interest_rate, "
            + "proposed_emi, foir_percentage, eligible, "
            + "eligibility_reasons, status) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try{
        Connection con=DBConnection.getConn();
        PreparedStatement ps=con.prepareStatement(sql);

        ps.setInt(1,loan.getCustomerId());
        ps.setString(2,loan.getProduct());
        ps.setString(3,loan.getBranchCode());
        ps.setString(4,loan.getBranchName());
        ps.setBigDecimal(5,loan.getRequestedAmount());
        ps.setInt(6,loan.getTenureMonths());
        ps.setBigDecimal(7,loan.getMonthlyIncome());
        ps.setBigDecimal(8,loan.getExistingObligations());
        ps.setBigDecimal(9,interestRate);
        ps.setBigDecimal(10,emi);
        ps.setBigDecimal(11,foir);
        ps.setString(12,"YES");
        ps.setString(13,"All eligibility checks passed");
        ps.setString(14,"DRAFT");

        int result=ps.executeUpdate();
        ps.close();
        con.close();
        return result>0;
    } 
    catch(SQLException e){
        System.out.println("Database Error: "+e.getMessage());
        return false;
    }
}
public void searchLoanById(int applicationId){

    String sql="SELECT * FROM loan WHERE application_id=?";
    try{
        Connection con=DBConnection.getConn();

        PreparedStatement ps=con.prepareStatement(sql);
        ps.setInt(1,applicationId);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            System.out.println("\n===== LOAN APPLICATION DETAILS =====");
            System.out.println("Application ID: " + rs.getInt("application_id"));
            System.out.println("Customer ID: " + rs.getInt("customer_id"));
            System.out.println("Product: " + rs.getString("product"));
            System.out.println("Requested Amount: " + rs.getBigDecimal("requested_amount"));
            System.out.println("Tenure: " + rs.getInt("tenure_months") + " months");
            System.out.println("Monthly Income: " + rs.getBigDecimal("monthly_income"));
            System.out.println("Interest Rate: " + rs.getBigDecimal("annual_interest_rate"));
            System.out.println("EMI: " + rs.getBigDecimal("proposed_emi"));
            System.out.println("FOIR: " + rs.getBigDecimal("foir_percentage") + "%");
            System.out.println("Eligible: " + rs.getString("eligible"));
            System.out.println("Status: " + rs.getString("status"));

        } else {
            System.out.println("Loan application not found.");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        System.out.println("Database Error: " + e.getMessage());
    }
}
public boolean submitLoan(int applicationId) {

    Connection con = null;

    try {
        con = DBConnection.getConn();
        con.setAutoCommit(false);

        String checkSQL =
                "SELECT status FROM loan WHERE application_id = ? FOR UPDATE";

        PreparedStatement checkPS = con.prepareStatement(checkSQL);
        checkPS.setInt(1, applicationId);

        ResultSet rs = checkPS.executeQuery();

        if (!rs.next() || !"DRAFT".equals(rs.getString("status"))) {
            System.out.println("Loan application cannot be submitted.");
            con.rollback();
            rs.close();
            checkPS.close();
            return false;
        }

        rs.close();
        checkPS.close();

        String updateSQL =
                "UPDATE loan SET status = 'UNDER_REVIEW', "
                + "submitted_at = CURRENT_TIMESTAMP "
                + "WHERE application_id = ? AND status = 'DRAFT'";

        PreparedStatement updatePS = con.prepareStatement(updateSQL);
        updatePS.setInt(1, applicationId);

        int result = updatePS.executeUpdate();
        updatePS.close();

        if (result != 1) {
            con.rollback();
            return false;
        }

        boolean historyAdded = historyDAO.addHistory(
                con,
                applicationId,
                "DRAFT",
                "UNDER_REVIEW",
                "SYSTEM",
                "Loan submitted for review"
        );
        if (!historyAdded) {
            con.rollback();
            return false;
        }
        con.commit();
        System.out.println("Loan submitted successfully!");
        return true;

    } catch (SQLException e) {
        try {
            if (con != null) con.rollback();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("Error: " + e.getMessage());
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
public boolean reviewLoan(int applicationId,
        String decision, int reviewerCode, String reason) {

    Connection con = null;

    try {
        if (!"APPROVED".equals(decision) &&
    !"REJECTED".equals(decision)) {

    System.out.println("Invalid decision!");
    return false;
}

if ("REJECTED".equals(decision) &&
    (reason == null || reason.trim().isEmpty())) {

    System.out.println("Rejection reason is required!");
    return false;
}
        con = DBConnection.getConn();
        con.setAutoCommit(false);

        String checkSQL =
                "SELECT status FROM loan WHERE application_id = ? FOR UPDATE";

        PreparedStatement checkPS = con.prepareStatement(checkSQL);
        checkPS.setInt(1, applicationId);

        ResultSet rs = checkPS.executeQuery();

        if (!rs.next() || !"UNDER_REVIEW".equals(rs.getString("status"))) {
            System.out.println("Application is not available for review.");
            con.rollback();
            rs.close();
            checkPS.close();
            return false;
        }

        String oldStatus = rs.getString("status");

        rs.close();
        checkPS.close();

        String updateSQL =
                "UPDATE loan SET status = ?, reviewer_code = ?, "
                + "decision_reason = ?, decided_at = CURRENT_TIMESTAMP "
                + "WHERE application_id = ? AND status = 'UNDER_REVIEW'";

        PreparedStatement updatePS = con.prepareStatement(updateSQL);

        updatePS.setString(1, decision);
        updatePS.setInt(2, reviewerCode);
        updatePS.setString(3, reason);
        updatePS.setInt(4, applicationId);

        int result = updatePS.executeUpdate();
        updatePS.close();

        if (result != 1) {
            con.rollback();
            return false;
        }

        boolean historyAdded = historyDAO.addHistory(
                con,
                applicationId,
                oldStatus,
                decision,
                String.valueOf(reviewerCode),
                reason
        );

        if (!historyAdded) {
            con.rollback();
            return false;
        }

        con.commit();

        System.out.println("Loan reviewed successfully!");
        return true;

    } catch (SQLException e) {
        try {
            if (con != null) con.rollback();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("Review Error: " + e.getMessage());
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