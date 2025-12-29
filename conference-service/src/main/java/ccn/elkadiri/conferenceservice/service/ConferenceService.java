package ccn.elkadiri.conferenceservice.service;


import ccn.elkadiri.conferenceservice.client.KeynoteClient;
import ccn.elkadiri.conferenceservice.dto.ConferenceDTO;
import ccn.elkadiri.conferenceservice.dto.KeynoteDTO;
import ccn.elkadiri.conferenceservice.entity.Conference;
import ccn.elkadiri.conferenceservice.exception.ConferenceNotFoundException;
import ccn.elkadiri.conferenceservice.mapper.ConferenceMapper;
import ccn.elkadiri.conferenceservice.repository.ConferenceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ConferenceService {

    private final ConferenceRepository conferenceRepository;
    private final ConferenceMapper conferenceMapper;
    private final KeynoteClient keynoteClient;

    public List<ConferenceDTO> getAllConferences() {
        log.info("Récupération de toutes les conférences");
        List<Conference> conferences = conferenceRepository.findAll();
        return conferences.stream()
                .map(this::enrichWithKeynoteData)
                .collect(Collectors.toList());
    }

    public ConferenceDTO getConferenceById(Long id) {
        log.info("Récupération de la conférence avec l'id: {}", id);
        Conference conference = conferenceRepository.findById(id)
                .orElseThrow(() -> new ConferenceNotFoundException("Conférence non trouvée avec l'id: " + id));
        return enrichWithKeynoteData(conference);
    }

    public ConferenceDTO createConference(ConferenceDTO conferenceDTO) {
        log.info("Création d'une nouvelle conférence: {}", conferenceDTO.getTitre());

        // Vérifier que le keynote existe
        keynoteClient.getKeynoteById(conferenceDTO.getKeynoteId());

        Conference conference = conferenceMapper.toEntity(conferenceDTO);
        conference.setScore(0.0);
        Conference savedConference = conferenceRepository.save(conference);
        return enrichWithKeynoteData(savedConference);
    }

    public ConferenceDTO updateConference(Long id, ConferenceDTO conferenceDTO) {
        log.info("Mise à jour de la conférence avec l'id: {}", id);

        Conference conference = conferenceRepository.findById(id)
                .orElseThrow(() -> new ConferenceNotFoundException("Conférence non trouvée avec l'id: " + id));

        // Vérifier que le nouveau keynote existe
        keynoteClient.getKeynoteById(conferenceDTO.getKeynoteId());

        conferenceMapper.updateEntityFromDTO(conferenceDTO, conference);
        Conference updatedConference = conferenceRepository.save(conference);
        return enrichWithKeynoteData(updatedConference);
    }

    public void deleteConference(Long id) {
        log.info("Suppression de la conférence avec l'id: {}", id);

        if (!conferenceRepository.existsById(id)) {
            throw new ConferenceNotFoundException("Conférence non trouvée avec l'id: " + id);
        }

        conferenceRepository.deleteById(id);
    }

    private ConferenceDTO enrichWithKeynoteData(Conference conference) {
        ConferenceDTO dto = conferenceMapper.toDTO(conference);
        try {
            KeynoteDTO keynote = keynoteClient.getKeynoteById(conference.getKeynoteId());
            dto.setKeynote(keynote);
        } catch (Exception e) {
            log.error("Erreur lors de la récupération du keynote: {}", e.getMessage());
        }
        return dto;
    }
}