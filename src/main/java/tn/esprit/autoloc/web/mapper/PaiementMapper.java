package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.web.dto.PaiementDTO;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface PaiementMapper extends GenericMapper<Paiement, PaiementDTO> {

    @Override
    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementDTO toDto(Paiement entity);

    @Override
    @Mapping(target = "contrat", source = "idContrat")
    Paiement fromDto(PaiementDTO dto);
}
