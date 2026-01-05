package com.example.school.controllers.web;

import com.example.school.entities.Cours;
import com.example.school.services.CoursService;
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

@WebMvcTest(CoursWebController.class)
class CoursWebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CoursService coursService;

    @MockitoBean
    private FiliereService filiereService;

    @Test
    @DisplayName("GET /cours doit retourner la vue de liste avec les cours")
    void shouldShowCoursList() throws Exception {
        when(coursService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/cours"))
                .andExpect(status().isOk())
                .andExpect(view().name("cours/list"))
                .andExpect(model().attributeExists("cours"));

        verify(coursService).findAll();
    }

    @Test
    @DisplayName("GET /cours/{id} doit retourner la vue de détail pour un cours")
    void shouldShowCoursDetails() throws Exception {
        Cours cours = new Cours();
        cours.setId(1L);

        when(coursService.findById(1L)).thenReturn(cours);

        mockMvc.perform(get("/cours/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("cours/detail"))
                .andExpect(model().attributeExists("cours"));

        verify(coursService).findById(1L);
    }

    @Test
    @DisplayName("GET /cours/new doit retourner le formulaire de création")
    void shouldShowCreateForm() throws Exception {
        when(filiereService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/cours/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("cours/edit"))
                .andExpect(model().attributeExists("cours"))
                .andExpect(model().attributeExists("filieres"));

        verify(filiereService).findAll();
    }

    @Test
    @DisplayName("GET /cours/edit/{id} doit retourner le formulaire d’édition pré-rempli")
    void shouldShowEditForm() throws Exception {
        Cours cours = new Cours();
        cours.setId(1L);

        when(coursService.findById(1L)).thenReturn(cours);
        when(filiereService.findAll()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/cours/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("cours/edit"))
                .andExpect(model().attributeExists("cours"))
                .andExpect(model().attributeExists("filieres"));

        verify(coursService).findById(1L);
        verify(filiereService).findAll();
    }

    @Test
    @DisplayName("POST /cours/save doit appeler save() et rediriger vers /cours")
    void shouldSaveCoursAndRedirect() throws Exception {
        when(coursService.save(ArgumentMatchers.any(Cours.class)))
                .thenReturn(new Cours());

        mockMvc.perform(post("/cours/save")
                        .param("codeCours", "ALG101")
                        .param("intituleCours", "Algorithmique"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cours"));

        verify(coursService).save(any(Cours.class));
    }

    @Test
    @DisplayName("GET /cours/delete/{id} doit supprimer le cours et rediriger")
    void shouldDeleteCoursAndRedirect() throws Exception {
        mockMvc.perform(get("/cours/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cours"));

        verify(coursService).delete(1L);
    }
}
