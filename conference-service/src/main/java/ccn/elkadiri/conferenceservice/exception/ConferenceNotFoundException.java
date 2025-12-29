package ccn.elkadiri.conferenceservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception levée lorsque une conférence n'est pas trouvée en base de données.
 */
@ResponseStatus(HttpStatus.NOT_FOUND) // Retourne automatiquement 404 Not Found
public class ConferenceNotFoundException extends RuntimeException {

    public ConferenceNotFoundException() {
        super("Conférence non trouvée");
    }

    public ConferenceNotFoundException(String message) {
        super(message);
    }

    public ConferenceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ConferenceNotFoundException(Throwable cause) {
        super(cause);
    }
}