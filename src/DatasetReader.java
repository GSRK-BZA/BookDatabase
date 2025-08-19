import java.io.*;
import java.util.*;

public class DatasetReader {
    private static final String CSV_DELIMITER = ",";
    
    public static List<Book> readBooksFromCSV(String filename) throws IOException {
        List<Book> books = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                // Skip header row
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                try {
                    Book book = parseBookFromLine(line);
                    if (book != null) {
                        books.add(book);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing line: " + line + " - " + e.getMessage());
                }
            }
        }
        
        return books;
    }
    
    private static Book parseBookFromLine(String line) {
        // Handle CSV parsing with potential commas in quoted fields
        List<String> fields = parseCSVLine(line);
        
        if (fields.size() < 7) {
            throw new IllegalArgumentException("Insufficient fields in line");
        }
        
        try {
            String name = fields.get(0).trim();
            String author = fields.get(1).trim();
            double userRating = Double.parseDouble(fields.get(2).trim());
            int reviews = Integer.parseInt(fields.get(3).trim());
            double price = Double.parseDouble(fields.get(4).trim());
            int year = Integer.parseInt(fields.get(5).trim());
            String genre = fields.get(6).trim();
            
            return new Book(name, author, userRating, reviews, price, year, genre);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in line", e);
        }
    }
    
    private static List<String> parseCSVLine(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                fields.add(currentField.toString());
                currentField.setLength(0);
            } else {
                currentField.append(c);
            }
        }
        
        fields.add(currentField.toString());
        return fields;
    }
}
