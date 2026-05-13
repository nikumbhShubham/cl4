import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class WordCountLocal {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java WordCountLocal <filename>");
            return;
        }

        String fileName = args[0];
        Map<String, Integer> wordCounts = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                // SIMULATING THE MAP PHASE
                String[] words = line.toLowerCase().split("\\s+");
                for (String word : words) {
                    if (word.isEmpty()) continue;
                    
                    // SIMULATING THE REDUCE PHASE
                    wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        // Printing results sorted by word (Simulating Hadoop's sorting)
        System.out.println("=== Word Count Results ===");
        Map<String, Integer> sortedCounts = new TreeMap<>(wordCounts);
        for (Map.Entry<String, Integer> entry : sortedCounts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
