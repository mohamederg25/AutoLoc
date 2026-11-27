package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.web.dto.ClientDTO;

@Mapper(componentModel = "spring")
public interface ClientMapper extends GenericMapper<Client, ClientDTO> {

    @Override
    @Mapping(target = "reservations", ignore = true)
    Client fromDto(ClientDTO dto);
}
