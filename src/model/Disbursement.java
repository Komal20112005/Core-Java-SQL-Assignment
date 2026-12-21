package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Disbursement {
    private int disbursementId;
    private int applicationId;
    private BigDecimal amount;
    private LocalDateTime disbursedAt;
    private String referencee;

    public Disbursement(int applicationId,BigDecimal amount,String referencee) {
        this.applicationId=applicationId;
        this.amount=amount;
        this.referencee=referencee;
        this.disbursedAt=LocalDateTime.now();
    }
    public int getApplicationId(){
        return applicationId;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public String getReferencee(){
        return referencee;
    }
    public LocalDateTime getDisbursedAt(){
        return disbursedAt;
    }
}