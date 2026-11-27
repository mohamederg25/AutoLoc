package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceAvecEmployesDto;
import tn.esprit.autoloc.web.dto.AgenceDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = EmployeMapper.class)
public interface AgenceMapper extends GenericMapper<Agence, AgenceDto> {

    @Override
    AgenceDto toDto(Agence entity);

    @Override
    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "effectif", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence toEntity(AgenceDto dto);

    @Override
    List<AgenceDto> toDtoList(List<Agence> agences);

    @Override
    List<Agence> toEntityList(List<AgenceDto> agenceDtos);

    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "effectif", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Agence avecEmployesToEntity(AgenceAvecEmployesDto dto);
}
