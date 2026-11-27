package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.AgenceDto;

import java.util.List;

@Mapper(componentModel = "spring", uses = {VehiculeMapper.class, EmployeMapper.class})
public interface AgenceMapper extends GenericMapper<Agence, AgenceDto> {

    @Override
    @Mapping(target = "employes", ignore = true)
    AgenceDto toDto(Agence entity);

    @Override
    @Mapping(target = "vehicules", ignore = true)
    Agence toEntity(AgenceDto dto);

    @Override
    List<AgenceDto> toDtoList(List<Agence> agences);

    @Override
    List<Agence> toEntityList(List<AgenceDto> agenceDtos);
}
