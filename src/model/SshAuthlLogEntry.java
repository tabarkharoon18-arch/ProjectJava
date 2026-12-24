package model;

public class SshAuthlLogEntry extends LogEntry {
 
    private boolean successful;

    public SshAuthlLogEntry(boolean successful, String timestamp, String ipAddress, String username) {
        super(timestamp, ipAddress, username);
        this.successful = successful;
    }
    
    @Override
    public String getEventTypy() {
     return "SSH";
    }

    @Override
    public String getDescription() {
    return successful 
            ?"Successful SSH login "
            :"Failed SSH login";
    }
    
    @Override
    public int getSeverity() {
    return successful ?1:3;
    }
    
    public boolean isSuccessful(){
    return successful;
    }
    
}
