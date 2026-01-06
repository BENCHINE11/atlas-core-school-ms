package com.example.school.services;

import com.example.school.entities.DossierAdministratif;
import com.example.school.repositories.DossierAdministratifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DossierServiceImpl implements DossierService {
    private DossierAdministratifRepository dossierRepository;

    public DossierServiceImpl(DossierAdministratifRepository dossierRepository) {
        this.dossierRepository = dossierRepository;
    }

    @Override
    public List<DossierAdministratif> findAll() {
        return dossierRepository.findAll();
    }

    @Override
    public DossierAdministratif findById(Long id) {
        return dossierRepository.findById(id).orElse(null);
    }

    @Override
    public DossierAdministratif save(DossierAdministratif dossierAdministratif) {
        return dossierRepository.save(dossierAdministratif);
    }

    @Override
    public DossierAdministratif update(Long id, DossierAdministratif dossierAdministratif) {
        DossierAdministratif existingDossier = findById(id);
        if (existingDossier == null) {
            return null;
        }
        existingDossier.setNumeroInscription(dossierAdministratif.getNumeroInscription());
        existingDossier.setDateCreation(dossierAdministratif.getDateCreation());
        return dossierRepository.save(existingDossier);
    }

    @Override
    public void delete(Long id) {
        DossierAdministratif existingDossier = findById(id);
        if (existingDossier == null) {
            return;
        }
        dossierRepository.delete(existingDossier);
    }
}
