package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IReservationRepository;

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
class ReservationServiceImplTest {

    @Mock
    private IReservationRepository reservationRepository;

    @InjectMocks
    private ReservationServiceImpl reservationService;

    private Reservation reservation;

    @BeforeEach
    void setUp() {
        reservation = new Reservation();
    }

    @Test
    void createShouldSaveReservationWhenIdIsNull() {
        when(reservationRepository.save(reservation)).thenReturn(reservation);

        Reservation result = reservationService.create(reservation);

        assertSame(reservation, result);
        verify(reservationRepository).save(reservation);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        reservation.setIdReservation(1L);

        assertThrows(IllegalArgumentException.class, () -> reservationService.create(reservation));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnReservationWhenFound() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(reservation));

        assertSame(reservation, reservationService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> reservationService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllReservations() {
        when(reservationRepository.findAll()).thenReturn(List.of(reservation));

        List<Reservation> result = reservationService.findAll();

        assertEquals(1, result.size());
        assertSame(reservation, result.get(0));
    }

    @Test
    void updateShouldSaveExistingReservation() {
        Reservation existing = new Reservation();
        existing.setIdReservation(1L);
        when(reservationRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(reservationRepository.save(existing)).thenReturn(existing);

        Reservation result = reservationService.update(1L, reservation);

        assertSame(existing, result);
        verify(reservationRepository).save(existing);
    }

    @Test
    void updateShouldThrowWhenReservationNotFound() {
        when(reservationRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> reservationService.update(1L, reservation));
        verify(reservationRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(reservationRepository.existsById(1L)).thenReturn(true);

        reservationService.deleteById(1L);

        verify(reservationRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(reservationRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> reservationService.deleteById(1L));
        verify(reservationRepository, never()).deleteById(any());
    }

    @Test
    void checkShouldReturnTrueForNewReservationWithoutId() {
        assertTrue(reservationService.check(reservation, true));
    }
}
