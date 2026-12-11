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
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService equipeService;

    @InjectMocks
    EquipeController equipeController;

    MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(equipeController).build();
    }

    @Test
    void addEquipe_shouldReturnSavedEquipe() throws Exception {
        Equipe saved = Equipe.builder().id(1L).nom("Equipe A").specialite("Java").build();
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(saved);

        mockMvc.perform(post("/equipe/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\":\"Equipe A\",\"specialite\":\"Java\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Equipe A"));

        verify(equipeService).addEquipe(any(Equipe.class));
    }

    @Test
    void updateEquipe_shouldReturnUpdatedEquipe() throws Exception {
        Equipe updated = Equipe.builder().id(1L).nom("Equipe B").build();
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(updated);

        mockMvc.perform(put("/equipe/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"nom\":\"Equipe B\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Equipe B"));

        verify(equipeService).updateEquipe(any(Equipe.class));
    }

    @Test
    void deleteEquipe_shouldCallService() throws Exception {
        mockMvc.perform(delete("/equipe/delete/1"))
                .andExpect(status().isOk());

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeById_shouldReturnEquipe() throws Exception {
        Equipe e = Equipe.builder().id(1L).nom("Equipe A").build();
        when(equipeService.getEquipeById(1L)).thenReturn(e);

        mockMvc.perform(get("/equipe/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Equipe A"));
    }

    @Test
    void getAllEquipes_shouldReturnList() throws Exception {
        when(equipeService.getAllEquipes()).thenReturn(Arrays.asList(new Equipe(), new Equipe()));

        mockMvc.perform(get("/equipe/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getEquipesByEntreprise_shouldReturnEquipesOfEntreprise() throws Exception {
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(Arrays.asList(new Equipe()));

        mockMvc.perform(get("/equipe/by-entreprise/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(equipeService).getEquipesByEntreprise(5L);
    }

    @Test
    void assignEquipeToEntreprise_shouldReturnEquipe() throws Exception {
        Equipe e = Equipe.builder().id(1L).nom("Equipe A").build();
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);

        mockMvc.perform(put("/equipe/assign-entreprise/1/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(equipeService).assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void assignEquipeToProjet_shouldReturnEquipe() throws Exception {
        Equipe e = Equipe.builder().id(1L).nom("Equipe A").build();
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        mockMvc.perform(put("/equipe/assign-projet/1/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(equipeService).assignEquipeToProjet(1L, 3L);
    }
}
