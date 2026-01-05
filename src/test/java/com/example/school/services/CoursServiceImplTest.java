package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CoursServiceImplTest {

    @Mock
    private CoursRepository coursRepository;

    @InjectMocks
    private CoursServiceImpl coursService;

    @Test
    @DisplayName("findAll() doit retourner tous les cours")
    void shouldFindAllCours() {
        Cours c1 = new Cours();
        c1.setId(1L);
        c1.setCodeCours("ALG101");
        c1.setIntituleCours("Algorithmique");

        Cours c2 = new Cours();
        c2.setId(2L);
        c2.setCodeCours("JAV201");
        c2.setIntituleCours("Programmation Java");

        when(coursRepository.findAll()).thenReturn(List.of(c1, c2));

        List<Cours> result = coursService.findAll();

        assertThat(result).hasSize(2).containsExactly(c1, c2);
        verify(coursRepository).findAll();
    }

    @Test
    @DisplayName("findById() doit retourner le cours quand il existe")
    void shouldFindCoursById() {
        Cours cours = new Cours();
        cours.setId(1L);
        cours.setCodeCours("ALG101");
        cours.setIntituleCours("Algorithmique");

        when(coursRepository.findById(1L)).thenReturn(Optional.of(cours));

        Cours result = coursService.findById(1L);

        assertThat(result).isEqualTo(cours);
        verify(coursRepository).findById(1L);
    }

    @Test
    @DisplayName("findById() doit retourner null quand le cours n'existe pas")
    void shouldReturnNullWhenCoursNotFound() {
        when(coursRepository.findById(99L)).thenReturn(Optional.empty());

        Cours result = coursService.findById(99L);

        assertThat(result).isNull();
        verify(coursRepository).findById(99L);
    }

    @Test
    @DisplayName("save() doit déléguer au repository et retourner le cours sauvegardé")
    void shouldSaveCours() {
        Cours cours = new Cours();
        cours.setId(1L);
        cours.setCodeCours("ALG101");
        cours.setIntituleCours("Algorithmique");

        when(coursRepository.save(cours)).thenReturn(cours);

        Cours result = coursService.save(cours);

        assertThat(result).isEqualTo(cours);
        verify(coursRepository).save(cours);
    }

    @Test
    @DisplayName("update() doit mettre à jour un cours existant")
    void shouldUpdateExistingCours() {
        Cours existing = new Cours();
        existing.setId(1L);
        existing.setCodeCours("OLD101");
        existing.setIntituleCours("Ancien cours");

        // nouveaux champs
        Cours dto = new Cours();
        dto.setCodeCours("NEW101");
        dto.setIntituleCours("Nouveau cours");

        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");

        Set<Eleve> eleves = new HashSet<>();
        eleves.add(new Eleve());

        dto.setFiliere(filiere);
        dto.setEleves(eleves);

        when(coursRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(coursRepository.save(existing)).thenReturn(existing);

        Cours result = coursService.update(1L, dto);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getCodeCours()).isEqualTo("NEW101");
        assertThat(result.getIntituleCours()).isEqualTo("Nouveau cours");
        assertThat(result.getFiliere()).isEqualTo(filiere);
        assertThat(result.getEleves()).containsExactlyElementsOf(eleves);

        verify(coursRepository).findById(1L);
        verify(coursRepository).save(existing);
    }

    @Test
    @DisplayName("update() doit retourner null quand le cours n'existe pas")
    void shouldReturnNullWhenUpdatingNonExistingCours() {
        Cours dto = new Cours();
        dto.setCodeCours("NEW101");
        dto.setIntituleCours("Nouveau cours");

        when(coursRepository.findById(99L)).thenReturn(Optional.empty());

        Cours result = coursService.update(99L, dto);

        assertThat(result).isNull();
        verify(coursRepository).findById(99L);
        verify(coursRepository, never()).save(any());
    }

    @Test
    @DisplayName("delete() doit supprimer le cours quand il existe")
    void shouldDeleteExistingCours() {
        Cours existing = new Cours();
        existing.setId(1L);
        existing.setCodeCours("DEL101");
        existing.setIntituleCours("Cours à supprimer");

        when(coursRepository.findById(1L)).thenReturn(Optional.of(existing));

        coursService.delete(1L);

        verify(coursRepository).findById(1L);
        verify(coursRepository).delete(existing);
    }

    @Test
    @DisplayName("delete() ne doit rien faire quand le cours n'existe pas")
    void shouldNotDeleteWhenCoursNotFound() {
        when(coursRepository.findById(99L)).thenReturn(Optional.empty());

        coursService.delete(99L);

        verify(coursRepository).findById(99L);
        verify(coursRepository, never()).delete(any());
    }
}
