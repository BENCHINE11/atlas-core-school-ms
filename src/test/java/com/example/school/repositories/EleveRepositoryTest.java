package com.example.school.repositories;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class EleveRepositoryTest {
    @Autowired
    private EleveRepository eleveRepository;

    @Autowired
    private FiliereRepository filiereRepository;

    @Test
    void shouldSaveEleve() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiereRepository.save(filiere);

        Eleve eleve = new Eleve();
        eleve.setNomEleve("Dupont");
        eleve.setPrenomEleve("Jean");
        eleve.setFiliere(filiere);

        // WHEN
        Eleve saved = eleveRepository.save(eleve);

        // THEN
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getNomEleve()).isEqualTo("Dupont");
        assertThat(saved.getPrenomEleve()).isEqualTo("Jean");
    }

    @Test
    void shouldFindById() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiereRepository.save(filiere);

        Eleve eleve = new Eleve();
        eleve.setNomEleve("Martin");
        eleve.setPrenomEleve("Claire");
        eleve.setFiliere(filiere);
        Eleve saved = eleveRepository.save(eleve);

        // WHEN
        Optional<Eleve> foundOpt = eleveRepository.findById(saved.getId());

        // THEN
        assertThat(foundOpt).isPresent();
        Eleve found = foundOpt.get();
        assertThat(found.getId()).isEqualTo(saved.getId());
        assertThat(found.getNomEleve()).isEqualTo("Martin");
        assertThat(found.getPrenomEleve()).isEqualTo("Claire");
    }

    @Test
    void shouldFindAllEleves() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiereRepository.save(filiere);

        Eleve e1 = new Eleve();
        e1.setNomEleve("Nom1");
        e1.setPrenomEleve("Prenom1");
        e1.setFiliere(filiere);

        Eleve e2 = new Eleve();
        e2.setNomEleve("Nom2");
        e2.setPrenomEleve("Prenom2");
        e2.setFiliere(filiere);

        eleveRepository.save(e1);
        eleveRepository.save(e2);

        // WHEN
        List<Eleve> allEleves = eleveRepository.findAll();

        // THEN
        assertThat(allEleves).hasSize(2);
        assertThat(allEleves)
                .extracting(Eleve::getNomEleve)
                .containsExactlyInAnyOrder("Nom1", "Nom2");
    }

    @Test
    void shouldUpdateEleve() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiereRepository.save(filiere);

        Eleve eleve = new Eleve();
        eleve.setNomEleve("Initial");
        eleve.setPrenomEleve("Prenom");
        eleve.setFiliere(filiere);
        Eleve saved = eleveRepository.save(eleve);

        // WHEN
        saved.setNomEleve("MisAJour");
        Eleve updated = eleveRepository.save(saved);

        // THEN
        assertThat(updated.getId()).isEqualTo(saved.getId());
        assertThat(updated.getNomEleve()).isEqualTo("MisAJour");
        assertThat(updated.getPrenomEleve()).isEqualTo("Prenom");
    }

    @Test
    void shouldDeleteEleveById() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiereRepository.save(filiere);

        Eleve eleve = new Eleve();
        eleve.setNomEleve("A Supprimer");
        eleve.setPrenomEleve("Test");
        eleve.setFiliere(filiere);
        Eleve saved = eleveRepository.save(eleve);
        Long id = saved.getId();

        // WHEN
        eleveRepository.deleteById(id);

        // THEN
        Optional<Eleve> foundOpt = eleveRepository.findById(id);
        assertThat(foundOpt).isNotPresent();
    }

    @Test
    void shouldDeleteEleve() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        filiereRepository.save(filiere);

        Eleve eleve = new Eleve();
        eleve.setNomEleve("ToDelete");
        eleve.setPrenomEleve("User");
        eleve.setFiliere(filiere);
        Eleve saved = eleveRepository.save(eleve);

        // WHEN
        eleveRepository.delete(saved);

        // THEN
        assertThat(eleveRepository.findById(saved.getId())).isEmpty();
    }
}