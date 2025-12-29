package ccn.elkadiri.conferenceservice.client;


import ccn.elkadiri.conferenceservice.dto.KeynoteDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "keynote-service")
public interface KeynoteClient {

    @GetMapping("/api/keynotes/{id}")
    @CircuitBreaker(name = "keynoteService", fallbackMethod = "getDefaultKeynote")
    KeynoteDTO getKeynoteById(@PathVariable("id") Long id);

    default KeynoteDTO getDefaultKeynote(Long id, Exception e) {
        return KeynoteDTO.builder()
                .id(id)
                .nom("Indisponible")
                .prenom("Indisponible")
                .email("unavailable@conference.com")
                .fonction("N/A")
                .build();
    }
}
