package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.FiliereRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereServiceImpl implements FiliereService {
    private FiliereRepository filiereRepository;

    public FiliereServiceImpl(FiliereRepository filiereRepository) {
        this.filiereRepository = filiereRepository;
    }

    @Override
    public List<Filiere> findAll() {
        return filiereRepository.findAll();
    }

    @Override
    public Filiere findById(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }

    @Override
    public List<Eleve> findAllElevesByFiliere(Filiere filiere) {
        return filiere.getEleves();
    }

    @Override
    public List<Eleve> findAllElevesByFiliereId(Long idFiliere) {
        Filiere filiere = filiereRepository.findById(idFiliere)
                .orElseThrow(()-> new RuntimeException("Filiere n'existe pas ou n'est pas encore créée!"));
        return filiere.getEleves();
    }

    @Override
    public List<Cours> findAllByFiliere(Filiere filiere) {
        return filiere.getCours();
    }

    @Override
    public List<Cours> findAllByFiliereId(Long idFiliere) {
        Filiere filiere = filiereRepository.findById(idFiliere)
                .orElseThrow(()-> new RuntimeException("Filiere n'existe pas ou n'est pas encore créée!"));
        return filiere.getCours();
    }

    @Override
    public Filiere save(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    @Override
    public Filiere update(Long id, Filiere filiere) {
        Filiere existingFiliere = findById(id);
        if (existingFiliere == null) {
            return null;
        }
        existingFiliere.setCodeFiliere(filiere.getCodeFiliere());
        existingFiliere.setNomFiliere(filiere.getNomFiliere());
        existingFiliere.setCours(filiere.getCours());
        existingFiliere.setEleves(filiere.getEleves());
        return filiereRepository.save(existingFiliere);
    }

    @Override
    public void delete(Long id) {
        Filiere existingFiliere = findById(id);
        if (existingFiliere == null) {
            return;
        }
        filiereRepository.delete(existingFiliere);
    }
}
