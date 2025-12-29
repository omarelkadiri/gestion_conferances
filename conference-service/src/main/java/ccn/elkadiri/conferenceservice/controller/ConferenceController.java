package ccn.elkadiri.conferenceservice.controller;

import ccn.elkadiri.conferenceservice.dto.ConferenceDTO;
import ccn.elkadiri.conferenceservice.service.ConferenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conferences")
@RequiredArgsConstructor
@Tag(name = "Conference", description = "API de gestion des conférences")
public class ConferenceController {
    
    private final ConferenceService conferenceService;
    
    @GetMapping
    @Operation(summary = "Récupérer toutes les conférences")
    public ResponseEntity<List<ConferenceDTO>> getAllConferences() {
        return ResponseEntity.ok(conferenceService.getAllConferences());
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une conférence par son ID")
    public ResponseEntity<ConferenceDTO> getConferenceById(@PathVariable Long id) {
        return ResponseEntity.ok(conferenceService.getConferenceById(id));
    }
    
    @PostMapping
    @Operation(summary = "Créer une nouvelle conférence")
    public ResponseEntity<ConferenceDTO> createConference(@Valid @RequestBody ConferenceDTO conferenceDTO) {
        ConferenceDTO created = conferenceService.createConference(conferenceDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une conférence")
    public ResponseEntity<ConferenceDTO> updateConference(
            @PathVariable Long id, 
            @Valid @RequestBody ConferenceDTO conferenceDTO) {
        return ResponseEntity.ok(conferenceService.updateConference(id, conferenceDTO));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une conférence")
    public ResponseEntity<Void> deleteConference(@PathVariable Long id) {
        conferenceService.deleteConference(id);
        return ResponseEntity.noContent().build();
    }
}

