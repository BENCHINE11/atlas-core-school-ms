package com.example.school.repositories;

import com.example.school.entities.Cours;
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
class CoursRepositoryTest {
    @Autowired
    private CoursRepository coursRepository;

    @Test
    @DisplayName("save() doit persister un cours et générer un id")
    void shouldSaveCours() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours("ALG101");
        cours.setIntituleCours("Algorithmique");

        // WHEN
        Cours saved = coursRepository.save(cours);

        // THEN
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCodeCours()).isEqualTo("ALG101");
        assertThat(saved.getIntituleCours()).isEqualTo("Algorithmique");
    }

    @Test
    @DisplayName("findById() doit retourner le cours persisté")
    void shouldFindById() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours("JAV201");
        cours.setIntituleCours("Programmation Java");
        Cours saved = coursRepository.save(cours);

        // WHEN
        Optional<Cours> foundOpt = coursRepository.findById(saved.getId());

        // THEN
        assertThat(foundOpt).isPresent();
        Cours found = foundOpt.get();
        assertThat(found.getId()).isEqualTo(saved.getId());
        assertThat(found.getCodeCours()).isEqualTo("JAV201");
        assertThat(found.getIntituleCours()).isEqualTo("Programmation Java");
    }

    @Test
    @DisplayName("findAll() doit retourner tous les cours")
    void shouldFindAllCours() {
        // GIVEN
        Cours c1 = new Cours();
        c1.setCodeCours("MATH101");
        c1.setIntituleCours("Analyse 1");

        Cours c2 = new Cours();
        c2.setCodeCours("PHY101");
        c2.setIntituleCours("Physique 1");

        coursRepository.save(c1);
        coursRepository.save(c2);

        // WHEN
        List<Cours> allCours = coursRepository.findAll();

        // THEN
        assertThat(allCours).hasSize(2);
        assertThat(allCours)
                .extracting(Cours::getCodeCours)
                .containsExactlyInAnyOrder("MATH101", "PHY101");
    }

    @Test
    @DisplayName("save() doit permettre la mise à jour d'un cours")
    void shouldUpdateCours() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours("OLD101");
        cours.setIntituleCours("Ancien intitulé");
        Cours saved = coursRepository.save(cours);

        // WHEN
        saved.setCodeCours("NEW101");
        saved.setIntituleCours("Nouvel intitule");
        Cours updated = coursRepository.save(saved);

        // THEN
        assertThat(updated.getId()).isEqualTo(saved.getId());
        assertThat(updated.getCodeCours()).isEqualTo("NEW101");
        assertThat(updated.getIntituleCours()).isEqualTo("Nouvel intitule");
    }

    @Test
    @DisplayName("deleteById() doit supprimer le cours correspondant")
    void shouldDeleteCoursById() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours("DEL101");
        cours.setIntituleCours("Cours à supprimer");
        Cours saved = coursRepository.save(cours);
        Long id = saved.getId();

        // WHEN
        coursRepository.deleteById(id);

        // THEN
        assertThat(coursRepository.findById(id)).isEmpty();
    }

    @Test
    @DisplayName("delete() doit supprimer le cours passé en paramètre")
    void shouldDeleteCours() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours("TMP101");
        cours.setIntituleCours("Cours temporaire");
        Cours saved = coursRepository.save(cours);

        // WHEN
        coursRepository.delete(saved);

        // THEN
        assertThat(coursRepository.findById(saved.getId())).isEmpty();
    }

    @Test
    @DisplayName("save() doit échouer si codeCours est null (contrainte NOT NULL)")
    void shouldFailWhenCodeCoursIsNull() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours(null); // NOT NULL
        cours.setIntituleCours("Intitulé valide");

        // WHEN / THEN
        assertThatThrownBy(() -> coursRepository.saveAndFlush(cours))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    @DisplayName("save() doit échouer si intituleCours est null (contrainte NOT NULL)")
    void shouldFailWhenIntituleCoursIsNull() {
        // GIVEN
        Cours cours = new Cours();
        cours.setCodeCours("CODE_VALID");
        cours.setIntituleCours(null); // NOT NULL

        // WHEN / THEN
        assertThatThrownBy(() -> coursRepository.saveAndFlush(cours))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}