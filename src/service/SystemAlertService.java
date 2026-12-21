package service;
import DataAccessObject.SystemAlertDAO;

public class SystemAlertService{
    SystemAlertDAO alertDAO=new SystemAlertDAO();
    
public int checkOverdueApplications(){
    int alertsCreated=alertDAO.generateOverdueAlerts();
    if(alertsCreated>0){
        System.out.println(alertsCreated+ " overdue alert(s) generated successfully.");
    } 
    else{
        System.out.println("No new overdue alerts found.");
    }
    return alertsCreated;
}
}
