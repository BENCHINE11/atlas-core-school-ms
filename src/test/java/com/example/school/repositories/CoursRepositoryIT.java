package com.example.school.repositories;

import com.example.school.entities.Cours;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CoursRepositoryIT {

    @Autowired
    private CoursRepository coursRepository;

    @Test
    @DisplayName("AT-IT-CRS-001: save cours -> findAll returns it")
    void shouldSaveCoursThenFindAllContainsIt() {
        Cours cours = new Cours();
        cours.setCodeCours("ALG101");
        cours.setIntituleCours("Algorithmique");

        Cours saved = coursRepository.saveAndFlush(cours);

        List<Cours> all = coursRepository.findAll();

        assertThat(all).extracting(Cours::getId).contains(saved.getId());
        assertThat(all).anySatisfy(c -> {
            if (c.getId().equals(saved.getId())) {
                assertThat(c.getCodeCours()).isEqualTo("ALG101");
                assertThat(c.getIntituleCours()).isEqualTo("Algorithmique");
            }
        });
    }
}
