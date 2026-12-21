package service;
import model.LoanApplication;
import java.math.BigDecimal;

import DataAccessObject.LoanDAO;

public class LoanService{
    LoanDAO loanDAO=new LoanDAO();

    public boolean applyForLoan(LoanApplication loan){
      // Step 1: Validate loan details
      if(!validateLoan(loan)){
        System.out.println("Loan validation failed.");
        return false;
      }
      // Step 2: Check FOIR
      if(!checkFOIR(loan)){
        System.out.println("Loan application rejected due to high FOIR.");
        return false;
      }
      // Step 3: Save loan in database
      BigDecimal interestRate;
      if(loan.getProduct().equals("PERSONAL")){
          interestRate=new BigDecimal("12");
      } 
      else{
          interestRate=new BigDecimal("10");
      }
      BigDecimal emi=calculateEMI(loan);
      BigDecimal foir=calculateFOIR(loan);
      return loanDAO.addLoan(loan,interestRate,emi,foir);
    }
   
    public boolean validateLoan(LoanApplication loan){
       // Product-specific eligibility rules
       if(loan.getProduct().equals("PERSONAL")){
       if(loan.getRequestedAmount().compareTo(new BigDecimal("50000"))<0||loan.getRequestedAmount().compareTo(new BigDecimal("500000"))>0){
          System.out.println("Personal loan amount must be between 50000 and 500000.");
          return false;
       }
       if(loan.getTenureMonths()<12||loan.getTenureMonths()>60){
          System.out.println("Personal loan tenure must be between 12 and 60 months.");
          return false;
       }
       if(loan.getMonthlyIncome().compareTo(new BigDecimal("20000"))<0){
          System.out.println("Minimum monthly income for Personal Loan is 20000.");
          return false;
       }
       }
       if(loan.getProduct().equals("EDUCATION")){
        if(loan.getRequestedAmount().compareTo(new BigDecimal("100000"))<0||loan.getRequestedAmount().compareTo(new BigDecimal("1000000"))>0){
          System.out.println("Education loan amount must be between 100000 and 1000000.");
          return false;
       }
       if(loan.getTenureMonths()<12||loan.getTenureMonths()>84){
          System.out.println("Education loan tenure must be between 12 and 84 months.");
          return false;
       }
       if(loan.getMonthlyIncome().compareTo(new BigDecimal("15000"))<0){
          System.out.println("Minimum monthly income for Education Loan is 15000.");
          return false;
       }
       } 
       System.out.println("Loan eligibility validation successful.");
       return true;
    }

    public BigDecimal calculateEMI(LoanApplication loan){

       BigDecimal principal = loan.getRequestedAmount();
       BigDecimal annualRate;

       if(loan.getProduct().equals("PERSONAL")){
          annualRate=new BigDecimal("12");
       }
       else{
        annualRate=new BigDecimal("10");
       }
       // Convert annual interest rate into monthly rate
       BigDecimal monthlyRate=annualRate.divide(new BigDecimal("1200"),10,java.math.RoundingMode.HALF_UP);
       int months=loan.getTenureMonths();
       // Calculate (1 + r)^n
       double rate=monthlyRate.doubleValue();
       double power=Math.pow(1+rate,months);
       // EMI formula
       double emi=principal.doubleValue()*rate*power/(power-1);
       return BigDecimal.valueOf(emi).setScale(2, java.math.RoundingMode.HALF_UP);
    }

    public BigDecimal calculateFOIR(LoanApplication loan){

       BigDecimal emi=calculateEMI(loan);
       BigDecimal totalObligations=loan.getExistingObligations().add(emi);
       BigDecimal foir=totalObligations.divide(loan.getMonthlyIncome(),4,java.math.RoundingMode.HALF_UP).multiply(new BigDecimal("100"));
       return foir.setScale(2, java.math.RoundingMode.HALF_UP);
    }

    public boolean checkFOIR(LoanApplication loan){

       BigDecimal foir=calculateFOIR(loan);
       System.out.println("Monthly EMI: " +calculateEMI(loan));
       System.out.println("FOIR: "+foir+"%");
       if(foir.compareTo(new BigDecimal("50"))<=0){
          System.out.println("FOIR eligibility: PASSED");
          return true;
       } 
       else{
          System.out.println("FOIR eligibility: FAILED");
          return false;
       }
    }

    public boolean submitLoan(int applicationId) {
       return loanDAO.submitLoan(applicationId);
    }

    public boolean reviewLoan(int applicationId,String decision,int reviewerCode,String reason){

        if(!decision.equals("APPROVED")&&!decision.equals("REJECTED")){
          System.out.println("Invalid review decision.");
          return false;
        }
        if (decision.equals("REJECTED")&&(reason==null||reason.trim().isEmpty())){
        System.out.println("Rejection reason is required.");
        return false;
        }
    return loanDAO.reviewLoan(applicationId,decision,reviewerCode,reason);
    }
}