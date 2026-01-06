package com.example.school.controllers.web;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.services.CoursService;
import com.example.school.services.FiliereService;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;


import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(FiliereWebController.class)
class FiliereWebControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FiliereService filiereService;

    @MockitoBean
    private CoursService coursService;

    @Test
    void shouldReturnIndex() throws Exception {
        Filiere f1 = new Filiere(
                1L,
                "GIL",
                "Génie Industriel et Logistique",
                new ArrayList<>(),
                new ArrayList<>()
        );
        Filiere f2 = new Filiere(
                2L,
                "GMSI",
                "Génie Mécatronique et Systèmes Intelligents",
                new ArrayList<>(),
                new ArrayList<>()
        );
        when(filiereService.findAll()).thenReturn(List.of(f1, f2));

        mockMvc.perform(get("/filieres"))
                .andExpect(status().isOk())
                .andExpect(view().name("filieres/list"))
                .andExpect(model().attributeExists("filieres"))
                .andExpect(model().attribute("filieres", List.of(f1, f2)));
    }

    @Test
    void shouldShowDetails() throws Exception {
        Filiere filiere = new Filiere(
                1L,
                "GIL",
                "Génie Industriel et Logistique",
                new ArrayList<>(),
                new ArrayList<>()
        );
        when(filiereService.findById(1L)).thenReturn(filiere);

        mockMvc.perform(get("/filieres/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("filieres/detail"))
                .andExpect(model().attributeExists("filiere"))
                .andExpect(model().attribute("filiere", filiere));

        verify(filiereService).findById(1L);
    }

    @Test
    void shouldReturnCreateForm() throws Exception {
        Cours c1 = new Cours(
                1L,
                "GINF31",
                "Bases de données relationnelles",
                null,
                null
        );
        Cours c2 = new Cours(
                1L,
                "GINF32",
                "Architectures JEE",
                null,
                null
        );
        when(coursService.findAll()).thenReturn(List.of(c1, c2));

        mockMvc.perform(get("/filieres/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("filieres/edit"))
                .andExpect(model().attributeExists("filiere"))
                .andExpect(model().attributeExists("cours"));

        verify(coursService).findAll();
    }

    @Test
    void ShouldReturnEditForm() throws Exception {
        Filiere f = new Filiere(
                2L,
                "GMSI",
                "Génie Mécatronique et Systèmes Intelligents",
                new ArrayList<>(),
                new ArrayList<>()
        );
        when(filiereService.findById(2L)).thenReturn(f);
        when(coursService.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/filieres/edit/2"))
                .andExpect(status().isOk())
                .andExpect(view().name("filieres/edit"))
                .andExpect(model().attributeExists("filiere"))
                .andExpect(model().attribute("filiere", f))
                .andExpect(model().attributeExists("cours"));

        verify(filiereService).findById(2L);
        verify(coursService).findAll();
    }

    @Test
    void shouldSaveAndRedirect() throws Exception {
        mockMvc.perform(
                post("/filieres/save")
                        .param("id", "")
                        .param("codeFiliere", "GIL")
                        .param("nomFiliere", "Génie Industriel et Logistique"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/filieres"));

        verify(filiereService).save(any(Filiere.class));
    }

    @Test
    void shouldFailSaveWhenMandatoryFieldsEmpty() throws Exception {
        mockMvc.perform(
                post("/filieres/save")
                        .param("id", "")
                        .param("codeFiliere", "")
                        .param("nomFiliere", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("filieres/edit"))
                .andExpect(model().hasErrors())
                .andExpect(model().attributeHasFieldErrors("filiere", "codeFiliere",  "nomFiliere"));

        verify(filiereService, never()).save(any(Filiere.class));
    }

    @Test
    void shouldDeleteAndRedirectWhenNoEleves() throws Exception {
        Filiere f = new Filiere(
                1L,
                "GI",
                "Génie Informatique",
                new ArrayList<>(),
                new ArrayList<>()
        );
        f.setEleves(new ArrayList<>());
        when(filiereService.findById(1L)).thenReturn(f);

        mockMvc.perform(get("/filieres/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/filieres"));

        verify(filiereService).findById(1L);
        verify(filiereService).delete(1L);
    }

    @Test
    void shouldFailDeleteWhenElevesNotEmpty() throws Exception {
        Filiere f = new Filiere(
                4L,
                "GE",
                "Génie Electrique",
                new ArrayList<>(),
                new ArrayList<>()
        );
        // eleves non vide
        f.setEleves(List.of(new Eleve())); // adapte si ton Eleve nécessite un constructeur

        when(filiereService.findById(4L)).thenReturn(f);

        ServletException thrown = assertThrows(ServletException.class, () ->
                mockMvc.perform(get("/filieres/delete/4")).andReturn()
        );

        assertThat(thrown.getCause())
                .isInstanceOf(IllegalStateException.class);

        verify(filiereService).findById(4L);
//        verify(filiereService, never()).delete(4L);
    }
}