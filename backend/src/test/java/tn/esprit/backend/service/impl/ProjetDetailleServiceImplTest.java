package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille_shouldSaveAndReturnProjetDetaille() {
        ProjetDetaille pd = ProjetDetaille.builder()
                .description("API REST")
                .technologie("Spring Boot")
                .coutProvisoire(1500.0)
                .dateDebut(LocalDate.of(2026, 1, 15))
                .build();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.addProjetDetaille(pd);

        assertEquals("Spring Boot", result.getTechnologie());
        assertEquals(1500.0, result.getCoutProvisoire());
        verify(projetDetailleRepository).save(pd);
    }

    @Test
    void updateProjetDetaille_shouldSaveAndReturnProjetDetaille() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).description("Mise a jour").build();
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.updateProjetDetaille(pd);

        assertEquals("Mise a jour", result.getDescription());
        verify(projetDetailleRepository).save(pd);
    }

    @Test
    void deleteProjetDetaille_shouldCallDeleteById() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_shouldReturnProjetDetailleWhenFound() {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).description("API REST").build();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));

        ProjetDetaille result = projetDetailleService.getProjetDetailleById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getProjetDetailleById_shouldReturnNullWhenNotFound() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_shouldReturnAll() {
        List<ProjetDetaille> list = Arrays.asList(new ProjetDetaille(), new ProjetDetaille());
        when(projetDetailleRepository.findAll()).thenReturn(list);

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnDetailsOfProjet() {
        List<ProjetDetaille> list = Arrays.asList(new ProjetDetaille());
        when(projetDetailleRepository.findByProjetId(5L)).thenReturn(list);

        List<ProjetDetaille> result = projetDetailleService.getProjetDetaillesByProjet(5L);

        assertEquals(1, result.size());
        verify(projetDetailleRepository).findByProjetId(5L);
    }

    @Test
    void assignProjetDetailleToProjet_shouldLinkDetailToProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(pd);
    }
}
