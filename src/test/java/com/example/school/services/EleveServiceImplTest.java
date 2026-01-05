package com.example.school.services;

import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.EleveRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EleveServiceImplTest {

    @Mock
    private EleveRepository eleveRepository;

    @InjectMocks
    private EleveServiceImpl eleveService;

    @Test
    @DisplayName("findAll() doit retourner la liste des élèves du repository")
    void shouldFindAllEleves() {
        Eleve e1 = new Eleve(1L, "Dupont", "Jean", null, new ArrayList<>(), null);
        Eleve e2 = new Eleve(2L, "Martin", "Claire", null, new ArrayList<>(), null);

        when(eleveRepository.findAll()).thenReturn(List.of(e1, e2));

        List<Eleve> result = eleveService.findAll();

        assertThat(result).hasSize(2).containsExactly(e1, e2);
        verify(eleveRepository).findAll();
    }

    @Test
    @DisplayName("findById() doit retourner l'élève quand il existe")
    void shouldFindEleveById() {
        Eleve e = new Eleve(1L, "Dupont", "Jean", null, new ArrayList<>(), null);

        when(eleveRepository.findById(1L)).thenReturn(Optional.of(e));

        Eleve result = eleveService.findById(1L);

        assertThat(result).isEqualTo(e);
        verify(eleveRepository).findById(1L);
    }

    @Test
    @DisplayName("findById() doit retourner null quand l'élève n'existe pas")
    void shouldReturnNullWhenEleveNotFound() {
        when(eleveRepository.findById(99L)).thenReturn(Optional.empty());

        Eleve result = eleveService.findById(99L);

        assertThat(result).isNull();
        verify(eleveRepository).findById(99L);
    }

    @Test
    @DisplayName("save() doit déléguer au repository et retourner l'élève sauvegardé")
    void shouldSaveEleve() {
        Eleve e = new Eleve(1L, "Dupont", "Jean", null, new ArrayList<>(), null);

        when(eleveRepository.save(e)).thenReturn(e);

        Eleve result = eleveService.save(e);

        assertThat(result).isEqualTo(e);
        verify(eleveRepository).save(e);
    }

    @Test
    @DisplayName("update() doit mettre à jour un élève existant")
    void shouldUpdateExistingEleve() {
        Eleve existing = new Eleve(1L, "Ancien", "Nom", null, null, null);

        Eleve dto = new Eleve();
        dto.setNomEleve("Nouveau");
        dto.setPrenomEleve("Prenom");
        Filiere filiere = new Filiere();
        dto.setFiliere(filiere);
        dto.setCoursSuivis(new ArrayList<>());
        DossierAdministratif dossier = new DossierAdministratif();
        dto.setDossierAdministratif(dossier);

        when(eleveRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(eleveRepository.save(existing)).thenReturn(existing);

        Eleve result = eleveService.update(1L, dto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getNomEleve()).isEqualTo("Nouveau");
        assertThat(result.getPrenomEleve()).isEqualTo("Prenom");
        assertThat(result.getFiliere()).isEqualTo(filiere);
        assertThat(result.getDossierAdministratif()).isEqualTo(dossier);

        verify(eleveRepository).findById(1L);
        verify(eleveRepository).save(existing);
    }

    @Test
    @DisplayName("update() doit retourner null si l'élève n'existe pas")
    void shouldReturnNullWhenUpdatingNonExistingEleve() {
        Eleve dto = new Eleve();
        dto.setNomEleve("Nouveau");

        when(eleveRepository.findById(99L)).thenReturn(Optional.empty());

        Eleve result = eleveService.update(99L, dto);

        assertThat(result).isNull();
        verify(eleveRepository).findById(99L);
        verify(eleveRepository, never()).save(any());
    }

    @Test
    @DisplayName("delete() doit supprimer l'élève s'il existe")
    void shouldDeleteExistingEleve() {
        Eleve existing = new Eleve(1L, "A", "Supprimer", null, null, null);
        when(eleveRepository.findById(1L)).thenReturn(Optional.of(existing));

        eleveService.delete(1L);

        verify(eleveRepository).findById(1L);
        verify(eleveRepository).delete(existing);
    }

    @Test
    @DisplayName("delete() ne doit rien faire si l'élève n'existe pas")
    void shouldNotDeleteWhenEleveNotFound() {
        when(eleveRepository.findById(99L)).thenReturn(Optional.empty());

        eleveService.delete(99L);

        verify(eleveRepository).findById(99L);
        verify(eleveRepository, never()).delete(any());
    }

    @Test
    @DisplayName("createEleve() doit créer un élève avec un dossier administratif généré")
    void shouldCreateEleveWithGeneratedDossierAdministratif() {
        // GIVEN
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");

        Eleve input = new Eleve();
        input.setNomEleve("Dupont");
        input.setPrenomEleve("Jean");
        input.setFiliere(filiere);

        // Simuler le comportement du repository :
        // - 1er save: on attribue un id
        // - 2ème save: on retourne l'élève (avec dossier)
        when(eleveRepository.save(any(Eleve.class))).thenAnswer(invocation -> {
            Eleve e = invocation.getArgument(0);
            if (e.getId() == null) {
                e.setId(10L); // simulons une génération d'id
            }
            return e;
        });

        int currentYear = LocalDateTime.now().getYear();

        // WHEN
        Eleve result = eleveService.createEleve(input);

        // THEN
        assertThat(result.getId()).isEqualTo(10L);
        assertThat(result.getDossierAdministratif()).isNotNull();
        DossierAdministratif dossier = result.getDossierAdministratif();
        assertThat(dossier.getDateCreation()).isNotNull();
        assertThat(dossier.getNumeroInscription())
                .isEqualTo("GINF-" + currentYear + "-10");

        verify(eleveRepository, times(2)).save(any(Eleve.class));
    }
}
