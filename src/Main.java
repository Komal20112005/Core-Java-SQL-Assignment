import model.Customer;
import service.CustomerService;
import service.DisbursementService;
import java.time.LocalDate;
import java.util.Scanner;
import DataAccessObject.CustomerDOA;
import DataAccessObject.LoanDAO;
import service.LoanService;
import service.SystemAlertService;
import model.LoanApplication;
import java.math.BigDecimal;
import service.UtilityService;
import service.PendingReviewExporter;
import service.CoreDataPush;
public class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        CustomerService service=new CustomerService();
        CustomerDOA dao=new CustomerDOA();
        LoanService loanService = new LoanService();
        DisbursementService disbursementService = new DisbursementService();
        SystemAlertService alertService = new SystemAlertService();
        UtilityService utilityService = new UtilityService();
        PendingReviewExporter exporter = new PendingReviewExporter();
         utilityService.startDailyUtility();
        CoreDataPush coreDataPush = new CoreDataPush();
         int choice;
        
        do {
            System.out.println("\n===== NEWGEN LOAN APPLICATION =====");
            System.out.println("1. Register Customer");
            System.out.println("2. Search Customer by ID");
            System.out.println("3. Search Customer by Name");
            System.out.println("4. Search Customer by Mobile");
            System.out.println("5. Apply for Loan");
            System.out.println("6. Search Loan Application");
            System.out.println("7. Submit Loan for Review");
            System.out.println("8. Review Loan Application");
            System.out.println("9. Disburse Approved Loan");
            System.out.println("10. Check Overdue Applications");
            System.out.println("11. Export Pending Reviews to CSV");
            System.out.println("12. Run Daily Utility Now");
            System.out.println("13. Push Disbursed Loans to Core Banking");
            System.out.println("14. Exit");

            System.out.print("Enter your choice: ");
            choice = s.nextInt();
            s.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = s.nextLine();

                    System.out.print("Enter DOB (YYYY-MM-DD): ");
                    LocalDate dob = LocalDate.parse(s.nextLine());

                    System.out.print("Enter Mobile: ");
                    String mobile = s.nextLine();

                    Customer c = new Customer(0, name, dob, mobile);

                    if (service.registerCustomer(c)) {
                        System.out.println("Customer registered successfully!");
                    } else {
                        System.out.println("Registration failed!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Customer ID: ");
                    int id = s.nextInt();
                    dao.searchById(id);
                    break;

                case 3:
                    System.out.print("Enter Customer Name: ");
                    String searchName = s.nextLine();
                    dao.searchByName(searchName);
                    break;

                case 4:
                    System.out.print("Enter Mobile Number: ");
                    String searchMobile = s.nextLine();
                    dao.searchByMobile(searchMobile);
                    break;

                case 5:

    System.out.print("Enter Customer ID: ");
    int customerId = s.nextInt();
    s.nextLine();

    System.out.print("Enter Loan Product (PERSONAL/EDUCATION): ");
    String product = s.nextLine().toUpperCase();

    System.out.print("Enter Requested Amount: ");
    BigDecimal amount = new BigDecimal(s.nextLine());

    System.out.print("Enter Tenure in Months: ");
    int tenure = Integer.parseInt(s.nextLine());

    System.out.print("Enter Monthly Income: ");
    BigDecimal income = new BigDecimal(s.nextLine());

    System.out.print("Enter Existing Monthly Obligations: ");
    BigDecimal obligations = new BigDecimal(s.nextLine());

    System.out.print("Enter Branch Code: ");
    String branchCode = s.nextLine();

    System.out.print("Enter Branch Name: ");
    String branchName = s.nextLine();

    LoanApplication loan = new LoanApplication(
        customerId,
        product,
        amount,
        tenure,
        income,
        obligations,
        branchCode,
        branchName
    );

    if (loanService.applyForLoan(loan)) {
        System.out.println("Loan application submitted successfully!");
    } else {
        System.out.println("Loan application could not be submitted.");
    }

    break;

    case 6:
    System.out.print("Enter Application ID: ");
    int applicationId = Integer.parseInt(s.nextLine());

    LoanDAO loanDAO = new LoanDAO();
    loanDAO.searchLoanById(applicationId);
    break;

    case 7:
    System.out.print("Enter Application ID: ");
    int appId = Integer.parseInt(s.nextLine());

    loanService.submitLoan(appId);
    break;

    case 8:
    System.out.print("Enter Application ID: ");
    int reviewId = Integer.parseInt(s.nextLine());

    System.out.print("Enter Reviewer Code: ");
    int reviewerCode = Integer.parseInt(s.nextLine());

    System.out.print("Enter Decision (APPROVED/REJECTED): ");
    String decision = s.nextLine().toUpperCase();

    System.out.print("Enter Decision Reason: ");
    String reason = s.nextLine();

    loanService.reviewLoan(reviewId, decision, reviewerCode, reason);
    break;

    case 9:

    System.out.print("Enter Application ID: ");
    int disbursementAppId = Integer.parseInt(s.nextLine());

    boolean result = disbursementService.processDisbursement(
            disbursementAppId);

    if (result) {
        System.out.println("Disbursement completed!");
    } else {
        System.out.println("Disbursement failed!");
    }

    break;

    case 10:
    alertService.checkOverdueApplications();
    break;

    case 11:
    exporter.exportPendingReviews();
    break;

    case 12:
    utilityService.executeDailyTasks();
    break;

    case 13:
    coreDataPush.pushDisbursedLoans();
    break;

    case 14:
    utilityService.stopUtility();
    System.out.println("Exiting application...");
    break;

    default:
             System.out.println("Invalid choice!");
     }
    } while (choice != 14);

        s.close();
    }
}