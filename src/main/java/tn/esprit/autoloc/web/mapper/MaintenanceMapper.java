package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface MaintenanceMapper extends GenericMapper<Maintenance, MaintenanceDTO> {

    @Override
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    MaintenanceDTO toDto(Maintenance entity);

    @Override
    @Mapping(target = "vehicule", source = "idVehicule")
    Maintenance fromDto(MaintenanceDTO dto);
}
