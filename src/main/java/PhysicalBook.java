import java.time.LocalDateTime;

public class PhysicalBook extends Book {
    private String shelfLocation;
    
    public PhysicalBook(String title, String author, long ISBN, LocalDateTime publicationYear) {
        super(title, author, ISBN, publicationYear);
        this.shelfLocation = "Not assigned";
    }
    
    public String getShelfLocation() {
        return shelfLocation;
    }
    
    public void setShelfLocation(String shelfLocation) {
        this.shelfLocation = shelfLocation;
    }
    
    public String getBookType() {
        return "Physical Book";
    }
}
