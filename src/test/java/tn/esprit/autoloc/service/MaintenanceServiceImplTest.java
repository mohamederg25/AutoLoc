package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IMaintenanceRepository;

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
class MaintenanceServiceImplTest {

    @Mock
    private IMaintenanceRepository maintenanceRepository;

    @InjectMocks
    private MaintenanceServiceImpl maintenanceService;

    private Maintenance maintenance;

    @BeforeEach
    void setUp() {
        maintenance = new Maintenance();
    }

    @Test
    void createShouldSaveMaintenanceWhenIdIsNull() {
        when(maintenanceRepository.save(maintenance)).thenReturn(maintenance);

        Maintenance result = maintenanceService.create(maintenance);

        assertSame(maintenance, result);
        verify(maintenanceRepository).save(maintenance);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        maintenance.setIdMaintenance(1L);

        assertThrows(IllegalArgumentException.class, () -> maintenanceService.create(maintenance));
        verify(maintenanceRepository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnMaintenanceWhenFound() {
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.of(maintenance));

        assertSame(maintenance, maintenanceService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> maintenanceService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllMaintenances() {
        when(maintenanceRepository.findAll()).thenReturn(List.of(maintenance));

        List<Maintenance> result = maintenanceService.findAll();

        assertEquals(1, result.size());
        assertSame(maintenance, result.get(0));
    }

    @Test
    void updateShouldSaveExistingMaintenance() {
        Maintenance existing = new Maintenance();
        existing.setIdMaintenance(1L);
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(maintenanceRepository.save(existing)).thenReturn(existing);

        Maintenance result = maintenanceService.update(1L, maintenance);

        assertSame(existing, result);
        verify(maintenanceRepository).save(existing);
    }

    @Test
    void updateShouldThrowWhenMaintenanceNotFound() {
        when(maintenanceRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> maintenanceService.update(1L, maintenance));
        verify(maintenanceRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(maintenanceRepository.existsById(1L)).thenReturn(true);

        maintenanceService.deleteById(1L);

        verify(maintenanceRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(maintenanceRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> maintenanceService.deleteById(1L));
        verify(maintenanceRepository, never()).deleteById(any());
    }

    @Test
    void checkShouldReturnTrueForNewMaintenanceWithoutId() {
        assertTrue(maintenanceService.check(maintenance, true));
    }
}
