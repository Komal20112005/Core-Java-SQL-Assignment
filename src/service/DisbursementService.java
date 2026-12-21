package service;

import model.Disbursement;
import java.math.BigDecimal;
import java.util.UUID;

import DataAccessObject.DisbursementDAO;

public class DisbursementService{
    DisbursementDAO dao=new DisbursementDAO();

    public boolean processDisbursement(int applicationId){
        // Generate unique transaction reference
        String reference="DISB-"+UUID.randomUUID().toString().substring(0,8).toUpperCase();
        // Create disbursement object
        // Amount is taken from the approved loan in the database
        Disbursement d=new Disbursement(
                applicationId,
                BigDecimal.ZERO,
                reference
        );
        // Save disbursement
        return dao.disburseLoan(d);
    }
}