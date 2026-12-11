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
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService projetDetailleService;

    @InjectMocks
    ProjetDetailleController projetDetailleController;

    MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(projetDetailleController).build();
    }

    @Test
    void addProjetDetaille_shouldReturnSavedProjetDetaille() throws Exception {
        ProjetDetaille saved = ProjetDetaille.builder()
                .id(1L).description("API REST").technologie("Spring Boot").coutProvisoire(1500.0).build();
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(saved);

        mockMvc.perform(post("/projet-detaille/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"description\":\"API REST\",\"technologie\":\"Spring Boot\",\"coutProvisoire\":1500.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.technologie").value("Spring Boot"));

        verify(projetDetailleService).addProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void updateProjetDetaille_shouldReturnUpdatedProjetDetaille() throws Exception {
        ProjetDetaille updated = ProjetDetaille.builder().id(1L).description("Mise a jour").build();
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(updated);

        mockMvc.perform(put("/projet-detaille/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"description\":\"Mise a jour\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Mise a jour"));

        verify(projetDetailleService).updateProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void deleteProjetDetaille_shouldCallService() throws Exception {
        mockMvc.perform(delete("/projet-detaille/delete/1"))
                .andExpect(status().isOk());

        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById_shouldReturnProjetDetaille() throws Exception {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).description("API REST").build();
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(pd);

        mockMvc.perform(get("/projet-detaille/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.description").value("API REST"));
    }

    @Test
    void getAllProjetsDetailles_shouldReturnList() throws Exception {
        when(projetDetailleService.getAllProjetsDetailles())
                .thenReturn(Arrays.asList(new ProjetDetaille(), new ProjetDetaille()));

        mockMvc.perform(get("/projet-detaille/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getProjetDetaillesByProjet_shouldReturnDetailsOfProjet() throws Exception {
        when(projetDetailleService.getProjetDetaillesByProjet(5L))
                .thenReturn(Arrays.asList(new ProjetDetaille()));

        mockMvc.perform(get("/projet-detaille/by-projet/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(projetDetailleService).getProjetDetaillesByProjet(5L);
    }

    @Test
    void assignProjetDetailleToProjet_shouldReturnProjetDetaille() throws Exception {
        ProjetDetaille pd = ProjetDetaille.builder().id(1L).description("API REST").build();
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(pd);

        mockMvc.perform(put("/projet-detaille/assign-projet/1/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(projetDetailleService).assignProjetDetailleToProjet(1L, 2L);
    }
}
