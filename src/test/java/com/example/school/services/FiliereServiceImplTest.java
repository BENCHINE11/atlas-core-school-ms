package com.example.school.services;

import com.example.school.entities.Filiere;
import com.example.school.repositories.FiliereRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FiliereServiceImplTest {

    @Mock
    private FiliereRepository filiereRepository;

    @InjectMocks
    private FiliereServiceImpl filiereServiceImpl;

    @Test
    void shouldGetAllFilieres() {
        Filiere f1 = new Filiere(1L, "GIL", "Génie Industriel et Logistique", new ArrayList<>(), new ArrayList<>());
        Filiere f2 = new Filiere(2L, "GMSI", "Génie Mécatronique et Systèmes Intelligents", new ArrayList<>(), new ArrayList<>());

        when(filiereRepository.findAll()).thenReturn(List.of(f1, f2));

        List<Filiere> filieres = filiereServiceImpl.findAll();
        assertThat(filieres).hasSize(2).containsExactly(f1, f2);
    }

    @Test
    void shouldGetFiliereById() {
        Filiere f = new Filiere(1L, "GIL", "Génie Industriel et Logistique", new ArrayList<>(), new ArrayList<>());
        when(filiereRepository.findById(1L)).thenReturn(Optional.of(f));

        Filiere filiere =  filiereServiceImpl.findById(1L);

        assertThat(filiere).isEqualTo(f);
    }

    @Test
    void shouldSaveFiliere() {
        Filiere f = new Filiere(1L, "GIL", "Génie Industriel et Logistique", new ArrayList<>(), new ArrayList<>());
        when(filiereRepository.save(f)).thenReturn(f);

        Filiere filiere =  filiereServiceImpl.save(f);

        assertThat(filiere).isEqualTo(f);
    }

    @Test
    void shouldUpdateFiliere() {
        Filiere existingFiliere = new Filiere(1L, "GIL", "Génie Industriel et Logistique", new ArrayList<>(), new ArrayList<>());

        Filiere dto = new Filiere();
        dto.setCodeFiliere("GCYS");
        dto.setNomFiliere("Génie Cyber Sécurité");

        when(filiereRepository.findById(1L)).thenReturn(Optional.of(existingFiliere));
        when(filiereRepository.save(existingFiliere)).thenReturn(existingFiliere);

        Filiere updatedFiliere = filiereServiceImpl.update(1L, dto); // si tu as une méthode update

        assertThat(updatedFiliere.getId()).isEqualTo(1L);
        assertThat(updatedFiliere.getCodeFiliere()).isEqualTo("GCYS");
        assertThat(updatedFiliere.getNomFiliere()).isEqualTo("Génie Cyber Sécurité");

        verify(filiereRepository).findById(1L);
        verify(filiereRepository).save(existingFiliere);
    }

    @Test
    void shouldDeleteFiliere() {
        Filiere existing = new Filiere(1L, "GIL", "Génie Industriel et Logistique", null, null);
        when(filiereRepository.findById(1L)).thenReturn(Optional.of(existing));

        filiereServiceImpl.delete(1L);

        verify(filiereRepository).findById(1L);
        verify(filiereRepository).delete(existing);
    }
}