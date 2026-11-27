package tn.esprit.autoloc.web.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.mapper.EquipementMapperImpl;
import tn.esprit.autoloc.web.mapper.VehiculeMapperImpl;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VehiculeController.class)
@Import({VehiculeMapperImpl.class, EquipementMapperImpl.class})
class VehiculeControllerValidationTest {

    private static final String VEHICULE_VALIDE = """
            {
              "immatriculation": "TU-123",
              "marque": "Renault",
              "modele": "Clio",
              "categorie": "CITADINE",
              "tarifJournalier": 80.0,
              "statut": "DISPONIBLE"
            }
            """;

    private static final String VEHICULE_INVALIDE = """
            {
              "immatriculation": "",
              "marque": "Renault",
              "modele": "Clio",
              "categorie": "CITADINE",
              "tarifJournalier": -5,
              "statut": "DISPONIBLE"
            }
            """;

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IVehiculeService vehiculeService;

    @Test
    void createVehiculeValideRetourne201() throws Exception {
        when(vehiculeService.create(any(Vehicule.class))).thenAnswer(invocation -> invocation.getArgument(0));

        mockMvc.perform(post("/vehicules").contentType(MediaType.APPLICATION_JSON).content(VEHICULE_VALIDE))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.immatriculation").value("TU-123"));
    }

    @Test
    void createVehiculeInvalideRetourne400AvecMessages() throws Exception {
        mockMvc.perform(post("/vehicules").contentType(MediaType.APPLICATION_JSON).content(VEHICULE_INVALIDE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erreurs.immatriculation").value(containsString("L'immatriculation est obligatoire")))
                .andExpect(jsonPath("$.erreurs.tarifJournalier")
                        .value("Le tarif journalier doit être strictement positif"));

        verify(vehiculeService, never()).create(any(Vehicule.class));
    }

    @Test
    void updateVehiculeInvalideRetourne400AvecMessages() throws Exception {
        mockMvc.perform(put("/vehicules/1").contentType(MediaType.APPLICATION_JSON).content(VEHICULE_INVALIDE))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.erreurs.immatriculation").value(containsString("L'immatriculation est obligatoire")));

        verify(vehiculeService, never()).update(anyLong(), any(Vehicule.class));
    }
}
