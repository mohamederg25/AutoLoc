package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.web.dto.ReservationDto;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface ReservationMapper extends GenericMapper<Reservation, ReservationDto> {

    @Override
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    @Mapping(target = "idClient", source = "client.idClient")
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    ReservationDto toDto(Reservation entity);

    @Override
    @Mapping(target = "vehicule", source = "idVehicule")
    @Mapping(target = "client", source = "idClient")
    @Mapping(target = "contrat", source = "idContrat")
    Reservation toEntity(ReservationDto dto);
}
