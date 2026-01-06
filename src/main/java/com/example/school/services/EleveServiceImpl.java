package com.example.school.services;

import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import com.example.school.repositories.EleveRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EleveServiceImpl implements EleveService {
    private EleveRepository eleveRepository;

    public EleveServiceImpl(EleveRepository eleveRepository) {
        this.eleveRepository = eleveRepository;
    }
    @Override
    public List<Eleve> findAll() {
        return eleveRepository.findAll();
    }

    @Override
    public Eleve findById(Long id) {
        return eleveRepository.findById(id).orElse(null);
    }

    @Override
    public Eleve save(Eleve eleve) {
        return eleveRepository.save(eleve);
    }

    @Override
    public Eleve update(Long id, Eleve eleve) {
        Eleve existingEleve = findById(id);
        if (existingEleve == null) {
            return null;
        }
        existingEleve.setNomEleve(eleve.getNomEleve());
        existingEleve.setPrenomEleve(eleve.getPrenomEleve());
        existingEleve.setCoursSuivis(eleve.getCoursSuivis());
        existingEleve.setFiliere(eleve.getFiliere());
        existingEleve.setDossierAdministratif(eleve.getDossierAdministratif());
        return eleveRepository.save(existingEleve);
    }

    @Override
    public void delete(Long id) {
        Eleve existingEleve = findById(id);
        if (existingEleve == null) {
            return;
        }
        eleveRepository.delete(existingEleve);
    }

    public Eleve createEleve(Eleve eleve) {
        Eleve newEleve = save(eleve);

        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setDateCreation(LocalDateTime.now());

        int year = LocalDateTime.now().getYear();

        // Générer le numeroInscription du dossier sous la forme :
        //      FILIERE-ANNEE-ID
        //      (exemple:INFO-2025-12).
        dossier.setNumeroInscription(newEleve.getFiliere().getCodeFiliere() + "-"
                + year + "-" + newEleve.getId());

        newEleve.setDossierAdministratif(dossier);
        return save(newEleve);
    }
}
