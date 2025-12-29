package ccn.elkadiri.keynoteservice.controller;

import ccn.elkadiri.keynoteservice.dto.KeynoteDTO;
import ccn.elkadiri.keynoteservice.service.KeynoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keynotes")
@RequiredArgsConstructor
@Tag(name = "Keynote", description = "API de gestion des keynotes")
public class KeynoteController {

    private final KeynoteService keynoteService;

    @GetMapping
    @Operation(summary = "Récupérer tous les keynotes")
    public ResponseEntity<List<KeynoteDTO>> getAllKeynotes() {
        return ResponseEntity.ok(keynoteService.getAllKeynotes());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un keynote par son ID")
    public ResponseEntity<KeynoteDTO> getKeynoteById(@PathVariable Long id) {
        return ResponseEntity.ok(keynoteService.getKeynoteById(id));
    }

    @PostMapping
    @Operation(summary = "Créer un nouveau keynote")
    public ResponseEntity<KeynoteDTO> createKeynote(@Valid @RequestBody KeynoteDTO keynoteDTO) {
        KeynoteDTO created = keynoteService.createKeynote(keynoteDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un keynote")
    public ResponseEntity<KeynoteDTO> updateKeynote(
            @PathVariable Long id,
            @Valid @RequestBody KeynoteDTO keynoteDTO) {
        return ResponseEntity.ok(keynoteService.updateKeynote(id, keynoteDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un keynote")
    public ResponseEntity<Void> deleteKeynote(@PathVariable Long id) {
        keynoteService.deleteKeynote(id);
        return ResponseEntity.noContent().build();
    }
}
