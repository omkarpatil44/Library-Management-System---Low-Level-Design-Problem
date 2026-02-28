import java.util.ArrayList;
import java.util.List;

public class TitleSearchStrategy implements SearchStrategy {
    @Override
    public List<Book> search(String criteria) {
        List<Book> result = new ArrayList<>();
        for (Book book : Book.getObjBook()) {
            if (book.getTitle().toLowerCase().contains(criteria.toLowerCase())) {
                result.add(book);
            }
        }
        return result;
    }
}
