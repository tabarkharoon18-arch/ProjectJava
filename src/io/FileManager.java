package io;
import engine.LogParser;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.LogEntry;

public class FileManager {
     public List<LogEntry> readLogs(String filePath)  throws IOException{
     
     List<LogEntry>logs= new ArrayList<>();
     LogParser parser =new LogParser();
     try(BufferedReader reader= new BufferedReader(new FileReader(filePath))){
         
         String line;
         while((line= reader.readLine()) != null){
         if (line.trim().isEmpty()){
         continue;
         
         }
         try{
         LogEntry log =parser.parse(line);
         logs.add(log);
         
         
         }
         catch (IllegalArgumentException e){
         
         System.out.println("Invalid log line: " + line);
                    
         ErrorLogger logger = new ErrorLogger();

         logger.logError("Invalid log line: " + line+ " | " + e.getMessage());
         }
         }  
     }
     return logs;
     }
             
}
