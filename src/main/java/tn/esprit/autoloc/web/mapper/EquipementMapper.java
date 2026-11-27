package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.web.dto.EquipementDTO;

@Mapper(componentModel = "spring")
public interface EquipementMapper extends GenericMapper<Equipement, EquipementDTO> {

    @Override
    @Mapping(target = "vehicules", ignore = true)
    Equipement fromDto(EquipementDTO dto);
}
