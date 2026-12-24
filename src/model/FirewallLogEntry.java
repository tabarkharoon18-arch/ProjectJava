
package model;

public class FirewallLogEntry extends LogEntry {
 private String action ;
 private int port;

    public FirewallLogEntry(String action, int port, String timestamp, String ipAddress, String username) {
        super(timestamp, ipAddress, username);
        this.action = action;
        this.port = port;
    }
 
 
    @Override
    public String getEventTypy() {
        return "FIREWALL";
    }

    @Override
    public String getDescription() {
        return "Firewall action:"+ action +" | port:"+port;
    }

    @Override
    public int getSeverity() {
      return action.equalsIgnoreCase("BLOCK")?2:3;
    }
 
}
