package com.example.school.repositories;

import com.example.school.entities.DossierAdministratif;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class DossierAdministratifRepositoryTest {
    @Autowired
    private DossierAdministratifRepository repository;

    @Test
    @DisplayName("save() doit persister un dossier et générer un id")
    void shouldSaveDossier() {
        // GIVEN
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setNumeroInscription("INS-001");
        dossier.setDateCreation(LocalDateTime.now());

        // WHEN
        DossierAdministratif saved = repository.save(dossier);

        // THEN
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getNumeroInscription()).isEqualTo("INS-001");
        assertThat(saved.getDateCreation()).isNotNull();
    }

    @Test
    @DisplayName("findById() doit retourner le dossier persisté")
    void shouldFindById() {
        // GIVEN
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setNumeroInscription("INS-002");
        dossier.setDateCreation(LocalDateTime.now());
        DossierAdministratif saved = repository.save(dossier);

        // WHEN
        Optional<DossierAdministratif> foundOpt = repository.findById(saved.getId());

        // THEN
        assertThat(foundOpt).isPresent();
        assertThat(foundOpt.get().getNumeroInscription()).isEqualTo("INS-002");
    }

    @Test
    @DisplayName("findAll() doit retourner tous les dossiers")
    void shouldFindAll() {
        // GIVEN
        DossierAdministratif d1 = new DossierAdministratif();
        d1.setNumeroInscription("INS-003");
        d1.setDateCreation(LocalDateTime.now());

        DossierAdministratif d2 = new DossierAdministratif();
        d2.setNumeroInscription("INS-004");
        d2.setDateCreation(LocalDateTime.now());

        repository.save(d1);
        repository.save(d2);

        // WHEN
        List<DossierAdministratif> allDossiers = repository.findAll();

        // THEN
        assertThat(allDossiers).hasSize(2);
    }

    @Test
    @DisplayName("save() doit permettre la mise à jour d'un dossier")
    void shouldUpdateDossier() {
        // GIVEN
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setNumeroInscription("INS-005");
        dossier.setDateCreation(LocalDateTime.now());
        DossierAdministratif saved = repository.save(dossier);

        // WHEN
        saved.setNumeroInscription("INS-005-UPDATED");
        DossierAdministratif updated = repository.save(saved);

        // THEN
        assertThat(updated.getId()).isEqualTo(saved.getId());
        assertThat(updated.getNumeroInscription()).isEqualTo("INS-005-UPDATED");
    }

    @Test
    @DisplayName("deleteById() doit supprimer le dossier correspondant")
    void shouldDeleteById() {
        // GIVEN
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setNumeroInscription("INS-006");
        dossier.setDateCreation(LocalDateTime.now());
        DossierAdministratif saved = repository.save(dossier);

        // WHEN
        repository.deleteById(saved.getId());

        // THEN
        assertThat(repository.findById(saved.getId())).isEmpty();
    }

    @Test
    @DisplayName("save() doit échouer quand numeroInscription est null (NOT NULL)")
    void shouldFailWhenNumeroInscriptionIsNull() {
        // GIVEN
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setNumeroInscription(null);   // interdit
        dossier.setDateCreation(LocalDateTime.now());

        // WHEN / THEN
        assertThatThrownBy(() -> repository.saveAndFlush(dossier))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("save() doit échouer quand dateCreation est null (NOT NULL)")
    void shouldFailWhenDateCreationIsNull() {
        // GIVEN
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setNumeroInscription("INS-007");
        dossier.setDateCreation(null);   // interdit

        // WHEN / THEN
        assertThatThrownBy(() -> repository.saveAndFlush(dossier))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("save() doit échouer si numeroInscription n'est pas unique")
    void shouldFailWhenNumeroInscriptionNotUnique() {
        // GIVEN
        DossierAdministratif d1 = new DossierAdministratif();
        d1.setNumeroInscription("INS-008");
        d1.setDateCreation(LocalDateTime.now());
        repository.saveAndFlush(d1);

        DossierAdministratif d2 = new DossierAdministratif();
        d2.setNumeroInscription("INS-008");   // même valeur
        d2.setDateCreation(LocalDateTime.now());

        // WHEN / THEN
        assertThatThrownBy(() -> repository.saveAndFlush(d2))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}