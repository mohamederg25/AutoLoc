package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Agence accompagnée des employés à lui ajouter (PUT /agences/{id}/employes).
 */
@Getter
@Setter
@NoArgsConstructor
public class AgenceAvecEmployesDto extends AgenceDto {
    private List<@Valid EmployeDto> employes = new ArrayList<>();
}
