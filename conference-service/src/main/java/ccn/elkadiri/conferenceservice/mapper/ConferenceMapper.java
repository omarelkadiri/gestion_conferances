package ccn.elkadiri.conferenceservice.mapper;

import ccn.elkadiri.conferenceservice.dto.ConferenceDTO;
import ccn.elkadiri.conferenceservice.entity.Conference;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ConferenceMapper {
    
    ConferenceDTO toDTO(Conference conference);
    
    Conference toEntity(ConferenceDTO conferenceDTO);
    
    void updateEntityFromDTO(ConferenceDTO conferenceDTO, @MappingTarget Conference conference);
}

