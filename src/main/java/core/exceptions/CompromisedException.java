package core.exceptions;

/**
 * Serenity introduced exception to distinguish exceptions that may compromise test results
 * That is not a test failure neither this is a flaky test.
 * This is rather a state when tet outcomes are not reliable due to some states of the Application under test
 */
public class CompromisedException extends Exception {

    public CompromisedException() {
        super();
    }

    public CompromisedException(String message) {
        super(message);
    }
}
