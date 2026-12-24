import java.util.HashMap;
import java.util.Map;
/**
 * Provides services for adding, issuing, and returning books
 * in a library catalogue.
 */
public class LibraryService {
    private final Map<String, Integer> catalogue = new HashMap<>();
    /**
     * Adds the specified number of copies to the catalogue.
     *
     * @param title the title of the book
     * @param copies the number of copies to add
     * @return the updated total number of copies
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }
    /**
     * Issues one copy of the specified book.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining
     * @throws BookUnavailableException if the book has no available copies
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException(
                "'" + title + "' has no copies available."
            );
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }
    /**
     * Adds one copy of the specified book back to the catalogue.
     *
     * @param title the title of the book to return
     * @return the updated total number of copies
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
