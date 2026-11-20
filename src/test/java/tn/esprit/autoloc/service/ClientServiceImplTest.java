package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IClientRepository;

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
class ClientServiceImplTest {

    @Mock
    private IClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    private Client client;

    @BeforeEach
    void setUp() {
        client = new Client();
    }

    @Test
    void createShouldSaveClientWhenIdIsNull() {
        when(clientRepository.save(client)).thenReturn(client);

        Client result = clientService.create(client);

        assertSame(client, result);
        verify(clientRepository).save(client);
    }

    @Test
    void createShouldThrowWhenIdIsNotNull() {
        client.setIdClient(1L);

        assertThrows(IllegalArgumentException.class, () -> clientService.create(client));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void findByIdShouldReturnClientWhenFound() {
        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        assertSame(client, clientService.findById(1L));
    }

    @Test
    void findByIdShouldThrowWhenNotFound() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.findById(1L));
    }

    @Test
    void findAllShouldReturnAllClients() {
        when(clientRepository.findAll()).thenReturn(List.of(client));

        List<Client> result = clientService.findAll();

        assertEquals(1, result.size());
        assertSame(client, result.get(0));
    }

    @Test
    void updateShouldSaveExistingClient() {
        Client existing = new Client();
        existing.setIdClient(1L);
        when(clientRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(clientRepository.save(existing)).thenReturn(existing);

        Client result = clientService.update(1L, client);

        assertSame(existing, result);
        verify(clientRepository).save(existing);
    }

    @Test
    void updateShouldThrowWhenClientNotFound() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.update(1L, client));
        verify(clientRepository, never()).save(any());
    }

    @Test
    void deleteByIdShouldDeleteWhenExists() {
        when(clientRepository.existsById(1L)).thenReturn(true);

        clientService.deleteById(1L);

        verify(clientRepository).deleteById(1L);
    }

    @Test
    void deleteByIdShouldThrowWhenNotFound() {
        when(clientRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> clientService.deleteById(1L));
        verify(clientRepository, never()).deleteById(any());
    }

    @Test
    void checkShouldReturnTrueForNewClientWithoutId() {
        assertTrue(clientService.check(client, true));
    }
}
