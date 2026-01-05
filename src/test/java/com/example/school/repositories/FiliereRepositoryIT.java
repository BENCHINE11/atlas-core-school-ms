package com.example.school.repositories;

import com.example.school.entities.Filiere;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class FiliereRepositoryIT {

    @Autowired
    private FiliereRepository filiereRepository;

    @Test
    @DisplayName("AT-IT-FIL-001: save filiere -> findById returns the persisted object")
    void shouldSaveFiliereThenFindById() {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");

        Filiere saved = filiereRepository.saveAndFlush(filiere);

        Optional<Filiere> found = filiereRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(saved.getId());
        assertThat(found.get().getCodeFiliere()).isEqualTo("GINF");
        assertThat(found.get().getNomFiliere()).isEqualTo("Génie Informatique");
    }
}
