package utils;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ComplaintLogger {

    private static final ExecutorService executor = Executors.newSingleThreadExecutor();

    public static void logComplaint(int complaintId, int studentId){

        try(FileWriter writer = new FileWriter("complaint_activity.log", true)) {

            writer.write("Complaint ID: " + complaintId + " submitted by Student ID: " + studentId + "\n");

        }
        catch(IOException e) {
            System.out.println("Unable to write complaint log.");
        }
    }

    public static void logComplaintAsync(int complaintId, int studentId){

        executor.submit(()-> {
            logComplaint(complaintId, studentId);
        });

    }

    public static void shutdownLogger(){
        executor.shutdown();
    }
    
}
