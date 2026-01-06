package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.repositories.CoursRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursServiceImpl implements CoursService {
    private CoursRepository coursRepository;

    public CoursServiceImpl(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public List<Cours> findAll() {
        return coursRepository.findAll();
    }

    @Override
    public Cours findById(Long id) {
        return coursRepository.findById(id).orElse(null);
    }

    @Override
    public Cours save(Cours cours) {
        return coursRepository.save(cours);
    }

    @Override
    public Cours update(Long id, Cours cours) {
        Cours existingCours = findById(id);

        if (existingCours == null) {
            return null;
        }
        existingCours.setCodeCours(cours.getCodeCours());
        existingCours.setIntituleCours(cours.getIntituleCours());
        existingCours.setEleves(cours.getEleves());
        existingCours.setFiliere(cours.getFiliere());
        return coursRepository.save(existingCours);
    }

    @Override
    public void delete(Long id) {
        Cours existingCours = findById(id);
        if (existingCours == null) {
            return;
        }
        coursRepository.delete(existingCours);
    }
}
