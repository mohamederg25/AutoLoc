package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.HashSet;
import java.util.List;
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
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;

    @Mock
    private IVehiculeService vehiculeService;

    @Mock
    private IEmployeService employeService;

    @InjectMocks
    private AgenceServiceImpl agenceService;

    private Agence agence;

    @BeforeEach
    void setUp() {
        agence = new Agence();
        agence.setNom("Agence Ariana");
        agence.setVille("Tunis");
        agence.setAdresse("1 Rue Hedi");
        agence.setTelephone("71585874");
    }

    @Test
    void createShouldSaveValidAgence() {
        when(agenceRepository.save(agence)).thenReturn(agence);

        assertSame(agence, agenceService.create(agence));
        verify(agenceRepository).save(agence);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        agence.setIdAgence(1L);

        assertThrows(IllegalArgumentException.class, () -> agenceService.create(agence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void createShouldThrowWhenTelephoneIsEmpty() {
        agence.setTelephone("");

        assertThrows(IllegalArgumentException.class, () -> agenceService.create(agence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void checkShouldReturnFalseWhenTelephoneIsNull() {
        agence.setTelephone(null);

        assertFalse(agenceService.check(agence, true));
    }

    @Test
    void findByIdShouldReturnAgenceWhenFound() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertSame(agence, agenceService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> agenceService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllAgences() {
        when(agenceRepository.findAll()).thenReturn(List.of(agence));

        assertEquals(List.of(agence), agenceService.findAll());
    }

    @Test
    void updateShouldCopyFieldsAndSave() {
        Agence existing = new Agence();
        existing.setIdAgence(1L);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = agenceService.update(1L, agence);

        assertSame(existing, result);
        assertEquals("Agence Ariana", existing.getNom());
        assertEquals("Tunis", existing.getVille());
        assertEquals("1 Rue Hedi", existing.getAdresse());
        assertEquals("71585874", existing.getTelephone());
    }

    @Test
    void deleteByIdShouldDetachChildrenAndDelete() {
        Vehicule vehicule = new Vehicule();
        vehicule.setAgence(agence);
        agence.setVehicules(new HashSet<>(Set.of(vehicule)));
        Employe employe = new Employe();
        agence.addEmploye(employe);
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        agenceService.deleteById(1L);

        assertNull(vehicule.getAgence());
        assertNull(employe.getAgence());
        verify(agenceRepository).delete(agence);
    }

    @Test
    void hasVehiculesShouldReturnTrueWhenAgenceHasVehicules() {
        agence.setVehicules(Set.of(new Vehicule()));
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertTrue(agenceService.hasVehicules(1L));
    }

    @Test
    void hasVehiculesShouldReturnFalseWhenNoVehicules() {
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(agence));

        assertFalse(agenceService.hasVehicules(1L));
    }

    @Test
    void updateAvecEmployesShouldAddEmployesAndUpdateEffectif() {
        Agence existing = new Agence();
        existing.setIdAgence(1L);
        Employe employe1 = new Employe();
        Employe employe2 = new Employe();
        agence.setEmployes(new HashSet<>(Set.of(employe1, employe2)));
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(agenceRepository.save(existing)).thenReturn(existing);

        Agence result = agenceService.updateAvecNvEmployes(1L, agence);

        assertSame(existing, result);
        assertEquals(2, result.getEffectif());
        assertEquals(2, result.getEmployes().size());
        assertSame(existing, employe1.getAgence());
        verify(employeService).create(employe1);
        verify(employeService).create(employe2);
        verify(agenceRepository, times(2)).save(existing);
    }

    @Test
    void simulerShouldReturnTotalOfAllVehicules() {
        agence.setIdAgence(1L);
        Vehicule vehicule1 = new Vehicule();
        Vehicule vehicule2 = new Vehicule();
        agence.setVehicules(Set.of(vehicule1, vehicule2));
        when(vehiculeService.calculTarif(vehicule1, 3, VehiculeOffre.STANDARD)).thenReturn(100.0);
        when(vehiculeService.calculTarif(vehicule2, 3, VehiculeOffre.STANDARD)).thenReturn(200.0);

        String result = agenceService.simuler(agence, 3, VehiculeOffre.STANDARD);

        assertEquals("Id :1, Nom : Agence Ariana, Tel : 71585874\nTotal : 300.0\n", result);
    }
}
