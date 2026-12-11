package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceVehiculeCountDTO;

import java.util.List;

public interface IAgenceService extends IGenericService<Agence, Long> {

    boolean hasVehicules(Long id);

    List<AgenceVehiculeCountDTO> findAgencesAvecNombreVehicules();
}
