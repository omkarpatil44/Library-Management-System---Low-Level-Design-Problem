import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Patron {
    private static final Logger logger = LoggerFactory.getLogger(Patron.class);
    private static long idCounter = 1;
    private long patronId;
    private String name;
    private String email;
    private String phone;
    private List<BorrowRecord> borrowingHistory;
    
    private static List<Patron> objPatron = new ArrayList<>();
    
    public Patron(String name, String email, String phone) {
        this.patronId = idCounter++;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowingHistory = new ArrayList<>();
    }
    
    public static void addPatron(Patron patron) {
        objPatron.add(patron);
        logger.info("Patron added - PatronId: {}, Name: {}", patron.patronId, patron.name);
    }
    
    public static void updatePatron(long patronId, String newName, String newEmail, String newPhone) {
        for (Patron patron : objPatron) {
            if (patron.patronId == patronId) {
                patron.name = newName;
                patron.email = newEmail;
                patron.phone = newPhone;
                logger.info("Patron updated - PatronId: {}", patronId);
                break;
            }
        }
    }
    
    public void addBorrowRecord(long bookId, LocalDateTime borrowDate, LocalDateTime dueDate) {
        borrowingHistory.add(new BorrowRecord(bookId, borrowDate, dueDate));
    }
    
    public void returnBook(long bookId, LocalDateTime returnDate) {
        for (BorrowRecord record : borrowingHistory) {
            if (record.getBookId() == bookId && record.getReturnDate() == null) {
                record.setReturnDate(returnDate);
                break;
            }
        }
    }
    
    public long getPatronId() {
        return patronId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public List<BorrowRecord> getBorrowingHistory() {
        return borrowingHistory;
    }
    
    public static List<Patron> getObjPatron() {
        return objPatron;
    }
    
}
