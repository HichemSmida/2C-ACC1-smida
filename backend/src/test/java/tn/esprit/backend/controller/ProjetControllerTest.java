package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService projetService;

    @InjectMocks
    ProjetController projetController;

    MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();
    }

    @Test
    void addProjet_shouldReturnSavedProjet() throws Exception {
        Projet saved = Projet.builder().id(1L).sujet("Gestion de projets").build();
        when(projetService.addProjet(any(Projet.class))).thenReturn(saved);

        mockMvc.perform(post("/projet/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sujet\":\"Gestion de projets\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sujet").value("Gestion de projets"));

        verify(projetService).addProjet(any(Projet.class));
    }

    @Test
    void updateProjet_shouldReturnUpdatedProjet() throws Exception {
        Projet updated = Projet.builder().id(1L).sujet("Nouveau sujet").build();
        when(projetService.updateProjet(any(Projet.class))).thenReturn(updated);

        mockMvc.perform(put("/projet/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"sujet\":\"Nouveau sujet\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Nouveau sujet"));

        verify(projetService).updateProjet(any(Projet.class));
    }

    @Test
    void deleteProjet_shouldCallService() throws Exception {
        mockMvc.perform(delete("/projet/delete/1"))
                .andExpect(status().isOk());

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetById_shouldReturnProjet() throws Exception {
        Projet p = Projet.builder().id(1L).sujet("Sujet").build();
        when(projetService.getProjetById(1L)).thenReturn(p);

        mockMvc.perform(get("/projet/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.sujet").value("Sujet"));
    }

    @Test
    void getAllProjets_shouldReturnList() throws Exception {
        when(projetService.getAllProjets()).thenReturn(Arrays.asList(new Projet(), new Projet()));

        mockMvc.perform(get("/projet/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
