package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class LoanApplication{
    private int applicationId;
    private int customerId;
    private String product;
    private BigDecimal requestedAmount;
    private int tenureMonths;
    private BigDecimal monthlyIncome;
    private BigDecimal existingObligations;
    private String branchCode;
    private String branchName;
    private String status;
    private LocalDate applicationDate;

    public LoanApplication(int customerId,String product,BigDecimal requestedAmount, int tenureMonths,
            BigDecimal monthlyIncome,BigDecimal existingObligations,
            String branchCode,String branchName) {
        this.customerId=customerId;
        this.product=product;
        this.requestedAmount=requestedAmount;
        this.tenureMonths=tenureMonths;
        this.monthlyIncome=monthlyIncome;
        this.existingObligations=existingObligations;
        this.branchCode=branchCode;
        this.branchName=branchName;
        this.status="DRAFT";
        this.applicationDate=LocalDate.now();
    }
    public int getCustomerId(){
        return customerId;
    }
    public String getProduct(){
        return product;
    }
    public BigDecimal getRequestedAmount(){
        return requestedAmount;
    }
    public int getTenureMonths(){
        return tenureMonths;
    }
    public BigDecimal getMonthlyIncome(){
        return monthlyIncome;
    }
    public BigDecimal getExistingObligations(){
        return existingObligations;
    }
    public String getBranchCode(){
        return branchCode;
    }
    public String getBranchName(){
        return branchName;
    }
    public String getStatus(){
        return status;
    }
    public LocalDate getApplicationDate(){
        return applicationDate;
    }
}