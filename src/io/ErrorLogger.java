
package io;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class ErrorLogger {
    public void logError(String errorMessage) {
        
        try {
        BufferedWriter writer = new BufferedWriter(
          new FileWriter("data/error_log", true));
            writer.write(LocalDateTime.now()
           + " - " + errorMessage);
            writer.newLine();
            writer.close();
            System.out.println("Error saved successfully.");
            
        } catch (IOException e) {
            System.out.println("Cannot save error: "
                  + e.getMessage());
        }
    }
}
