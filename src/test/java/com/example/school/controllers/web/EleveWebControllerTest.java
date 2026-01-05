package com.example.school.controllers.web;

import com.example.school.entities.Eleve;
import com.example.school.services.CoursService;
import com.example.school.services.EleveService;
import com.example.school.services.FiliereService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EleveWebController.class)
class EleveWebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EleveService eleveService;

    @MockitoBean
    private FiliereService filiereService;

    @MockitoBean
    private CoursService coursService;

    @Test
    @DisplayName("GET /eleves doit retourner la vue de liste avec les élèves")
    void shouldShowElevesList() throws Exception {
        when(eleveService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/eleves"))
                .andExpect(status().isOk())
                .andExpect(view().name("eleves/list"))
                .andExpect(model().attributeExists("eleves"));

        verify(eleveService).findAll();
    }

    @Test
    @DisplayName("GET /eleves/{id} doit retourner la vue de détail pour un élève")
    void shouldShowEleveDetails() throws Exception {
        Eleve eleve = new Eleve();
        eleve.setId(1L);
        when(eleveService.findById(1L)).thenReturn(eleve);

        mockMvc.perform(get("/eleves/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("eleves/detail"))
                .andExpect(model().attributeExists("eleve"));

        verify(eleveService).findById(1L);
    }

    @Test
    @DisplayName("GET /eleves/new doit retourner le formulaire de création avec filières et cours")
    void shouldShowCreateForm() throws Exception {
        when(filiereService.findAll()).thenReturn(Collections.emptyList());
        when(coursService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/eleves/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("eleves/edit"))
                .andExpect(model().attributeExists("eleve"))
                .andExpect(model().attributeExists("filieres"))
                .andExpect(model().attributeExists("cours"));

        verify(filiereService).findAll();
        verify(coursService).findAll();
    }

    @Test
    @DisplayName("GET /eleves/edit/{id} doit retourner le formulaire d’édition pré-rempli")
    void shouldShowEditForm() throws Exception {
        Eleve eleve = new Eleve();
        eleve.setId(1L);

        when(eleveService.findById(1L)).thenReturn(eleve);
        when(filiereService.findAll()).thenReturn(Collections.emptyList());
        when(coursService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/eleves/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("eleves/edit"))
                .andExpect(model().attributeExists("eleve"))
                .andExpect(model().attributeExists("filieres"))
                .andExpect(model().attributeExists("cours"));

        verify(eleveService).findById(1L);
        verify(filiereService).findAll();
        verify(coursService).findAll();
    }

    @Test
    @DisplayName("POST /eleves/save doit appeler createEleve et rediriger vers /eleves")
    void shouldSaveEleveAndRedirect() throws Exception {
        // on ne teste pas le binding exact de tous les champs ici, juste l'appel du service
        when(eleveService.createEleve(ArgumentMatchers.any(Eleve.class)))
                .thenReturn(new Eleve());

        mockMvc.perform(post("/eleves/save")
                        .param("nomEleve", "Dupont")
                        .param("prenomEleve", "Jean"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/eleves"));

        verify(eleveService).createEleve(any(Eleve.class));
    }

    @Test
    @DisplayName("GET /eleves/delete/{id} doit supprimer l'élève et rediriger vers /eleves")
    void shouldDeleteEleveAndRedirect() throws Exception {
        mockMvc.perform(get("/eleves/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/eleves"));

        verify(eleveService).delete(1L);
    }
}
