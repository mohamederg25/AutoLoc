package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDto;

@Mapper(componentModel = "spring")
public interface EquipementMapper extends GenericMapper<Equipement, EquipementDto> {

    @Override
    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementDto dto);
}
