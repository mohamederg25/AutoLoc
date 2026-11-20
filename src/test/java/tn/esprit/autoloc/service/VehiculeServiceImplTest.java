package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.OffreLongueDuree;
import tn.esprit.autoloc.calcul.OffreStandard;
import tn.esprit.autoloc.calcul.OffreWeekend;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VehiculeServiceImplTest {

    @Mock
    private IVehiculeRepository vehiculeRepository;

    @Mock
    private IAgenceRepository agenceRepository;

    @Mock
    private IEquipementRepository equipementRepository;

    private VehiculeServiceImpl vehiculeService;

    private Vehicule vehicule;

    @BeforeEach
    void setUp() {
        vehiculeService = new VehiculeServiceImpl(vehiculeRepository,
                Map.of("standard", new OffreStandard(),
                        "weekend", new OffreWeekend(),
                        "longueDuree", new OffreLongueDuree()),
                agenceRepository, equipementRepository);
        vehicule = new Vehicule();
        vehicule.setTarifJournalier(new BigDecimal("100"));
    }

    @Test
    void createShouldSaveVehiculeWhenIdIsNull() {
        when(vehiculeRepository.save(vehicule)).thenReturn(vehicule);

        assertSame(vehicule, vehiculeService.create(vehicule));
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        vehicule.setIdVehicule(1L);

        assertThrows(IllegalArgumentException.class, () -> vehiculeService.create(vehicule));
        verify(vehiculeRepository, never()).save(any());
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllVehicules() {
        when(vehiculeRepository.findAll()).thenReturn(List.of(vehicule));

        assertEquals(List.of(vehicule), vehiculeService.findAll());
    }

    @Test
    void updateShouldCopyFieldsAndSave() {
        Vehicule existing = new Vehicule();
        existing.setIdVehicule(1L);
        vehicule.setMarque("Toyota");
        vehicule.setModele("Yaris");
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(vehiculeRepository.save(existing)).thenReturn(existing);

        Vehicule result = vehiculeService.update(1L, vehicule);

        assertSame(existing, result);
        assertEquals("Toyota", existing.getMarque());
        assertEquals("Yaris", existing.getModele());
        assertEquals(new BigDecimal("100"), existing.getTarifJournalier());
    }

    @Test
    void deleteByIdShouldRemoveVehiculeFromAgenceAndDelete() {
        Agence agence = new Agence();
        agence.setVehicules(new HashSet<>(Set.of(vehicule)));
        vehicule.setAgence(agence);
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));

        vehiculeService.deleteById(1L);

        assertFalse(agence.getVehicules().contains(vehicule));
        verify(vehiculeRepository).delete(vehicule);
    }

    @Test
    void calculTarifStandard() {
        assertEquals(300.0, vehiculeService.calculTarif(vehicule, 3, VehiculeOffre.STANDARD));
    }

    @Test
    void calculTarifWeekend() {
        assertEquals(240.0, vehiculeService.calculTarif(vehicule, 3, VehiculeOffre.WEEKEND));
    }

    @Test
    void calculTarifLongueDureeSansRemise() {
        assertEquals(750.0, vehiculeService.calculTarif(vehicule, 10, VehiculeOffre.LONGUE_DUREE));
    }

    @Test
    void calculTarifLongueDureeAvecRemise() {
        assertEquals(2137.5, vehiculeService.calculTarif(vehicule, 30, VehiculeOffre.LONGUE_DUREE));
    }

    @Test
    void desaffecterAgenceShouldRemoveAgence() {
        vehicule.setAgence(new Agence());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));

        vehiculeService.desaffecterAgence(1L);

        assertNull(vehicule.getAgence());
    }

    @Test
    void affecterAgenceShouldSetAgence() {
        Agence agence = new Agence();
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(agenceRepository.findById(2L)).thenReturn(Optional.of(agence));

        vehiculeService.affecterAgence(1L, 2L);

        assertSame(agence, vehicule.getAgence());
    }

    @Test
    void affecterAgenceShouldThrowWhenAgenceNotFound() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(agenceRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.affecterAgence(1L, 2L));
    }

    @Test
    void affecterEquipementShouldAddEquipement() {
        Equipement equipement = new Equipement();
        vehicule.setEquipements(new HashSet<>());
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(3L)).thenReturn(Optional.of(equipement));

        vehiculeService.affecterEquipement(1L, 3L);

        assertTrue(vehicule.getEquipements().contains(equipement));
    }

    @Test
    void affecterEquipementShouldThrowWhenEquipementNotFound() {
        when(vehiculeRepository.findById(1L)).thenReturn(Optional.of(vehicule));
        when(equipementRepository.findById(3L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> vehiculeService.affecterEquipement(1L, 3L));
    }
}
