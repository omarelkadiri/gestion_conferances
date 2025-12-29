package ccn.elkadiri.keynoteservice.exception;

public class KeynoteNotFoundException extends RuntimeException {
    public KeynoteNotFoundException(String message) {
        super(message);
    }
}