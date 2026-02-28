# Design Patterns in Library Management System

## 1. OBSERVER PATTERN - Event Notification System

### Purpose
Notify multiple observers (Email, SMS, etc.) when library events occur (checkout, return, overdue).

### Components
- **Subject**: BookLendingProcess
- **Observer Interface**: LibraryObserver
- **Concrete Observers**: EmailNotifier, SMSNotifier

### Benefits
- Loose coupling between event source and notification handlers
- Easy to add new notification types (Push notifications, Slack, etc.)
- Single Responsibility - each notifier handles one channel

### Usage in Main.java
```java
// In Main class, add this to initialize observers
private static void initializeObservers() {
    lendingProcess.addObserver(new EmailNotifier());
    lendingProcess.addObserver(new SMSNotifier());
}

// Call in main() method before the menu loop
initializeObservers();
```

### Real-world Benefits
- Patrons get notified via email/SMS when they checkout/return books
- Library staff can add new notification channels without modifying core logic
- Can easily disable/enable specific notification types

---

## 2. FACTORY PATTERN - Book Type Creation

### Purpose
Create different types of books (Physical, EBook, AudioBook) with specific properties.

### Components
- **Factory**: BookFactory
- **Base Product**: Book
- **Concrete Products**: PhysicalBook, EBook, AudioBook

### Benefits
- Centralized object creation logic
- Easy to add new book types
- Encapsulates book creation complexity

### Usage in Main.java
```java
// Replace in addBook() method:
// OLD: Book book = new Book(title, author, isbn, publicationYear);

// NEW:
System.out.print("Enter Book Type (PHYSICAL/EBOOK/AUDIOBOOK): ");
String bookType = scanner.nextLine();
Book book = BookFactory.createBook(bookType, title, author, isbn, publicationYear);

// For PhysicalBook, can set shelf location
if (book instanceof PhysicalBook) {
    System.out.print("Enter Shelf Location: ");
    String location = scanner.nextLine();
    ((PhysicalBook) book).setShelfLocation(location);
}

// For EBook, can set download link
if (book instanceof EBook) {
    System.out.print("Enter Download Link: ");
    String link = scanner.nextLine();
    ((EBook) book).setDownloadLink(link);
}

// For AudioBook, can set narrator
if (book instanceof AudioBook) {
    System.out.print("Enter Narrator: ");
    String narrator = scanner.nextLine();
    ((AudioBook) book).setNarrator(narrator);
}
```

### Real-world Benefits
- Support different book formats with specific attributes
- Physical books have shelf locations
- EBooks have download links and file sizes
- AudioBooks have narrators and durations

---

## 3. STRATEGY PATTERN - Flexible Search

### Purpose
Implement different search algorithms that can be switched at runtime.

### Components
- **Strategy Interface**: SearchStrategy
- **Concrete Strategies**: TitleSearchStrategy, AuthorSearchStrategy, ISBNSearchStrategy
- **Context**: BookSearchContext

### Benefits
- Easy to add new search criteria (by year, by category, by rating)
- Search logic is separated from UI
- Can combine multiple strategies

### Usage in Main.java
```java
// Add new method in Main class
private static void advancedSearch() {
    System.out.println("\n--- Advanced Search ---");
    System.out.println("1. Search by Title");
    System.out.println("2. Search by Author");
    System.out.println("3. Search by ISBN");
    System.out.print("Choose search type: ");
    
    int choice = scanner.nextInt();
    scanner.nextLine();
    
    System.out.print("Enter search criteria: ");
    String criteria = scanner.nextLine();
    
    BookSearchContext searchContext = new BookSearchContext();
    
    switch (choice) {
        case 1:
            searchContext.setStrategy(new TitleSearchStrategy());
            break;
        case 2:
            searchContext.setStrategy(new AuthorSearchStrategy());
            break;
        case 3:
            searchContext.setStrategy(new ISBNSearchStrategy());
            break;
        default:
            System.out.println("Invalid choice!");
            return;
    }
    
    List<Book> results = searchContext.executeSearch(criteria);
    
    if (results.isEmpty()) {
        System.out.println("No books found!");
    } else {
        System.out.println("Found " + results.size() + " book(s):");
        for (Book book : results) {
            System.out.println("ID: " + book.getBookId() + 
                ", Title: " + book.getTitle() + 
                ", Author: " + book.getAuthor());
        }
    }
}

// Add option 'g' in bookManagement() menu
case "g":
    advancedSearch();
    break;
```

### Real-world Benefits
- Flexible search without modifying existing code
- Can easily add new search types (by publication year, by rating, by genre)
- Search strategies can be reused across different parts of the application

---

## How to Test All Patterns

Run `DesignPatternsDemo.java` to see all three patterns in action:

```bash
javac DesignPatternsDemo.java
java DesignPatternsDemo
```

This will demonstrate:
1. Observer notifications when books are checked out/returned
2. Factory creating different book types
3. Strategy pattern performing different searches

---

## Future Enhancements

### Observer Pattern
- Add LogFileNotifier to write events to file
- Add OverdueNotifier to check and notify overdue books
- Add WebhookNotifier for third-party integrations

### Factory Pattern
- Add MagazineFactory, JournalFactory
- Add validation logic in factory
- Add caching for frequently created book types

### Strategy Pattern
- Add YearRangeSearchStrategy
- Add CategorySearchStrategy
- Add CombinedSearchStrategy (search by multiple criteria)
- Add SortingStrategy (sort results by title, author, year)

---

## Design Pattern Benefits Summary

| Pattern | Problem Solved | Flexibility Gained |
|---------|---------------|-------------------|
| Observer | Hard-coded notifications | Add new notification channels easily |
| Factory | Complex object creation | Add new book types without changing client code |
| Strategy | Fixed search algorithms | Switch search algorithms at runtime |

All three patterns follow SOLID principles and make the system more maintainable and extensible.
