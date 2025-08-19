public class Book {
    private String name;
    private String author;
    private double userRating;
    private int reviews;
    private double price;
    private int year;
    private String genre;
    
    // Constructor
    public Book(String name, String author, double userRating, int reviews, 
                double price, int year, String genre) {
        this.name = name;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.year = year;
        this.genre = genre;
    }
    
    // Getters
    public String getName() { return name; }
    public String getAuthor() { return author; }
    public double getUserRating() { return userRating; }
    public int getReviews() { return reviews; }
    public double getPrice() { return price; }
    public int getYear() { return year; }
    public String getGenre() { return genre; }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setAuthor(String author) { this.author = author; }
    public void setUserRating(double userRating) { this.userRating = userRating; }
    public void setReviews(int reviews) { this.reviews = reviews; }
    public void setPrice(double price) { this.price = price; }
    public void setYear(int year) { this.year = year; }
    public void setGenre(String genre) { this.genre = genre; }
    
    // Display method
    public void printDetails() {
        System.out.printf("%-50s | %-25s | %.1f | %6d | $%6.2f | %4d | %-10s%n",
                name, author, userRating, reviews, price, year, genre);
    }
    
    @Override
    public String toString() {
        return String.format("Book{name='%s', author='%s', rating=%.1f, reviews=%d, price=$%.2f, year=%d, genre='%s'}",
                name, author, userRating, reviews, price, year, genre);
    }
}
