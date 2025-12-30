package com.example.school.services;

import com.example.school.entities.Cours;

import java.util.List;

public interface CoursService {
    List<Cours> findAll();
    Cours findById(Long id);
    Cours save(Cours cours);
    Cours update(Long id, Cours cours);
    void delete(Long id);
}
