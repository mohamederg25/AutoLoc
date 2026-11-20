package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IContratRepository;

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
class ContratServiceImplTest {

    @Mock
    private IContratRepository contratRepository;

    @InjectMocks
    private ContratServiceImpl contratService;

    private Contrat contrat;

    @BeforeEach
    void setUp() {
        contrat = new Contrat();
    }

    @Test
    void createShouldSaveContratWhenIdIsNull() {
        when(contratRepository.save(contrat)).thenReturn(contrat);

        Contrat result = contratService.create(contrat);

        assertSame(contrat, result);
        verify(contratRepository).save(contrat);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        contrat.setIdContrat(1L);

        assertThrows(IllegalArgumentException.class, () -> contratService.create(contrat));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnContratWhenFound() {
        when(contratRepository.findById(1L)).thenReturn(Optional.of(contrat));

        assertSame(contrat, contratService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(contratRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> contratService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllContrats() {
        when(contratRepository.findAll()).thenReturn(List.of(contrat));

        List<Contrat> result = contratService.findAll();

        assertEquals(1, result.size());
        assertSame(contrat, result.get(0));
    }

    @Test
    void updateShouldSaveExistingContrat() {
        Contrat existing = new Contrat();
        existing.setIdContrat(1L);
        when(contratRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(contratRepository.save(existing)).thenReturn(existing);

        Contrat result = contratService.update(1L, contrat);

        assertSame(existing, result);
        verify(contratRepository).save(existing);
    }

    @Test
    void updateShouldThrowWhenContratNotFound() {
        when(contratRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> contratService.update(1L, contrat));
        verify(contratRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(contratRepository.existsById(1L)).thenReturn(true);

        contratService.deleteById(1L);

        verify(contratRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(contratRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> contratService.deleteById(1L));
        verify(contratRepository, never()).deleteById(any());
    }

    @Test
    void checkShouldReturnTrueForNewContratWithoutId() {
        assertTrue(contratService.check(contrat, true));
    }
}
