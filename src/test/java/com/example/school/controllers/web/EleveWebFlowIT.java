package com.example.school.controllers.web;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.EleveRepository;
import com.example.school.repositories.FiliereRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Transactional
@AutoConfigureMockMvc
class EleveWebFlowIT {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FiliereRepository filiereRepository;

    @Autowired
    private EleveRepository eleveRepository;

    @Test
    void shouldCreateEleveFromFormAndPersistIt() throws Exception {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiere = filiereRepository.save(filiere);

        mockMvc.perform(post("/eleves/save")
                        .param("nomEleve", "Dupont")
                        .param("prenomEleve", "Jean")
                        .param("filiere.id", filiere.getId().toString()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/eleves"));


        List<Eleve> all = eleveRepository.findAll();
        assertThat(all).hasSize(1);
        Eleve e = all.get(0);
        assertThat(e.getNomEleve()).isEqualTo("Dupont");
        assertThat(e.getFiliere().getId()).isEqualTo(filiere.getId());
        assertThat(e.getDossierAdministratif()).isNotNull();
    }
}