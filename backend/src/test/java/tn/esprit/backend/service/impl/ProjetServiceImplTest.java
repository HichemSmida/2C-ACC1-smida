package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    @Test
    void addProjet_shouldSaveAndReturnProjet() {
        Projet p = Projet.builder().sujet("Gestion de projets").build();
        when(projetRepository.save(p)).thenReturn(p);

        Projet result = projetService.addProjet(p);

        assertEquals("Gestion de projets", result.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void updateProjet_shouldSaveAndReturnProjet() {
        Projet p = Projet.builder().id(1L).sujet("Nouveau sujet").build();
        when(projetRepository.save(p)).thenReturn(p);

        Projet result = projetService.updateProjet(p);

        assertEquals("Nouveau sujet", result.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void deleteProjet_shouldCallDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository, times(1)).deleteById(1L);
    }

    @Test
    void getProjetById_shouldReturnProjetWhenFound() {
        Projet p = Projet.builder().id(1L).sujet("Sujet").build();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));

        Projet result = projetService.getProjetById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getProjetById_shouldReturnNullWhenNotFound() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_shouldReturnAllProjets() {
        List<Projet> list = Arrays.asList(new Projet(), new Projet());
        when(projetRepository.findAll()).thenReturn(list);

        assertEquals(2, projetService.getAllProjets().size());
    }
}
