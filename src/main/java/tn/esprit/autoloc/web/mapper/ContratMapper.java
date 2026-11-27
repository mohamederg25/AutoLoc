package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.web.dto.ContratDto;

@Mapper(componentModel = "spring", uses = PaiementMapper.class)
public interface ContratMapper extends GenericMapper<Contrat, ContratDto> {

    @Override
    @Mapping(target = "paiements", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    Contrat toEntity(ContratDto dto);
}
