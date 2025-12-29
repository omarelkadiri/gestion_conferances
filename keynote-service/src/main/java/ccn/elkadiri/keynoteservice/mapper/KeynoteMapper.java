package ccn.elkadiri.keynoteservice.mapper;


import ccn.elkadiri.keynoteservice.dto.KeynoteDTO;
import ccn.elkadiri.keynoteservice.entity.Keynote;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface KeynoteMapper {

    KeynoteDTO toDTO(Keynote keynote);

    Keynote toEntity(KeynoteDTO keynoteDTO);

    List<KeynoteDTO> toDTOList(List<Keynote> keynotes);

    void updateEntityFromDTO(KeynoteDTO keynoteDTO, @MappingTarget Keynote keynote);
}