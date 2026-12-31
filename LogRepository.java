
package engine;

import model.LogEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LogRepository {
    private final List<LogEntry>logs;

    public LogRepository() {
        logs = new ArrayList<>();
    }
    
    public void addLog(LogEntry log){
        
        if(log==null){
            throw new IllegalArgumentException("Log cannot be null");
        }
        logs.add(log);
    }
    
    public void addAll(List<LogEntry>newLogs){
        if(newLogs==null){
            throw new IllegalArgumentException("Log list canot be null");
        }
        for(LogEntry log : newLogs){
            addLog(log);
        }
    }
    
    public List<LogEntry>getAllLogs(){
        return Collections.unmodifiableList(logs);
    }
    
    public int getLogCount(){
        return logs.size();
    }
    
    public void clearLogs(){
        logs.clear();
    }
     
}
