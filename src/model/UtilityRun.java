package model;

import java.time.LocalDateTime;
public class UtilityRun {
    private int runId;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private String result;
    private int applicationsProcessed;
    private int alertsCreated;
    private String errorMessage;

    public UtilityRun(){
        this.startedAt=LocalDateTime.now();
    }
    public int getRunId(){
        return runId;
    }
    public LocalDateTime getStartedAt(){
        return startedAt;
    }
    public LocalDateTime getCompletedAt(){
        return completedAt;
    }
    public String getResult(){
        return result;
    }
    public int getApplicationsProcessed(){
        return applicationsProcessed;
    }
    public int getAlertsCreated(){
        return alertsCreated;
    }
    public String getErrorMessage(){
        return errorMessage;
    }
    public void setCompletedAt(LocalDateTime completedAt){
        this.completedAt=completedAt;
    }
    public void setResult(String result){
        this.result=result;
    }
    public void setApplicationsProcessed(int count){
        this.applicationsProcessed=count;
    }
    public void setAlertsCreated(int count){
        this.alertsCreated=count;
    }
    public void setErrorMessage(String errorMessage){
        this.errorMessage=errorMessage;
    }
}
