
package quickkart.exception;

public class ValidationException extends Exception {

    // Constructor to pass the validation error message to the parent Exception class
    public ValidationException(String message) {
        super(message);
    }
}
