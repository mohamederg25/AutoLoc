package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.web.dto.MaintenanceDto;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface MaintenanceMapper extends GenericMapper<Maintenance, MaintenanceDto> {

    @Override
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    MaintenanceDto toDto(Maintenance entity);

    @Override
    @Mapping(target = "vehicule", source = "idVehicule")
    Maintenance toEntity(MaintenanceDto dto);
}
