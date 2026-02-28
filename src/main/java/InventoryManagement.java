import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class InventoryManagement {
    private static final Logger logger = LoggerFactory.getLogger(InventoryManagement.class);
    private Set<Long> availableBooks;
    private Set<Long> borrowedBooks;
    
    public InventoryManagement() {
        this.availableBooks = new HashSet<>();
        this.borrowedBooks = new HashSet<>();
        logger.info("InventoryManagement initialized");
    }
    
    public void addBookToInventory(long bookId) {
        availableBooks.add(bookId);
        logger.info("Book added to inventory - BookId: {}", bookId);
    }
    
    public boolean checkoutBook(long bookId) {
        if (availableBooks.contains(bookId)) {
            availableBooks.remove(bookId);
            borrowedBooks.add(bookId);
            logger.info("Book checked out from inventory - BookId: {}", bookId);
            return true;
        }
        logger.warn("Checkout failed - Book not available in inventory: {}", bookId);
        return false;
    }
    
    public void returnBook(long bookId) {
        if (borrowedBooks.contains(bookId)) {
            borrowedBooks.remove(bookId);
            availableBooks.add(bookId);
            logger.info("Book returned to inventory - BookId: {}", bookId);
        } else {
            logger.warn("Return failed - Book not in borrowed list: {}", bookId);
        }
    }
    
    public boolean isAvailable(long bookId) {
        return availableBooks.contains(bookId);
    }
    
    public boolean isBorrowed(long bookId) {
        return borrowedBooks.contains(bookId);
    }
    
    public List<Long> getAllAvailableBooks() {
        return new ArrayList<>(availableBooks);
    }
    
    public List<Long> getAllBorrowedBooks() {
        return new ArrayList<>(borrowedBooks);
    }
}
