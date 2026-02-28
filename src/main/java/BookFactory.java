import java.time.LocalDateTime;

public class BookFactory {
    
    public static Book createBook(String type, String title, String author, long ISBN, LocalDateTime publicationYear) {
        switch (type.toUpperCase()) {
            case "PHYSICAL":
                return new PhysicalBook(title, author, ISBN, publicationYear);
            case "EBOOK":
                return new EBook(title, author, ISBN, publicationYear);
            case "AUDIOBOOK":
                return new AudioBook(title, author, ISBN, publicationYear);
            default:
                return new Book(title, author, ISBN, publicationYear);
        }
    }
}
