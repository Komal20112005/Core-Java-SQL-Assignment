package model;
import java.time.LocalDateTime;
public class ApplicationHistory {
    private int historyId;
    private int applicationId;
    private String oldStatus;
    private String newStatus;
    private String remarks;
    private LocalDateTime changedAt;

    public ApplicationHistory(int historyId,int applicationId,String oldStatus,String newStatus,String remarks,LocalDateTime changedAt) {
        this.historyId=historyId;
        this.applicationId=applicationId;
        this.oldStatus=oldStatus;
        this.newStatus=newStatus;
        this.remarks=remarks;
        this.changedAt=changedAt;
    }
    public int getHistoryId(){
        return this.historyId;
    }
    public void setHistoryId(int historyId){
        this.historyId=historyId;
    }
    public int getApplicationId(){
        return this.applicationId;
    }
    public void setApplicationId(int applicationId){
        this.applicationId=applicationId;
    }
    public String getOldStatus(){
        return this.oldStatus;
    }
    public void setOldStatus(String oldStatus){
        this.oldStatus=oldStatus;
    }
    public String getNewStatus(){
        return this.newStatus;
    }
    public void setNewStatus(String newStatus){
        this.newStatus=newStatus;
    }
    public String getRemarks(){
        return this.remarks;
    }
    public void setRemarks(String remarks){
        this.remarks=remarks;
    }
    public LocalDateTime getChangedAt(){
        return this.changedAt;
    }
    public void setChangedAt(LocalDateTime changedAt){
        this.changedAt=changedAt;
    }
}
