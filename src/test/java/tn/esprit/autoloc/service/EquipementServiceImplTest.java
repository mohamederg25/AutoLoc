package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEquipementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipementServiceImplTest {

    @Mock
    private IEquipementRepository equipementRepository;

    @InjectMocks
    private EquipementServiceImpl equipementService;

    private Equipement equipement;

    @BeforeEach
    void setUp() {
        equipement = new Equipement();
    }

    @Test
    void createShouldSaveEquipementWhenIdIsNull() {
        when(equipementRepository.save(equipement)).thenReturn(equipement);

        Equipement result = equipementService.create(equipement);

        assertSame(equipement, result);
        verify(equipementRepository).save(equipement);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        equipement.setIdEquipement(1L);

        assertThrows(IllegalArgumentException.class, () -> equipementService.create(equipement));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnEquipementWhenFound() {
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(equipement));

        assertSame(equipement, equipementService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(equipementRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> equipementService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllEquipements() {
        when(equipementRepository.findAll()).thenReturn(List.of(equipement));

        List<Equipement> result = equipementService.findAll();

        assertEquals(1, result.size());
        assertSame(equipement, result.get(0));
    }

    @Test
    void updateShouldSaveExistingEquipement() {
        Equipement existing = new Equipement();
        existing.setIdEquipement(1L);
        when(equipementRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(equipementRepository.save(existing)).thenReturn(existing);

        Equipement result = equipementService.update(1L, equipement);

        assertSame(existing, result);
        verify(equipementRepository).save(existing);
    }

    @Test
    void updateShouldThrowWhenEquipementNotFound() {
        when(equipementRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> equipementService.update(1L, equipement));
        verify(equipementRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(equipementRepository.existsById(1L)).thenReturn(true);

        equipementService.deleteById(1L);

        verify(equipementRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(equipementRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> equipementService.deleteById(1L));
        verify(equipementRepository, never()).deleteById(any());
    }

    @Test
    void checkShouldReturnTrueForNewEquipementWithoutId() {
        assertTrue(equipementService.check(equipement, true));
    }
}
