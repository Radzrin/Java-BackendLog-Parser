package LP;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.management.AttributeList;

/**
 *
 * @author Radzrin
 * @since 2026/07/04
 */
public class InputFile {
    
    /**
     * 
     * checks if the log file is in a .txt, .json or .log format 
     * 
     * @param filePath the path of the file we're opening
     * @return true if the file path is valid and false if not
     */
    boolean checkFileExtention(String filePath){
        if(filePath.endsWith(".txt")){
            return true;
        }
        if(filePath.endsWith(".json")){
            return true;
        }
        
        if(filePath.endsWith(".log")){
            return true;
        }
        
        return false;
    }
    
   /**
    * iterates through the file to save every line to an object making sure the format is valid
    * formats:
    * 127.0.0.1 ident alice [01/May/2025:07:20:10 +0000] "GET /index.html HTTP/1.1" 200 9481
    * GET /index.html HTTP/1.1" 200
    * 
    * @param filePath the path of the file we're opening
    * @return false if the file content is empty or erroneous
    */
    boolean iterateFile(String filePath){
        File logFile = new File(filePath);
        Path path = Paths.get(filePath);
        
        try {
            Scanner sc = new Scanner(logFile);
            
            if(Files.size(path) == 0){
                return false;
            }
            Pattern pattern = Pattern.compile("^((?:[0-1]?\\d?\\d?|2[0-4]\\d|25[0-5])\\.){3}(?:[0-1]?\\d?\\d?|2[0-4]\\d|25[0-5]) ident .{1,} \\[([0-2]\\d|3[01])\\/(\\w{3,9})\\/(\\d{4}):(\\d{2}):(\\d{2}):(\\d{2}) \\+\\d{4}\\] \"GET \\/(\\w*\\.\\w* )(\\w*\\/\\d\\.\\d)\" (\\d{3}) (\\d+)$", Pattern.CASE_INSENSITIVE);
            while(sc.hasNextLine()){
                 Matcher matcher = pattern.matcher(sc.nextLine());
                 boolean matchFound = matcher.find();
                 
                if(matchFound) {
                  System.out.println("Match found");
                } else {
                  System.out.println("Match not found");
                }
            }
            
            return true;
            
            
        } catch (Exception e) {
            System.err.println("something went wrong while opening the file " + e);
        }
        
        
        return false;
    }
    
    
}
