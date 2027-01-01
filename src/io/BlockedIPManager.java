
package io;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class BlockedIPManager {
    public void saveBlockedIPs(List<String> blockedIPs) {
        try {
            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("data/blooked-ips"));
            if (blockedIPs == null || blockedIPs.isEmpty()) {
                writer.write("No blocked IP addresses.");
                writer.newLine();
            } else {
                for (String ip : blockedIPs) {
                    writer.write(ip);
                    writer.newLine();
                }
            }
            writer.close();
            System.out.println("Blocked IPs saved successfully.");
        } catch (IOException e) {

            System.out.println("Error saving blocked IPs: "
                    + e.getMessage());
        }
    }
}
