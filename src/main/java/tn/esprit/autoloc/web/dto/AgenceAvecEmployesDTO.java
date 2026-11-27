package tn.esprit.autoloc.web.dto;

import jakarta.validation.Valid;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Agence accompagnée des employés à lui ajouter (PUT /agences/updateAvecNvEmployes/{id}).
 */
@Getter
@Setter
@NoArgsConstructor
public class AgenceAvecEmployesDTO extends AgenceDTO {
    private List<@Valid EmployeDTO> employes = new ArrayList<>();
}
