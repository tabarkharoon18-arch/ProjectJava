package app;

import io.FileManager;
import io.ReportGenerator;
import engine.LogRepository;
import engine.SecurityAnalyzer;
import model.LogEntry;
import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Step 1: Create FileManager
        FileManager fileManager = new FileManager();

        // Step 2: Create LogRepository
        LogRepository repository = new LogRepository();

        // Step 3: Create SecurityAnalyzer
        SecurityAnalyzer analyzer = new SecurityAnalyzer();

        // Step 4: Create ReportGenerator
        ReportGenerator report = new ReportGenerator();

        try {

            // Read logs from input.csv
            List<LogEntry> logs =
                    fileManager.readLogs("data/input");

            // Add logs to repository
            repository.addAll(logs);

            // Analyze logs and detect attacks
            List<String> alerts =
                    analyzer.analyze(repository.getAllLogs());

            // Print results
            System.out.println("Total Logs: "
                    + repository.getLogCount());

            System.out.println("Security Alerts: "
                    + alerts.size());

            // Save security report
            report.generateReport(alerts);

        } catch (IOException e) {

            System.out.println("File Error: "
                    + e.getMessage());
        }
    }
}


































