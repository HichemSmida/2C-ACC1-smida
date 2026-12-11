package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    @Test
    void addEquipe_shouldSaveAndReturnEquipe() {
        Equipe e = Equipe.builder().nom("Equipe A").specialite("Java").build();
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe result = equipeService.addEquipe(e);

        assertEquals("Equipe A", result.getNom());
        verify(equipeRepository).save(e);
    }

    @Test
    void updateEquipe_shouldSaveAndReturnEquipe() {
        Equipe e = Equipe.builder().id(1L).nom("Equipe B").build();
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe result = equipeService.updateEquipe(e);

        assertEquals("Equipe B", result.getNom());
        verify(equipeRepository).save(e);
    }

    @Test
    void deleteEquipe_shouldCallDeleteById() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository, times(1)).deleteById(1L);
    }

    @Test
    void getEquipeById_shouldReturnEquipeWhenFound() {
        Equipe e = Equipe.builder().id(1L).nom("Equipe A").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));

        Equipe result = equipeService.getEquipeById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getEquipeById_shouldReturnNullWhenNotFound() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_shouldReturnAllEquipes() {
        List<Equipe> list = Arrays.asList(new Equipe(), new Equipe());
        when(equipeRepository.findAll()).thenReturn(list);

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_shouldReturnEquipesOfEntreprise() {
        List<Equipe> list = Arrays.asList(new Equipe());
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(list);

        List<Equipe> result = equipeService.getEquipesByEntreprise(5L);

        assertEquals(1, result.size());
        verify(equipeRepository).findByEntrepriseId(5L);
    }

    @Test
    void assignEquipeToEntreprise_shouldLinkEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_shouldAddProjetToEquipe() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertEquals(1, result.getProjets().size());
        assertSame(projet, result.getProjets().get(0));
        verify(equipeRepository).save(equipe);
    }
}
