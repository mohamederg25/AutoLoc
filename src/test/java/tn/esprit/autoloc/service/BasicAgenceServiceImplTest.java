package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BasicAgenceServiceImplTest {

    @Mock
    private IAgenceRepository agenceRepository;

    @InjectMocks
    private BasicAgenceServiceImpl agenceService;

    private Agence agence;

    @BeforeEach
    void setUp() {
        agence = new Agence();
        agence.setNom("Agence Ariana");
        agence.setTelephone("71585874");
    }

    @Test
    void createShouldSaveValidAgence() {
        when(agenceRepository.save(agence)).thenReturn(agence);

        assertSame(agence, agenceService.create(agence));
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        agence.setIdAgence(1L);

        assertThrows(IllegalArgumentException.class, () -> agenceService.create(agence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void createShouldThrowWhenTelephoneIsEmpty() {
        agence.setTelephone(null);

        assertThrows(IllegalArgumentException.class, () -> agenceService.create(agence));
        verify(agenceRepository, never()).save(any());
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
        assertEquals("71585874", existing.getTelephone());
    }

    @Test
    void updateShouldThrowWhenDataInvalid() {
        agence.setTelephone("");
        when(agenceRepository.findById(1L)).thenReturn(Optional.of(new Agence()));

        assertThrows(IllegalArgumentException.class, () -> agenceService.update(1L, agence));
        verify(agenceRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(agenceRepository.existsById(1L)).thenReturn(true);

        agenceService.deleteById(1L);

        verify(agenceRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(agenceRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> agenceService.deleteById(1L));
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
}
