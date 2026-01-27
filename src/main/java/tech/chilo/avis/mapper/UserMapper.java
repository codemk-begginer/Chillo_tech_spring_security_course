package tech.chilo.avis.mapper;

import org.mapstruct.Mapper;
import tech.chilo.avis.dto.USerRegistrationDto;
import tech.chilo.avis.entite.Utilisateur;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Utilisateur toEntity(USerRegistrationDto dto);
    USerRegistrationDto toDto(Utilisateur utilisateur);
}
