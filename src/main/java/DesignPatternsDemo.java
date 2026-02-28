import java.time.LocalDateTime;
import java.util.List;

public class DesignPatternsDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Design Patterns Demo ===\n");
        
        // ===== OBSERVER PATTERN DEMO =====
        System.out.println("--- Observer Pattern Demo ---");
        BookLendingProcess lendingProcess = new BookLendingProcess();
        
        // Register observers
        lendingProcess.addObserver(new EmailNotifier());
        lendingProcess.addObserver(new SMSNotifier());
        
        // Create patron and book for demo
        Patron patron = new Patron("John Doe", "john@example.com", "1234567890");
        Patron.addPatron(patron);
        
        Book book = new Book("1984", "George Orwell", 9780451524935L, LocalDateTime.of(1949, 6, 8, 0, 0));
        Book.addBook(book);
        
        // Checkout - observers will be notified
        lendingProcess.checkoutBook(patron.getPatronId(), book.getBookId(), 
            LocalDateTime.now(), LocalDateTime.now().plusDays(14));
        
        System.out.println();
        
        // Return - observers will be notified
        lendingProcess.returnBook(patron.getPatronId(), book.getBookId(), LocalDateTime.now());
        
        System.out.println("\n");
        
        // ===== FACTORY PATTERN DEMO =====
        System.out.println("--- Factory Pattern Demo ---");
        
        // Create different types of books using factory
        Book physicalBook = BookFactory.createBook("PHYSICAL", "The Great Gatsby", 
            "F. Scott Fitzgerald", 9780743273565L, LocalDateTime.of(1925, 4, 10, 0, 0));
        Book.addBook(physicalBook);
        System.out.println("Created: " + ((PhysicalBook)physicalBook).getBookType() + " - " + physicalBook.getTitle());
        
        Book ebook = BookFactory.createBook("EBOOK", "Digital Fortress", 
            "Dan Brown", 9780312263126L, LocalDateTime.of(1998, 1, 1, 0, 0));
        Book.addBook(ebook);
        System.out.println("Created: " + ((EBook)ebook).getBookType() + " - " + ebook.getTitle());
        
        Book audioBook = BookFactory.createBook("AUDIOBOOK", "Becoming", 
            "Michelle Obama", 9781524763138L, LocalDateTime.of(2018, 11, 13, 0, 0));
        Book.addBook(audioBook);
        System.out.println("Created: " + ((AudioBook)audioBook).getBookType() + " - " + audioBook.getTitle());
        
        System.out.println("\n");
        
        // ===== STRATEGY PATTERN DEMO =====
        System.out.println("--- Strategy Pattern Demo ---");
        
        BookSearchContext searchContext = new BookSearchContext();
        
        // Search by Title
        searchContext.setStrategy(new TitleSearchStrategy());
        List<Book> titleResults = searchContext.executeSearch("Great");
        System.out.println("Title search for 'Great': Found " + titleResults.size() + " book(s)");
        for (Book b : titleResults) {
            System.out.println("  - " + b.getTitle() + " by " + b.getAuthor());
        }
        
        System.out.println();
        
        // Search by Author
        searchContext.setStrategy(new AuthorSearchStrategy());
        List<Book> authorResults = searchContext.executeSearch("Orwell");
        System.out.println("Author search for 'Orwell': Found " + authorResults.size() + " book(s)");
        for (Book b : authorResults) {
            System.out.println("  - " + b.getTitle() + " by " + b.getAuthor());
        }
        
        System.out.println();
        
        // Search by ISBN
        searchContext.setStrategy(new ISBNSearchStrategy());
        List<Book> isbnResults = searchContext.executeSearch("9780451524935");
        System.out.println("ISBN search for '9780451524935': Found " + isbnResults.size() + " book(s)");
        for (Book b : isbnResults) {
            System.out.println("  - " + b.getTitle() + " by " + b.getAuthor());
        }
        
        System.out.println("\n=== Demo Complete ===");
    }
}
