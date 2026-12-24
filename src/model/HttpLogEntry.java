
package model;

public class HttpLogEntry extends LogEntry {
 private String request;
 private int statuscode;

    public HttpLogEntry(String request, int statuscode, String timestamp, String ipAddress, String username) {
        super(timestamp, ipAddress, username);
        this.request = request;
        this.statuscode = statuscode;
    }
 
 
    @Override
    public String getEventTypy() {
        return "HTTP";
    }

    @Override
    public String getDescription() {
       return "Request: " + request
         + " | Status: " + statuscode;
    }

    @Override
    public int getSeverity() {
       return statuscode >= 400 ? 3 : 1;  
    }
    
}
