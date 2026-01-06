package com.example.school.repositories;

import com.example.school.entities.Filiere;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class FiliereRepositoryTest {

    @Autowired
    private FiliereRepository filiereRepository;

    @BeforeEach
    void cleanDb() {
        filiereRepository.deleteAll();
        filiereRepository.flush();
    }

    @Test
    @DisplayName("save() doit persister une filière et générer un id")
    void shouldSaveFiliere() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");

        // WHEN
        Filiere saved = filiereRepository.save(filiere);

        // THEN
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCodeFiliere()).isEqualTo("GINF");
        assertThat(saved.getNomFiliere()).isEqualTo("Génie Informatique");
    }

    @Test
    @DisplayName("findById() doit retourner la filière persistée")
    void shouldFindById() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GIL");
        filiere.setNomFiliere("Génie Industriel et Logistique");
        Filiere saved = filiereRepository.save(filiere);

        // WHEN
        Optional<Filiere> foundOpt = filiereRepository.findById(saved.getId());

        // THEN
        assertThat(foundOpt).isPresent();
        Filiere found = foundOpt.get();
        assertThat(found.getId()).isEqualTo(saved.getId());
        assertThat(found.getCodeFiliere()).isEqualTo("GIL");
        assertThat(found.getNomFiliere()).isEqualTo("Génie Industriel et Logistique");
    }

    @Test
    @DisplayName("findAll() doit retourner toutes les filières")
    void shouldFindAllFilieres() {
        // GIVEN
        Filiere f1 = new Filiere();
        f1.setCodeFiliere("GINF");
        f1.setNomFiliere("Génie Informatique");

        Filiere f2 = new Filiere();
        f2.setCodeFiliere("GE");
        f2.setNomFiliere("Génie Electrique");

        filiereRepository.save(f1);
        filiereRepository.save(f2);

        // WHEN
        List<Filiere> allFilieres = filiereRepository.findAll();

        // THEN
        assertThat(allFilieres)
                .extracting(Filiere::getCodeFiliere)
                .containsExactlyInAnyOrder("GINF", "GE");
    }

    @Test
    @DisplayName("save() doit permettre la mise à jour d'une filière")
    void shouldUpdateFiliere() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("OLD");
        filiere.setNomFiliere("Ancien nom");
        Filiere saved = filiereRepository.save(filiere);

        // WHEN
        saved.setCodeFiliere("NEW");
        saved.setNomFiliere("Nouveau nom");
        Filiere updated = filiereRepository.save(saved);

        // THEN
        assertThat(updated.getId()).isEqualTo(saved.getId());
        assertThat(updated.getCodeFiliere()).isEqualTo("NEW");
        assertThat(updated.getNomFiliere()).isEqualTo("Nouveau nom");
    }

    @Test
    @DisplayName("deleteById() doit supprimer la filière correspondante")
    void shouldDeleteFiliereById() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("DEL");
        filiere.setNomFiliere("À supprimer");
        Filiere saved = filiereRepository.save(filiere);
        Long id = saved.getId();

        // WHEN
        filiereRepository.deleteById(id);

        // THEN
        assertThat(filiereRepository.findById(id)).isEmpty();
    }

    @Test
    @DisplayName("save() doit échouer si codeFiliere est null (validation @NotBlank)")
    void shouldFailWhenCodeFiliereIsNull() {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere(null);
        filiere.setNomFiliere("Nom valide");

        assertThatThrownBy(() -> filiereRepository.saveAndFlush(filiere))
                .isInstanceOf(ConstraintViolationException.class)
                .hasMessageContaining("codeFiliere");
    }

    @Test
    @DisplayName("save() doit échouer si nomFiliere est null (validation @NotBlank)")
    void shouldFailWhenNomFiliereIsNull() {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("CODE_VALID");
        filiere.setNomFiliere(null);

        assertThatThrownBy(() -> filiereRepository.saveAndFlush(filiere))
                .isInstanceOf(ConstraintViolationException.class)
                .hasMessageContaining("nomFiliere");
    }
}
