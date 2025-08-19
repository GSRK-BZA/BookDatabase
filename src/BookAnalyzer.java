import java.util.*;
import java.util.stream.Collectors;

public class BookAnalyzer {
    private List<Book> books;
    
    public BookAnalyzer(List<Book> books) {
        this.books = books;
    }
    
    /**
     * Returns the total number of books by a specific author
     */
    public int getTotalBooksByAuthor(String authorName) {
        return (int) books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .count();
    }
    
    /**
     * Returns a set of all unique authors in the dataset
     */
    public Set<String> getAllAuthors() {
        return books.stream()
                .map(Book::getAuthor)
                .collect(Collectors.toSet());
    }
    
    /**
     * Returns all books by a specific author
     */
    public List<Book> getBooksByAuthor(String authorName) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .collect(Collectors.toList());
    }
    
    /**
     * Returns all books with a specific user rating
     */
    public List<Book> getBooksByRating(double rating) {
        return books.stream()
                .filter(book -> Math.abs(book.getUserRating() - rating) < 0.01) // Handle double comparison
                .collect(Collectors.toList());
    }
    
    /**
     * Returns name and price information for all books by an author
     */
    public Map<String, Double> getBookPricesByAuthor(String authorName) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .collect(Collectors.toMap(
                    Book::getName,
                    Book::getPrice,
                    (existing, replacement) -> existing // Handle duplicate keys
                ));
    }
    
    /**
     * Additional utility methods for enhanced functionality
     */
    
    public List<Book> getBooksByGenre(String genre) {
        return books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
    
    public List<Book> getBooksByYear(int year) {
        return books.stream()
                .filter(book -> book.getYear() == year)
                .collect(Collectors.toList());
    }
    
    public List<Book> getBooksByPriceRange(double minPrice, double maxPrice) {
        return books.stream()
                .filter(book -> book.getPrice() >= minPrice && book.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
    
    public OptionalDouble getAverageRatingByAuthor(String authorName) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .mapToDouble(Book::getUserRating)
                .average();
    }
    
    public List<Book> getTopRatedBooks(int limit) {
        return books.stream()
                .sorted((b1, b2) -> Double.compare(b2.getUserRating(), b1.getUserRating()))
                .limit(limit)
                .collect(Collectors.toList());
    }
}
