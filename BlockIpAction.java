
package app;
import io.BlockedIPManager;
import java.util.ArrayList;
import java.util.List;

public class BlockIpAction {
    private List<String> blockedIPs;
    public BlockIpAction() {
        blockedIPs = new ArrayList<>();
    }
    
    public void blockIP(String ipAddress) {
        if (ipAddress == null || ipAddress.trim().isEmpty()) {
            System.out.println("Invalid IP address");
            return;
        }
        if (!blockedIPs.contains(ipAddress)) {
            blockedIPs.add(ipAddress);
            System.out.println("IP added:" + ipAddress);
        } else {
            System.out.println("IP already exists");
        }
    }
    public void saveBlockedIPs() {
        BlockedIPManager manager = new BlockedIPManager();
        manager.saveBlockedIPs(blockedIPs);
    }
    public List<String> getBlockedIPs() {
        return blockedIPs;
    }
}
