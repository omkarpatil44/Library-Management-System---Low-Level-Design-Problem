import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static InventoryManagement inventory = new InventoryManagement();
    private static BookLendingProcess lendingProcess = new BookLendingProcess();
    
    public static void main(String[] args) {
        System.out.println("=== Library Management System ===\n");
        
        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Book Management");
            System.out.println("2. Patron Management");
            System.out.println("3. Lending Process");
            System.out.println("4. Inventory Management");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    bookManagement();
                    break;
                case 2:
                    patronManagement();
                    break;
                case 3:
                    lendingProcess();
                    break;
                case 4:
                    inventoryManagement();
                    break;
                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
    
    private static void bookManagement() {
        System.out.println("\n--- Book Management ---");
        System.out.println("a. Add Book");
        System.out.println("b. Remove Book");
        System.out.println("c. Update Book");
        System.out.println("d. Search by Title");
        System.out.println("e. Search by Author");
        System.out.println("f. Search by ISBN");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "a":
                addBook();
                break;
            case "b":
                removeBook();
                break;
            case "c":
                updateBook();
                break;
            case "d":
                searchByTitle();
                break;
            case "e":
                searchByAuthor();
                break;
            case "f":
                searchByISBN();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void addBook() {
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        
        System.out.print("Enter ISBN: ");
        long isbn = scanner.nextLong();
        
        System.out.print("Enter Publication Year: ");
        int year = scanner.nextInt();
        
        Book book = new Book(title, author, isbn, LocalDateTime.of(year, 1, 1, 0, 0));
        Book.addBook(book);
        inventory.addBookToInventory(book.getBookId());
        System.out.println("Book added successfully! Book ID: " + book.getBookId());
    }
    
    private static void removeBook() {
        System.out.print("Enter Book Title to remove: ");
        String title = scanner.nextLine();
        
        List<Book> books = Book.searchByTitle(title);
        if (books.isEmpty()) {
            System.out.println("Book not found!");
        } else if (books.size() == 1) {
            Book.removeBook(books.get(0).getBookId());
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Multiple books found. Please select:");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". ID: " + books.get(i).getBookId() + ", Author: " + books.get(i).getAuthor());
            }
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            if (choice > 0 && choice <= books.size()) {
                Book.removeBook(books.get(choice - 1).getBookId());
                System.out.println("Book removed successfully!");
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
    
    private static void updateBook() {
        System.out.print("Enter Book Title to update: ");
        String searchTitle = scanner.nextLine();
        
        List<Book> books = Book.searchByTitle(searchTitle);
        if (books.isEmpty()) {
            System.out.println("Book not found!");
            return;
        }
        
        Book bookToUpdate = null;
        if (books.size() == 1) {
            bookToUpdate = books.get(0);
        } else {
            System.out.println("Multiple books found. Please select:");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". ID: " + books.get(i).getBookId() + ", Author: " + books.get(i).getAuthor());
            }
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice > 0 && choice <= books.size()) {
                bookToUpdate = books.get(choice - 1);
            } else {
                System.out.println("Invalid choice!");
                return;
            }
        }
        
        System.out.print("Enter New Title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter New Author: ");
        String author = scanner.nextLine();
        
        System.out.print("Enter New ISBN: ");
        long isbn = scanner.nextLong();
        
        System.out.print("Enter New Publication Year: ");
        int year = scanner.nextInt();
        
        Book.updateBook(bookToUpdate.getBookId(), title, author, isbn, LocalDateTime.of(year, 1, 1, 0, 0));
        System.out.println("Book updated successfully!");
    }
    
    private static void searchByTitle() {
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        List<Book> books = Book.searchByTitle(title);
        
        if (books.isEmpty()) {
            System.out.println("No books found!");
        } else {
            System.out.println("Found " + books.size() + " book(s):");
            for (Book book : books) {
                System.out.println("ID: " + book.getBookId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor());
            }
        }
    }
    
    private static void searchByAuthor() {
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        List<Book> books = Book.searchByAuthor(author);
        
        if (books.isEmpty()) {
            System.out.println("No books found!");
        } else {
            System.out.println("Found " + books.size() + " book(s):");
            for (Book book : books) {
                System.out.println("ID: " + book.getBookId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor());
            }
        }
    }
    
    private static void searchByISBN() {
        System.out.print("Enter ISBN: ");
        long isbn = scanner.nextLong();
        Book book = Book.searchByISBN(isbn);
        
        if (book == null) {
            System.out.println("Book not found!");
        } else {
            System.out.println("Found: ID: " + book.getBookId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor());
        }
    }
    
    private static void patronManagement() {
        System.out.println("\n--- Patron Management ---");
        System.out.println("a. Add Patron");
        System.out.println("b. Update Patron");
        System.out.println("c. Show Borrowing History");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "a":
                addPatron();
                break;
            case "b":
                updatePatron();
                break;
            case "c":
                showBorrowingHistory();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void addPatron() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine();
        
        Patron patron = new Patron(name, email, phone);
        Patron.addPatron(patron);
        System.out.println("Patron added successfully! Patron ID: " + patron.getPatronId());
    }
    
    private static void updatePatron() {
        System.out.print("Enter Patron Name to update: ");
        String searchName = scanner.nextLine();
        
        Patron patronToUpdate = null;
        for (Patron patron : Patron.getObjPatron()) {
            if (patron.getName().equalsIgnoreCase(searchName)) {
                patronToUpdate = patron;
                break;
            }
        }
        
        if (patronToUpdate == null) {
            System.out.println("Patron not found!");
            return;
        }
        
        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter New Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Enter New Phone: ");
        String phone = scanner.nextLine();
        
        Patron.updatePatron(patronToUpdate.getPatronId(), name, email, phone);
        System.out.println("Patron updated successfully!");
    }
    
    private static void showBorrowingHistory() {
        System.out.print("Enter Patron Name: ");
        String searchName = scanner.nextLine();
        
        for (Patron patron : Patron.getObjPatron()) {
            if (patron.getName().equalsIgnoreCase(searchName)) {
                List<BorrowRecord> history = patron.getBorrowingHistory();
                if (history.isEmpty()) {
                    System.out.println("No borrowing history!");
                } else {
                    System.out.println("Borrowing History for " + patron.getName() + ":");
                    for (BorrowRecord record : history) {
                        System.out.println("BookId: " + record.getBookId() + ", Borrow: " + record.getBorrowDate() + ", Due: " + record.getDueDate() + ", Return: " + record.getReturnDate());
                    }
                }
                return;
            }
        }
        System.out.println("Patron not found!");
    }
    
    private static void lendingProcess() {
        System.out.println("\n--- Lending Process ---");
        System.out.println("a. Checkout Book");
        System.out.println("b. Return Book");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "a":
                checkoutBook();
                break;
            case "b":
                returnBook();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void checkoutBook() {
        System.out.print("Enter Patron Name: ");
        String patronName = scanner.nextLine();
        
        Patron patron = null;
        for (Patron p : Patron.getObjPatron()) {
            if (p.getName().equalsIgnoreCase(patronName)) {
                patron = p;
                break;
            }
        }
        
        if (patron == null) {
            System.out.println("Patron not found!");
            return;
        }
        
        System.out.print("Enter Book Title: ");
        String bookTitle = scanner.nextLine();
        
        List<Book> books = Book.searchByTitle(bookTitle);
        if (books.isEmpty()) {
            System.out.println("Book not found!");
            return;
        }
        
        Book book = null;
        if (books.size() == 1) {
            book = books.get(0);
        } else {
            System.out.println("Multiple books found. Please select:");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". ID: " + books.get(i).getBookId() + ", Author: " + books.get(i).getAuthor());
            }
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice > 0 && choice <= books.size()) {
                book = books.get(choice - 1);
            } else {
                System.out.println("Invalid choice!");
                return;
            }
        }
        
        System.out.print("Enter Due Days (e.g., 14): ");
        int dueDays = scanner.nextInt();
        scanner.nextLine();
        
        boolean success = lendingProcess.checkoutBook(patron.getPatronId(), book.getBookId(), LocalDateTime.now(), LocalDateTime.now().plusDays(dueDays));
        if (success) {
            inventory.checkoutBook(book.getBookId());
            System.out.println("Book checked out successfully!");
        } else {
            System.out.println("Checkout failed!");
        }
    }
    
    private static void returnBook() {
        System.out.print("Enter Patron Name: ");
        String patronName = scanner.nextLine();
        
        Patron patron = null;
        for (Patron p : Patron.getObjPatron()) {
            if (p.getName().equalsIgnoreCase(patronName)) {
                patron = p;
                break;
            }
        }
        
        if (patron == null) {
            System.out.println("Patron not found!");
            return;
        }
        
        System.out.print("Enter Book Title: ");
        String bookTitle = scanner.nextLine();
        
        List<Book> books = Book.searchByTitle(bookTitle);
        if (books.isEmpty()) {
            System.out.println("Book not found!");
            return;
        }
        
        Book book = null;
        if (books.size() == 1) {
            book = books.get(0);
        } else {
            System.out.println("Multiple books found. Please select:");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". ID: " + books.get(i).getBookId() + ", Author: " + books.get(i).getAuthor());
            }
            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice > 0 && choice <= books.size()) {
                book = books.get(choice - 1);
            } else {
                System.out.println("Invalid choice!");
                return;
            }
        }
        
        boolean success = lendingProcess.returnBook(patron.getPatronId(), book.getBookId(), LocalDateTime.now());
        if (success) {
            inventory.returnBook(book.getBookId());
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("Return failed!");
        }
    }
    
    private static void inventoryManagement() {
        System.out.println("\n--- Inventory Management ---");
        System.out.println("a. Show Available Books");
        System.out.println("b. Show Borrowed Books");
        System.out.print("Choose option: ");
        
        String choice = scanner.nextLine();
        
        switch (choice) {
            case "a":
                showAvailableBooks();
                break;
            case "b":
                showBorrowedBooks();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }
    
    private static void showAvailableBooks() {
        List<Long> available = inventory.getAllAvailableBooks();
        if (available.isEmpty()) {
            System.out.println("No available books!");
        } else {
            System.out.println("Available Books:");
            for (Long bookId : available) {
                for (Book book : Book.getObjBook()) {
                    if (book.getBookId() == bookId) {
                        System.out.println("ID: " + book.getBookId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", ISBN: " + book.getISBN());
                        break;
                    }
                }
            }
        }
    }
    
    private static void showBorrowedBooks() {
        List<Long> borrowed = inventory.getAllBorrowedBooks();
        if (borrowed.isEmpty()) {
            System.out.println("No borrowed books!");
        } else {
            System.out.println("Borrowed Books:");
            for (Long bookId : borrowed) {
                for (Book book : Book.getObjBook()) {
                    if (book.getBookId() == bookId) {
                        System.out.println("ID: " + book.getBookId() + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", ISBN: " + book.getISBN());
                        break;
                    }
                }
            }
        }
    }
}
