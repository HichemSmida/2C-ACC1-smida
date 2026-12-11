package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntreprise_shouldSaveAndReturnEntreprise() {
        Entreprise e = Entreprise.builder().nom("Esprit").adresse("Tunis").build();
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise result = entrepriseService.addEntreprise(e);

        assertEquals("Esprit", result.getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntreprise_shouldSaveAndReturnEntreprise() {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").adresse("Ariana").build();
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise result = entrepriseService.updateEntreprise(e);

        assertEquals("Ariana", result.getAdresse());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void deleteEntreprise_shouldCallDeleteById() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository, times(1)).deleteById(1L);
    }

    @Test
    void getEntrepriseById_shouldReturnEntrepriseWhenFound() {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").build();
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getEntrepriseById_shouldReturnNullWhenNotFound() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_shouldReturnAllEntreprises() {
        List<Entreprise> list = Arrays.asList(new Entreprise(), new Entreprise());
        when(entrepriseRepository.findAll()).thenReturn(list);

        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }
}
