package logAnalyzer;
import java.io.*;
import java.util.*;

public class LogAnalyzer {

    
    public static Map<String, List<String>> log_analyzer(String filename) {
        Map<String, List<String>> result = new HashMap<>();
        result.put("ERROR", new ArrayList<>());
        result.put("WARNING", new ArrayList<>());
        result.put("INFO", new ArrayList<>());

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("[ERROR]")) {
                    result.get("ERROR").add(line);
                } else if (line.startsWith("[WARNING]")) {
                    result.get("WARNING").add(line);
                } else if (line.startsWith("[INFO]")) {
                    result.get("INFO").add(line);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("El archivo no existe: " + filename);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return result;
    }

    
    public static void main(String[] args) {
        String filename = "C:/Users/Ivan2/eclipse-workspace/ReadLogFileFunction/src/logAnalyzer/server_logs.txt";
        Map<String, List<String>> logs = log_analyzer(filename);

        System.out.println("===== LOG REPORT =====");
        for (String key : logs.keySet()) {
            System.out.println("\n" + key + ":");
            for (String line : logs.get(key)) {
                System.out.println("  " + line);
            }
        }
    }
}