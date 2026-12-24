
/**
 * Exception thrown when a requested book has no available copies.
 */
public class BookUnavailableException extends Exception {

    /**
     * Creates an exception with the specified error message.
     *
     * @param message description of the book availability error
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
