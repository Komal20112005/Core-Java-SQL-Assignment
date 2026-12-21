package model;

import java.time.LocalDateTime;

public class SystemAlert{
    private int alertId;
    private int applicationId;
    private String alertType;
    private String alertMessage;
    private LocalDateTime createdAt;
    private boolean resolved;

    public SystemAlert(int applicationId,String alertType,String alertMessage) {
        this.applicationId=applicationId;
        this.alertType=alertType;
        this.alertMessage=alertMessage;
        this.createdAt=LocalDateTime.now();
        this.resolved=false;
    }
    public int getApplicationId(){
        return applicationId;
    }
    public String getAlertType(){
        return alertType;
    }
    public String getAlertMessage(){
        return alertMessage;
    }
}
