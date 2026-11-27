package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.VehiculeDto;

@Mapper(componentModel = "spring", uses = EquipementMapper.class)
public interface VehiculeMapper extends GenericMapper<Vehicule, VehiculeDto> {

    @Override
    @Mapping(target = "idAgence", source = "agence.idAgence")
    VehiculeDto toDto(Vehicule entity);

    @Override
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeDto dto);
}
