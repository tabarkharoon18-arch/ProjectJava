
package app;

import io.FileManager;
import io.ReportGenerator;
import io.ErrorLogger;
import engine.LogRepository;
import engine.SecurityAnalyzer;
import model.LogEntry;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        FileManager fileManager = new FileManager();
        LogRepository repository = new LogRepository();
        SecurityAnalyzer analyzer = new SecurityAnalyzer();
        ReportGenerator report = new ReportGenerator();
        ErrorLogger errorLogger = new ErrorLogger();

        BlockIpAction blockAction = new BlockIpAction();

        try {

            // 1. Read input logs
            List<LogEntry> logs =
                    fileManager.readLogs("data/input");

            // 2. Store logs in repository
            repository.addAll(logs);

            // 3. Analyze security logs
            List<String> alerts =
                analyzer.analyze(repository.getAllLogs());

            // 4. Print total logs
            System.out.println("===== SECURITY SYSTEM =====");

            System.out.println("Total Logs: "
                + repository.getLogCount());

            System.out.println("Security Alerts: "
                + alerts.size());

            // 5. Display alerts and block suspicious IPs
            for (String alert : alerts) {

                System.out.println(alert);

                if (alert.startsWith(
                    "POSSIBLE BRUTE FORCE ATTACK")) {

                    String[] parts = alert.split("\\|");

                    if (parts.length > 1) {

                        String ip = parts[1]
                            .replace("IP:", "")
                            .trim();

                        blockAction.blockIP(ip);
                    }
                }
            }

            // 6. Save blocked IP addresses
            blockAction.saveBlockedIPs();

            // 7. Generate security report
            report.generateReport(alerts);

            System.out.println("Total Blocked IPs: "
                + blockAction.getBlockedIPs().size());

            System.out.println(
                "Security Analysis Completed.");

        } catch (IOException e) {

            System.out.println("File Error: "
                + e.getMessage());

            errorLogger.logError(e.getMessage());
        }
    }
}
