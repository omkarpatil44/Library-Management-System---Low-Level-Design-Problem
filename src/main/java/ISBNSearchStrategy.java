import java.util.ArrayList;
import java.util.List;

public class ISBNSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(String criteria) {
        List<Book> result = new ArrayList<>();
        try {
            long isbn = Long.parseLong(criteria);
            for (Book book : Book.getObjBook()) {
                if (book.getISBN() == isbn) {
                    result.add(book);
                }
            }
        } catch (NumberFormatException e) {
            // Invalid ISBN format
        }
        return result;
    }
}
