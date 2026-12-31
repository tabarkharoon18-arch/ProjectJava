
package engine;

import model.LogEntry;
import model.SshAuthlLogEntry;
import java.util.*;

public class SecurityAnalyzer {
  private static final int FAILED_LOGIN_THRESHOLD=5;

public List<String>analyze(List<LogEntry>logs){
    
    List<String>alerts=new ArrayList<>();
    Map<String,Integer>failedAttempts=new HashMap<>();
       for(LogEntry log:logs){
           if(log instanceof SshAuthlLogEntry){
              SshAuthlLogEntry ssh = (SshAuthlLogEntry) log;
              if(!ssh.isSuccessful()){
                  String ip =ssh.getIpAddress();
                  failedAttempts.put(ip,failedAttempts.getOrDefault(ip,0)+1);
              }
           }
           if(log.getSeverity()>=3){
               alerts.add("HIGH SEVERITY"
                    +log.getEventTypy()
                    +" | IP:"
                    +log.getIpAddress()
                    +" | "
                    +log.getDescription());
           }
       }
       for(Map.Entry<String,Integer>entry:failedAttempts.entrySet()){
         if(entry.getValue()>=FAILED_LOGIN_THRESHOLD){
             alerts.add("POSSIBLE BRUTE FORCE ATTACK"
             +" | IP: "
             +entry.getKey()
             +" | Failed attempts: "
             +entry.getValue());
         }   
       }
       return alerts;
}  
}
