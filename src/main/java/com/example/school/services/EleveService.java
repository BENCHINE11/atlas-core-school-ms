package com.example.school.services;

import com.example.school.entities.Eleve;

import java.util.List;

public interface EleveService {
    List<Eleve> findAll();
    Eleve findById(Long id);
    Eleve save(Eleve eleve);
    Eleve createEleve(Eleve eleve);
    Eleve update(Long id, Eleve eleve);
    void delete(Long id);
}
