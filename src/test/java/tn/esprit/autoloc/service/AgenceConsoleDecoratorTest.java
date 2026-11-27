package tn.esprit.autoloc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.autoloc.calcul.VehiculeOffre;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.io.IRapport;
import tn.esprit.autoloc.io.RapportFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AgenceConsoleDecoratorTest {

    @Mock
    private IAgenceService agenceService;

    @Mock
    private RapportFactory rapportFactory;

    @Mock
    private IRapport rapport;

    private AgenceConsoleDecorator decorator;

    private Agence agence;

    @BeforeEach
    void setUp() {
        decorator = new AgenceConsoleDecorator(agenceService, rapportFactory);
        agence = new Agence();
    }

    @Test
    void simulerShouldGenerateConsoleRapport() {
        String simulation = "Id :1, Nom : Ariana, Tel : 71585874\nTotal : 300.0\n";
        when(agenceService.simuler(agence, 3, VehiculeOffre.STANDARD)).thenReturn(simulation);
        when(rapportFactory.getRapport("CONSOLE")).thenReturn(rapport);
        when(rapport.generer(simulation)).thenReturn("Total : 300.0");

        String result = decorator.simuler(agence, 3, VehiculeOffre.STANDARD);

        assertEquals("Total : 300.0", result);
        verify(rapport).generer(simulation);
    }

    @Test
    void createShouldDelegateToService() {
        when(agenceService.create(agence)).thenReturn(agence);

        assertSame(agence, decorator.create(agence));
    }

    @Test
    void findByIdShouldDelegateToService() {
        when(agenceService.findById(1L)).thenReturn(agence);

        assertSame(agence, decorator.findById(1L));
    }

    @Test
    void findAllShouldDelegateToService() {
        when(agenceService.findAll()).thenReturn(List.of(agence));

        assertEquals(List.of(agence), decorator.findAll());
    }

    @Test
    void updateShouldDelegateToService() {
        when(agenceService.update(1L, agence)).thenReturn(agence);

        assertSame(agence, decorator.update(1L, agence));
    }

    @Test
    void deleteByIdShouldDelegateToService() {
        decorator.deleteById(1L);

        verify(agenceService).deleteById(1L);
    }

    @Test
    void checkShouldDelegateToService() {
        when(agenceService.check(agence, true)).thenReturn(true);

        assertTrue(decorator.check(agence, true));
    }

    @Test
    void hasVehiculesShouldDelegateToService() {
        when(agenceService.hasVehicules(1L)).thenReturn(true);

        assertTrue(decorator.hasVehicules(1L));
    }

    @Test
    void updateAvecEmployesShouldDelegateToService() {
        when(agenceService.updateAvecNvEmployes(1L, agence)).thenReturn(agence);

        assertSame(agence, decorator.updateAvecNvEmployes(1L, agence));
    }
}
