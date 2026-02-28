import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Book {
    private static final Logger logger = LoggerFactory.getLogger(Book.class);
    private static long idCounter = 1;
    private long bookId;
    private String title;
    private String author;
    private long ISBN;
    private LocalDateTime publicationYear;
    
    private static List<Book> objBook = new ArrayList<>();
    
    public Book(String title, String author, long ISBN, LocalDateTime publicationYear) {
        this.bookId = idCounter++;
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
        this.publicationYear = publicationYear;
    }
    
    public static void addBook(Book book) {
        objBook.add(book);
        logger.info("Book added - BookId: {}, Title: {}", book.bookId, book.title);
    }
    
    public static void removeBook(long bookId) {
        boolean removed = objBook.removeIf(book -> book.bookId == bookId);
        if (removed) {
            logger.info("Book removed - BookId: {}", bookId);
        } else {
            logger.warn("Remove failed - Book not found: {}", bookId);
        }
    }
    
    public static void updateBook(long bookId, String newTitle, String newAuthor, long newISBN, LocalDateTime newPublicationYear) {
        for (Book book : objBook) {
            if (book.bookId == bookId) {
                book.title = newTitle;
                book.author = newAuthor;
                book.ISBN = newISBN;
                book.publicationYear = newPublicationYear;
                logger.info("Book updated - BookId: {}", bookId);
                break;
            }
        }
    }
    
    public static List<Book> searchByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : objBook) {
            if (book.title.equalsIgnoreCase(title)) {
                result.add(book);
            }
        }
        return result;
    }
    
    public static List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : objBook) {
            if (book.author.equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }
    
    public static Book searchByISBN(long ISBN) {
        for (Book book : objBook) {
            if (book.ISBN == ISBN) {
                return book;
            }
        }
        return null;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public long getISBN() {
        return ISBN;
    }
    
    public LocalDateTime getPublicationYear() {
        return publicationYear;
    }
    
    public long getBookId() {
        return bookId;
    }
    
    public static List<Book> getObjBook() {
        return objBook;
    }
}
