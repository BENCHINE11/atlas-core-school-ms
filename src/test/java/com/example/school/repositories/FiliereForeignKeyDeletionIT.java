package com.example.school.repositories;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class FiliereForeignKeyDeletionIT {

    @Autowired
    private FiliereRepository filiereRepository;

    @Autowired
    private EleveRepository eleveRepository;

    @Autowired
    private EntityManager em;

    @Test
    @DisplayName("AT-IT-ELV-003: deleting a referenced filiere should fail with FK constraint violation")
    void shouldFailDeletingFiliereReferencedByEleves() {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiere = filiereRepository.saveAndFlush(filiere);

        Eleve eleve = new Eleve();
        eleve.setNomEleve("Dupont");
        eleve.setPrenomEleve("Jean");
        eleve.setFiliere(filiere);
        eleve.setCoursSuivis(new ArrayList<>());
        eleveRepository.saveAndFlush(eleve);

        em.clear();

        Filiere f = filiere;

        assertThatThrownBy(() -> {
            filiereRepository.delete(f);
            filiereRepository.flush();
        }).isInstanceOf(DataIntegrityViolationException.class);
    }
}
