package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;

import java.util.List;

public interface FiliereService {
    List<Filiere> findAll();
    Filiere findById(Long id);
    Filiere save(Filiere filiere);
    Filiere update(Long id, Filiere filiere);
    void delete(Long id);
    List<Eleve> findAllElevesByFiliere(Filiere filiere);
    List<Eleve> findAllElevesByFiliereId(Long idFiliere);

    List<Cours> findAllByFiliere(Filiere filiere);
    List<Cours> findAllByFiliereId(Long idfiliere);
}
