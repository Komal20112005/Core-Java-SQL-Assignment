
package service;
import service.PendingReviewExporter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import DataAccessObject.SystemAlertDAO;
import DataAccessObject.UtilityRunDAO;
import model.UtilityRun;
import java.time.LocalDateTime;

public class UtilityService {
    UtilityRunDAO runDAO=new UtilityRunDAO();
    SystemAlertDAO alertDAO=new SystemAlertDAO();
    PendingReviewExporter exporter=new PendingReviewExporter();
    private ScheduledExecutorService scheduler=Executors.newScheduledThreadPool(1);
    SystemAlertService alertService=new SystemAlertService();

public void startDailyUtility(){
    scheduler.scheduleAtFixedRate(()->{
        System.out.println("[Scheduled Utility] Daily task started.");
        // Task 1: Check overdue applications
        alertService.checkOverdueApplications();
        // Task 2: Export pending reviews
        exporter.exportPendingReviews();
        System.out.println("[Scheduled Utility] Daily task completed.");
    },1,1,TimeUnit.DAYS);
}

public void executeDailyTasks(){
    UtilityRun run=new UtilityRun();
    try{
        // Count applications awaiting review
        int applications=alertDAO.countPendingApplications();
        // Generate overdue alerts
        int alerts=alertService.checkOverdueApplications();
        // Export pending reviews
        exporter.exportPendingReviews();
        // Store successful execution details
        run.setApplicationsProcessed(applications);
        run.setAlertsCreated(alerts);
        run.setResult("SUCCESS");
        run.setErrorMessage(null);
    } 
    catch(Exception e) {
        run.setResult("FAILED");
        run.setErrorMessage(e.getMessage());
        System.out.println("Utility failed: " +e.getMessage());
    } 
    finally{
        run.setCompletedAt(LocalDateTime.now());
        if(runDAO.saveRun(run)){
            System.out.println("Utility execution recorded.");
        } 
        else{
            System.out.println("Could not record utility execution.");
        }
    }
}

public void stopUtility() {
    scheduler.shutdown();
}
}
