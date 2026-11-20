package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IEmployeRepository;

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
class EmployeServiceImplTest {

    @Mock
    private IEmployeRepository employeRepository;

    @InjectMocks
    private EmployeServiceImpl employeService;

    private Employe employe;

    @BeforeEach
    void setUp() {
        employe = new Employe();
    }

    @Test
    void createShouldSaveEmployeWhenIdIsNull() {
        when(employeRepository.save(employe)).thenReturn(employe);

        Employe result = employeService.create(employe);

        assertSame(employe, result);
        verify(employeRepository).save(employe);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        employe.setIdEmploye(1L);

        assertThrows(IllegalArgumentException.class, () -> employeService.create(employe));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnEmployeWhenFound() {
        when(employeRepository.findById(1L)).thenReturn(Optional.of(employe));

        assertSame(employe, employeService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(employeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllEmployes() {
        when(employeRepository.findAll()).thenReturn(List.of(employe));

        List<Employe> result = employeService.findAll();

        assertEquals(1, result.size());
        assertSame(employe, result.get(0));
    }

    @Test
    void updateShouldSaveExistingEmploye() {
        Employe existing = new Employe();
        existing.setIdEmploye(1L);
        when(employeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(employeRepository.save(existing)).thenReturn(existing);

        Employe result = employeService.update(1L, employe);

        assertSame(existing, result);
        verify(employeRepository).save(existing);
    }

    @Test
    void updateShouldThrowWhenEmployeNotFound() {
        when(employeRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> employeService.update(1L, employe));
        verify(employeRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(employeRepository.existsById(1L)).thenReturn(true);

        employeService.deleteById(1L);

        verify(employeRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(employeRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> employeService.deleteById(1L));
        verify(employeRepository, never()).deleteById(any());
    }

    @Test
    void checkShouldReturnTrueForNewEmployeWithoutId() {
        assertTrue(employeService.check(employe, true));
    }
}
