package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceAvecEmployesDTO;
import tn.esprit.autoloc.web.dto.AgenceDTO;

import java.util.List;

@Mapper(componentModel = "spring", uses = EmployeMapper.class)
public interface AgenceMapper extends GenericMapper<Agence, AgenceDTO> {

    @Override
    AgenceDTO toDto(Agence entity);

    @Override
    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "effectif", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    @Mapping(target = "employes", ignore = true)
    Agence fromDto(AgenceDTO dto);

    @Override
    List<AgenceDTO> toDtoList(List<Agence> agences);

    @Override
    List<Agence> fromDtoList(List<AgenceDTO> agenceDtos);

    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "effectif", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Agence fromDto(AgenceAvecEmployesDTO dto);
}
