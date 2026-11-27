package tn.esprit.autoloc.web.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.web.dto.EmployeDto;

@Mapper(componentModel = "spring", uses = ReferenceMapper.class)
public interface EmployeMapper extends GenericMapper<Employe, EmployeDto> {

    @Override
    @Mapping(target = "idAgence", source = "agence.idAgence")
    EmployeDto toDto(Employe entity);

    @Override
    @Mapping(target = "agence", source = "idAgence")
    Employe toEntity(EmployeDto dto);
}
