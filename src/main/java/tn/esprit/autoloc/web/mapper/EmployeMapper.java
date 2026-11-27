package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDTO;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface EmployeMapper extends GenericMapper<Employe, EmployeDTO> {

    @Override
    @Mapping(target = "idAgence", source = "agence.idAgence")
    EmployeDTO toDto(Employe entity);

    @Override
    @Mapping(target = "agence", source = "idAgence")
    Employe fromDto(EmployeDTO dto);
}
