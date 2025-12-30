package com.example.school.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity(name = "dossier_administratif")
public class DossierAdministratif {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroInscription;

    @Column(nullable = false)
    private LocalDateTime dateCreation;

    public DossierAdministratif(Long id, String numeroInscription, LocalDateTime dateCreation) {
        this.id = id;
        this.numeroInscription = numeroInscription;
        this.dateCreation = dateCreation;
    }

    public DossierAdministratif() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroInscription() {
        return numeroInscription;
    }

    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }
}
