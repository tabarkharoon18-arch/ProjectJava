
package model;

public abstract class LogEntry {
   private String timestamp;
   private String ipAddress;
   private String username;

    public LogEntry(String timestamp, String ipAddress, String username) {
        this.timestamp = timestamp;
        this.ipAddress = ipAddress;
        this.username = username;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public String getUsername() {
        return username;
    }
   
   public abstract String getEventTypy();
   public abstract String getDescription();
   public abstract int getSeverity();
}
