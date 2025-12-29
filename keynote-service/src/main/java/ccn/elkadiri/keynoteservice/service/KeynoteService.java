package ccn.elkadiri.keynoteservice.service;

import ccn.elkadiri.keynoteservice.dto.KeynoteDTO;
import ccn.elkadiri.keynoteservice.entity.Keynote;
import ccn.elkadiri.keynoteservice.exception.KeynoteNotFoundException;
import ccn.elkadiri.keynoteservice.exception.DuplicateEmailException;
import ccn.elkadiri.keynoteservice.mapper.KeynoteMapper;
import ccn.elkadiri.keynoteservice.repository.KeynoteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class KeynoteService {

    private final KeynoteRepository keynoteRepository;
    private final KeynoteMapper keynoteMapper;

    public List<KeynoteDTO> getAllKeynotes() {
        log.info("Récupération de tous les keynotes");
        return keynoteMapper.toDTOList(keynoteRepository.findAll());
    }

    public KeynoteDTO getKeynoteById(Long id) {
        log.info("Récupération du keynote avec l'id: {}", id);
        Keynote keynote = keynoteRepository.findById(id)
                .orElseThrow(() -> new KeynoteNotFoundException("Keynote non trouvé avec l'id: " + id));
        return keynoteMapper.toDTO(keynote);
    }

    public KeynoteDTO createKeynote(KeynoteDTO keynoteDTO) {
        log.info("Création d'un nouveau keynote: {}", keynoteDTO.getEmail());

        if (keynoteRepository.existsByEmail(keynoteDTO.getEmail())) {
            throw new DuplicateEmailException("Un keynote avec cet email existe déjà");
        }

        Keynote keynote = keynoteMapper.toEntity(keynoteDTO);
        Keynote savedKeynote = keynoteRepository.save(keynote);
        return keynoteMapper.toDTO(savedKeynote);
    }

    public KeynoteDTO updateKeynote(Long id, KeynoteDTO keynoteDTO) {
        log.info("Mise à jour du keynote avec l'id: {}", id);

        Keynote keynote = keynoteRepository.findById(id)
                .orElseThrow(() -> new KeynoteNotFoundException("Keynote non trouvé avec l'id: " + id));

        if (!keynote.getEmail().equals(keynoteDTO.getEmail()) &&
                keynoteRepository.existsByEmail(keynoteDTO.getEmail())) {
            throw new DuplicateEmailException("Un keynote avec cet email existe déjà");
        }

        keynoteMapper.updateEntityFromDTO(keynoteDTO, keynote);
        Keynote updatedKeynote = keynoteRepository.save(keynote);
        return keynoteMapper.toDTO(updatedKeynote);
    }

    public void deleteKeynote(Long id) {
        log.info("Suppression du keynote avec l'id: {}", id);

        if (!keynoteRepository.existsById(id)) {
            throw new KeynoteNotFoundException("Keynote non trouvé avec l'id: " + id);
        }

        keynoteRepository.deleteById(id);
    }
}