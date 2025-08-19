import java.io.IOException;
import java.util.*;

public class Main {
    private static final String CSV_FILE = "../data.csv";
    private static BookAnalyzer analyzer;
    private static BookReportGenerator reportGenerator;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        
        try {
            // Initialize the application
            initializeApplication();
            
            // Display welcome message
            displayWelcomeMessage();
            
            // Main application loop
            runMainLoop();
            
        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + e.getMessage());
            System.err.println("Please ensure 'data.csv' file exists in the project directory.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
    
    private static void initializeApplication() throws IOException {
        System.out.println("Loading dataset...");
        List<Book> books = DatasetReader.readBooksFromCSV(CSV_FILE);
        analyzer = new BookAnalyzer(books);
        reportGenerator = new BookReportGenerator(analyzer);
        System.out.println("Successfully loaded " + books.size() + " books from dataset.");
    }
    
    private static void displayWelcomeMessage() {
        System.out.println("\n" + repeatChar('=', 60));
        System.out.println("AMAZON BESTSELLING BOOKS ANALYZER");
        System.out.println("Analyzing Amazon's Top 50 Bestselling Books (2009-2019)");
        System.out.println(repeatChar('=', 60));
    }

    // Helper method to repeat a character n times (for Java < 11 compatibility)
    private static String repeatChar(char c, int n) {
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
    
    private static void runMainLoop() {
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getMenuChoice();
            
            switch (choice) {
                case 1:
                    handleBookCountByAuthor();
                    break;
                case 2:
                    handleAllAuthors();
                    break;
                case 3:
                    handleBooksByAuthor();
                    break;
                case 4:
                    handleBooksByRating();
                    break;
                case 5:
                    handleBookPricesByAuthor();
                    break;
                case 0:
                    running = false;
                    System.out.println("Thank you for using the Books Analyzer!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println(" MAIN MENU");
        System.out.println(repeatChar('-', 30));
        System.out.println("1.Count books by author");
        System.out.println("2.Show all authors");
        System.out.println("3.Show books by author");
        System.out.println("4.Show books by rating");
        System.out.println("5.Show book prices by author");
        System.out.println("0.Exit");
        System.out.print("\nEnter your choice: ");
    }
    
    private static int getMenuChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    private static void handleBookCountByAuthor() {
        System.out.print("\nEnter author name: ");
        String authorName = scanner.nextLine().trim();
        
        if (authorName.isEmpty()) {
            System.out.println("Author name cannot be empty.");
            return;
        }
        
        int count = analyzer.getTotalBooksByAuthor(authorName);
        System.out.printf("Total books by '%s': %d%n", authorName, count);
    }
    
    private static void handleAllAuthors() {
        reportGenerator.printAllAuthors();
    }
    
    private static void handleBooksByAuthor() {
        System.out.print("\nEnter author name: ");
        String authorName = scanner.nextLine().trim();
        
        if (authorName.isEmpty()) {
            System.out.println("Author name cannot be empty.");
            return;
        }
        
        reportGenerator.printBooksByAuthor(authorName);
    }
    
    private static void handleBooksByRating() {
        System.out.print("\nEnter rating (e.g., 4.7): ");
        try {
            double rating = Double.parseDouble(scanner.nextLine().trim());
            reportGenerator.printBooksByRating(rating);
        } catch (NumberFormatException e) {
            System.out.println("Invalid rating format. Please enter a valid number.");
        }
    }
    
    private static void handleBookPricesByAuthor() {
        System.out.print("\nEnter author name: ");
        String authorName = scanner.nextLine().trim();
        
        if (authorName.isEmpty()) {
            System.out.println("Author name cannot be empty.");
            return;
        }
        
        reportGenerator.printBookPricesByAuthor(authorName);
    }
    
}
