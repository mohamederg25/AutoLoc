package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDto;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface PaiementMapper extends GenericMapper<Paiement, PaiementDto> {

    @Override
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementDto toDto(Paiement entity);

    @Override
    @Mapping(target = "contrat", source = "idContrat")
    Paiement toEntity(PaiementDto dto);
}
