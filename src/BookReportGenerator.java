import java.util.*;

public class BookReportGenerator {
    private BookAnalyzer analyzer;
    
    public BookReportGenerator(BookAnalyzer analyzer) {
        this.analyzer = analyzer;
    }

    private String repeatChar(char c, int n) {
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
    
    public void printHeader() {
        System.out.println(repeatChar('=', 120));
        System.out.printf("%-50s | %-25s | %-6s | %-6s | %-8s | %-4s | %-10s%n",
                "BOOK NAME", "AUTHOR", "RATING", "REVIEWS", "PRICE", "YEAR", "GENRE");
        System.out.println(repeatChar('=', 120));
    }
    
    public void printBooksByAuthor(String authorName) {
        System.out.println("Books by " + authorName + ":");        
        List<Book> books = analyzer.getBooksByAuthor(authorName);
        if (books.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
            return;
        }
        
        // printHeader();
        books.forEach(book -> System.out.println(book.getName()));
        System.out.println("\nTotal books by " + authorName + ": " + books.size());
    }
    
    public void printAllAuthors() {
        System.out.println("All Authors in Dataset:");
        System.out.println(repeatChar('-', 30));
        
        Set<String> authors = analyzer.getAllAuthors();
        authors.stream()
                .sorted()
                .forEach(author -> System.out.println(author));
        
        System.out.println("\nTotal unique authors: " + authors.size());
    }
    
    public void printBooksByRating(double rating) {
        System.out.println("Books with rating " + rating + ":");
        System.out.println(repeatChar('-', 30));
        
        List<Book> books = analyzer.getBooksByRating(rating);
        if (books.isEmpty()) {
            System.out.println("No books found with rating: " + rating);
            return;
        }
        
        printHeader();
        books.forEach(Book::printDetails);
        System.out.println("\nTotal books with rating " + rating + ": " + books.size());
    }
    
    public void printBookPricesByAuthor(String authorName) {
        System.out.println("Book Prices by " + authorName + ":");
        System.out.println(repeatChar('-', 50));
        
        Map<String, Double> bookPrices = analyzer.getBookPricesByAuthor(authorName);
        if (bookPrices.isEmpty()) {
            System.out.println("No books found for author: " + authorName);
            return;
        }
        
        bookPrices.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> 
                    System.out.printf("%-60s: $%.2f%n", entry.getKey(), entry.getValue()));
        
        double totalValue = bookPrices.values().stream().mapToDouble(Double::doubleValue).sum();
        System.out.printf("\nTotal value of books: $%.2f%n", totalValue);
    }
    
}
