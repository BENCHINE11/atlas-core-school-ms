package com.example.school.services;

import com.example.school.entities.DossierAdministratif;
import com.example.school.repositories.DossierAdministratifRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DossierServiceImplTest {

    @Mock
    private DossierAdministratifRepository dossierRepository;

    @InjectMocks
    private DossierServiceImpl dossierService;

    @Test
    @DisplayName("findAll() doit retourner tous les dossiers")
    void shouldFindAllDossiers() {
        DossierAdministratif d1 = new DossierAdministratif(1L, "INS-001", LocalDateTime.now());
        DossierAdministratif d2 = new DossierAdministratif(2L, "INS-002", LocalDateTime.now());

        when(dossierRepository.findAll()).thenReturn(List.of(d1, d2));

        List<DossierAdministratif> result = dossierService.findAll();

        assertThat(result).hasSize(2).containsExactly(d1, d2);
        verify(dossierRepository).findAll();
    }

    @Test
    @DisplayName("findById() doit retourner le dossier quand il existe")
    void shouldFindDossierById() {
        DossierAdministratif d = new DossierAdministratif(1L, "INS-001", LocalDateTime.now());

        when(dossierRepository.findById(1L)).thenReturn(Optional.of(d));

        DossierAdministratif result = dossierService.findById(1L);

        assertThat(result).isEqualTo(d);
        verify(dossierRepository).findById(1L);
    }

    @Test
    @DisplayName("findById() doit retourner null quand le dossier n'existe pas")
    void shouldReturnNullWhenDossierNotFound() {
        when(dossierRepository.findById(99L)).thenReturn(Optional.empty());

        DossierAdministratif result = dossierService.findById(99L);

        assertThat(result).isNull();
        verify(dossierRepository).findById(99L);
    }

    @Test
    @DisplayName("save() doit déléguer au repository et retourner le dossier sauvegardé")
    void shouldSaveDossier() {
        DossierAdministratif d = new DossierAdministratif(1L, "INS-001", LocalDateTime.now());

        when(dossierRepository.save(d)).thenReturn(d);

        DossierAdministratif result = dossierService.save(d);

        assertThat(result).isEqualTo(d);
        verify(dossierRepository).save(d);
    }

    @Test
    @DisplayName("update() doit mettre à jour un dossier existant")
    void shouldUpdateExistingDossier() {
        DossierAdministratif existing = new DossierAdministratif(1L, "OLD-001", LocalDateTime.now().minusDays(1));

        DossierAdministratif dto = new DossierAdministratif();
        dto.setNumeroInscription("NEW-001");
        LocalDateTime newDate = LocalDateTime.now();
        dto.setDateCreation(newDate);

        when(dossierRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(dossierRepository.save(existing)).thenReturn(existing);

        DossierAdministratif result = dossierService.update(1L, dto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNumeroInscription()).isEqualTo("NEW-001");
        assertThat(result.getDateCreation()).isEqualTo(newDate);

        verify(dossierRepository).findById(1L);
        verify(dossierRepository).save(existing);
    }

    @Test
    @DisplayName("update() doit retourner null si le dossier n'existe pas")
    void shouldReturnNullWhenUpdatingNonExistingDossier() {
        DossierAdministratif dto = new DossierAdministratif();
        dto.setNumeroInscription("INS-999");
        dto.setDateCreation(LocalDateTime.now());

        when(dossierRepository.findById(99L)).thenReturn(Optional.empty());

        DossierAdministratif result = dossierService.update(99L, dto);

        assertThat(result).isNull();
        verify(dossierRepository).findById(99L);
        verify(dossierRepository, never()).save(any());
    }

    @Test
    @DisplayName("delete() doit supprimer le dossier quand il existe")
    void shouldDeleteExistingDossier() {
        DossierAdministratif existing = new DossierAdministratif(1L, "INS-001", LocalDateTime.now());
        when(dossierRepository.findById(1L)).thenReturn(Optional.of(existing));

        dossierService.delete(1L);

        verify(dossierRepository).findById(1L);
        verify(dossierRepository).delete(existing);
    }

    @Test
    @DisplayName("delete() ne doit rien faire quand le dossier n'existe pas")
    void shouldNotDeleteWhenDossierNotFound() {
        when(dossierRepository.findById(99L)).thenReturn(Optional.empty());

        dossierService.delete(99L);

        verify(dossierRepository).findById(99L);
        verify(dossierRepository, never()).delete(any());
    }
}
