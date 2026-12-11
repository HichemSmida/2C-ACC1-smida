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
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService entrepriseService;

    @InjectMocks
    EntrepriseController entrepriseController;

    MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(entrepriseController).build();
    }

    @Test
    void addEntreprise_shouldReturnSavedEntreprise() throws Exception {
        Entreprise saved = Entreprise.builder().id(1L).nom("Esprit").adresse("Tunis").build();
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(saved);

        mockMvc.perform(post("/entreprise/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\":\"Esprit\",\"adresse\":\"Tunis\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Esprit"));

        verify(entrepriseService).addEntreprise(any(Entreprise.class));
    }

    @Test
    void updateEntreprise_shouldReturnUpdatedEntreprise() throws Exception {
        Entreprise updated = Entreprise.builder().id(1L).nom("Esprit").adresse("Ariana").build();
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(updated);

        mockMvc.perform(put("/entreprise/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"nom\":\"Esprit\",\"adresse\":\"Ariana\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.adresse").value("Ariana"));

        verify(entrepriseService).updateEntreprise(any(Entreprise.class));
    }

    @Test
    void deleteEntreprise_shouldCallService() throws Exception {
        mockMvc.perform(delete("/entreprise/delete/1"))
                .andExpect(status().isOk());

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById_shouldReturnEntreprise() throws Exception {
        Entreprise e = Entreprise.builder().id(1L).nom("Esprit").build();
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(e);

        mockMvc.perform(get("/entreprise/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nom").value("Esprit"));
    }

    @Test
    void getAllEntreprises_shouldReturnList() throws Exception {
        when(entrepriseService.getAllEntreprises()).thenReturn(Arrays.asList(new Entreprise(), new Entreprise()));

        mockMvc.perform(get("/entreprise/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
