




































































package engine;

import model.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

public class LogParser {
    
 public LogEntry parse(String line){
    if(line==null || line.trim().isEmpty()){
    throw new IllegalArgumentException("Log line cannot be empty");
    }
    
    String[] parts =line.split(",");
    
    if(parts.length<4){
        throw new IllegalArgumentException("Invalid log format");
    }
   String type = parts[0].trim();
   String timestamp = parts[1].trim();
   String ipAddress = parts[2].trim();
   String username = parts[3].trim();
   
   switch(type.toUpperCase()){
       case "SSH":
           if(parts.length!=5){
               throw new IllegalArgumentException("Invalid SSH log");
           }
           boolean successful = Boolean.parseBoolean(parts[4].trim());
           
           return new SshAuthlLogEntry(successful,timestamp,ipAddress,username);
       case "HTTP":
           if(parts.length!=6){
               throw new IllegalArgumentException("Invalid HTTP log");
           }
           String request = parts[4].trim();
           int statusCode = Integer.parseInt(parts[5].trim());
           
           return new HttpLogEntry(request,statusCode,timestamp,ipAddress,username);
       case "FIREWALL":
           if(parts.length!=6){
               throw new IllegalArgumentException("Invalid Firewall log");
           }
           String action = parts[4].trim();
           int port = Integer.parseInt(parts[5].trim());
           
           return new FirewallLogEntry(action,port,timestamp,ipAddress,username);
       default:
           throw new IllegalArgumentException("Unknown log type:"+type);
   }
 }
}
