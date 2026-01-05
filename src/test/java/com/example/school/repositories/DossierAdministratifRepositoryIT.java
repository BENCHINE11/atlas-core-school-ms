package com.example.school.repositories;

import com.example.school.entities.DossierAdministratif;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class DossierAdministratifRepositoryIT {
    @Autowired
    private DossierAdministratifRepository dossierRepository;

    @Test
    void shouldFailWhenDuplicateNumeroInscription() {
        DossierAdministratif d1 = new DossierAdministratif(null, "GSTR-2026-001", LocalDateTime.now());
        dossierRepository.saveAndFlush(d1);

        DossierAdministratif d2 = new DossierAdministratif(null, "GSTR-2026-001", LocalDateTime.now());

        assertThatThrownBy(() -> dossierRepository.saveAndFlush(d2))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}