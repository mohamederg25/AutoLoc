package tn.esprit.autoloc.web.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Vehicule;

/**
 * Convertit les identifiants reçus dans les DTO en références d'entités (seul l'identifiant est renseigné).
 */
@Component
public class ReferenceMapper {

    public Agence toAgence(Long idAgence) {
        if (idAgence == null) {
            return null;
        }
        Agence agence = new Agence();
        agence.setIdAgence(idAgence);
        return agence;
    }

    public Vehicule toVehicule(Long idVehicule) {
        if (idVehicule == null) {
            return null;
        }
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(idVehicule);
        return vehicule;
    }

    public Client toClient(Long idClient) {
        if (idClient == null) {
            return null;
        }
        Client client = new Client();
        client.setIdClient(idClient);
        return client;
    }

    public Contrat toContrat(Long idContrat) {
        if (idContrat == null) {
            return null;
        }
        Contrat contrat = new Contrat();
        contrat.setIdContrat(idContrat);
        return contrat;
    }
}
