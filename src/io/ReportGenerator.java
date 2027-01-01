
package io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ReportGenerator {

    // Save security alerts in output.txt
    public void generateReport(List<String> alerts) {

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("data/output"))) {

            writer.write("===== SECURITY REPORT =====");
            writer.newLine();

            if (alerts == null || alerts.isEmpty()) {
                writer.write("No security threats detected.");
                writer.newLine();
            } else {
                for (String alert : alerts) {
                    writer.write(alert);
                    writer.newLine();
                }
            }

            writer.write("===========================");

            System.out.println("Report saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
        }
    }
}

