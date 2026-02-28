import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookLendingProcess {
    private static final Logger logger = LoggerFactory.getLogger(BookLendingProcess.class);
    private List<LibraryObserver> observers = new ArrayList<>();
    
    public void addObserver(LibraryObserver observer) {
        observers.add(observer);
    }
    
    public void removeObserver(LibraryObserver observer) {
        observers.remove(observer);
    }
    
    private void notifyObservers(String event, String message) {
        for (LibraryObserver observer : observers) {
            observer.update(event, message);
        }
    }
    
    public boolean checkoutBook(long patronId, long bookId, LocalDateTime borrowDate, LocalDateTime dueDate) {
        logger.info("Checkout attempt - PatronId: {}, BookId: {}", patronId, bookId);
        
        Patron patron = findPatron(patronId);
        Book book = findBook(bookId);
        
        if (patron == null) {
            logger.error("Checkout failed - Patron not found: {}", patronId);
            return false;
        }
        
        if (book == null) {
            logger.error("Checkout failed - Book not found: {}", bookId);
            return false;
        }
        
        patron.addBorrowRecord(bookId, borrowDate, dueDate);
        logger.info("Book checked out successfully - PatronId: {}, BookId: {}", patronId, bookId);
        
        notifyObservers("BOOK_CHECKOUT", "Patron '" + patron.getName() + "' checked out '" + book.getTitle() + "'. Due: " + dueDate);
        return true;
    }
    
    public boolean returnBook(long patronId, long bookId, LocalDateTime returnDate) {
        logger.info("Return attempt - PatronId: {}, BookId: {}", patronId, bookId);
        
        Patron patron = findPatron(patronId);
        Book book = findBook(bookId);
        
        if (patron == null) {
            logger.error("Return failed - Patron not found: {}", patronId);
            return false;
        }
        
        patron.returnBook(bookId, returnDate);
        logger.info("Book returned successfully - PatronId: {}, BookId: {}", patronId, bookId);
        
        notifyObservers("BOOK_RETURN", "Patron '" + patron.getName() + "' returned '" + book.getTitle() + "'");
        return true;
    }

    private Patron findPatron(long patronId) {
        for (Patron patron : Patron.getObjPatron()) {
            if (patron.getPatronId() == patronId) {
                return patron;
            }
        }
        return null;
    }

    private Book findBook(long bookId) {
        for (Book book : Book.getObjBook()) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }
}
