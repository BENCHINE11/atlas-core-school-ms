package com.example.school.services;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.FiliereRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class EleveServiceIT {

    @Autowired
    private FiliereRepository filiereRepository;
    @Autowired
    private EleveService eleveService;

    @Test
    void createEleveShouldPersistEleveAndGenerateDossier() {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiere = filiereRepository.save(filiere);

        Eleve eleve = new Eleve();
        eleve.setPrenomEleve("John");
        eleve.setNomEleve("Doe");
        eleve.setFiliere(filiere);

        Eleve savedEleve = eleveService.createEleve(eleve);

        assertThat(savedEleve.getId()).isNotNull();
        assertThat(savedEleve.getDossierAdministratif()).isNotNull();

        int year = LocalDateTime.now().getYear();
        assertThat(savedEleve.getDossierAdministratif().getNumeroInscription())
                .isEqualTo("GINF-" + year + "-" + savedEleve.getId());
    }
}