package com.example.school.services;

import com.example.school.entities.DossierAdministratif;

import java.util.List;

public interface DossierService {
    List<DossierAdministratif> findAll();
    DossierAdministratif findById(Long id);
    DossierAdministratif save(DossierAdministratif dossierAdministratif);
    DossierAdministratif update(Long id, DossierAdministratif dossierAdministratif);
    void delete(Long id);
}
