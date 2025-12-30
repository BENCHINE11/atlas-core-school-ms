package com.example.school.repositories;

import com.example.school.entities.Filiere;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class FiliereRepositoryTest {

    @Autowired
    public FiliereRepository filiereRepository;

    @Test
    void shoudGetAllFilieres() {
        //Arrange (INSERER LES DONNES DANS LA BDD) :
        //          assuré à travers resources/data.sql
        //Act
        List<Filiere> filieres = filiereRepository.findAll();

        //Assert
        assertEquals(6, filieres.size());
        assertEquals("GINF", filieres.get(0).getCodeFiliere());
    }

    @Test
    void shoudGetFiliereById() {
        Filiere filiere = filiereRepository.findById(1L).get();

        assertEquals("GINF", filiere.getCodeFiliere());
        assertEquals("Génie Informatique", filiere.getNomFiliere());
    }

    @Test
    void shouldSaveFiliere() {
        Filiere filiere = new Filiere();
        filiere.setCodeFiliere("GINF");
        filiere.setNomFiliere("Génie Informatique");
        Filiere savedFiliere = filiereRepository.save(filiere);

        assertNotNull(savedFiliere.getId());
        assertEquals("GINF", savedFiliere.getCodeFiliere());
        assertEquals("Génie Informatique", savedFiliere.getNomFiliere());
    }

    @Test
    void shouldUpdateFiliere() {
        Filiere filiere = filiereRepository.findById(1L).get();
        filiere.setCodeFiliere("GC");
        filiere.setNomFiliere("Génie Civil");
        Filiere updatedFiliere = filiereRepository.save(filiere);

        assertEquals("GC", updatedFiliere.getCodeFiliere());
        assertEquals("Génie Civil",  updatedFiliere.getNomFiliere());
    }

    @Test
    void shouldDeleteFiliere() {
        filiereRepository.deleteById(3L);

        Optional<Filiere> filiere = filiereRepository.findById(3L);

        assertFalse(filiere.isPresent());
    }
}