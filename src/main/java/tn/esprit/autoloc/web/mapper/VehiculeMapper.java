package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

@Mapper(componentModel = "spring", uses = EquipementMapper.class)
public interface VehiculeMapper extends GenericMapper<Vehicule, VehiculeDTO> {

    @Override
    @Mapping(target = "idAgence", source = "agence.idAgence")
    VehiculeDTO toDto(Vehicule entity);

    @Override
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule fromDto(VehiculeDTO dto);
}
