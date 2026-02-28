import java.time.LocalDateTime;

public class BorrowRecord {
    private long bookId;
    private LocalDateTime borrowDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;
    
    public BorrowRecord(long bookId, LocalDateTime borrowDate, LocalDateTime dueDate) {
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }
    
    public long getBookId() {
        return bookId;
    }
    
    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }
    
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    
    public LocalDateTime getReturnDate() {
        return returnDate;
    }
    
    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
}
