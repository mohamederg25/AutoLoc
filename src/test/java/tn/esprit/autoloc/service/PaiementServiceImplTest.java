package tn.esprit.autoloc.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IPaiementRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaiementServiceImplTest {

    @Mock
    private IPaiementRepository paiementRepository;

    @InjectMocks
    private PaiementServiceImpl paiementService;

    @Test
    void findByIdShouldReturnPaiementWhenFound() {
        Paiement paiement = new Paiement();
        when(paiementRepository.findById(1L)).thenReturn(Optional.of(paiement));

        assertSame(paiement, paiementService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(paiementRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> paiementService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllPaiements() {
        Paiement paiement = new Paiement();
        when(paiementRepository.findAll()).thenReturn(List.of(paiement));

        assertEquals(List.of(paiement), paiementService.findAll());
    }
}
