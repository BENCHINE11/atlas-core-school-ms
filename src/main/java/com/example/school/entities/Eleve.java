package com.example.school.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "eleve")
public class Eleve {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomEleve;
    private String prenomEleve;

    @ManyToOne(optional = false)
    @JoinColumn(name = "filiere_id", nullable = false)
    private Filiere filiere;

    @ManyToMany
    private List<Cours> coursSuivis = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "dossier_id", unique = true)
    private DossierAdministratif dossierAdministratif;

    public Eleve(Long id, String nomEleve, String prenomEleve, Filiere filiere, List<Cours> coursSuivis, DossierAdministratif dossierAdministratif) {
        this.id = id;
        this.nomEleve = nomEleve;
        this.prenomEleve = prenomEleve;
        this.filiere = filiere;
        this.coursSuivis = coursSuivis;
        this.dossierAdministratif = dossierAdministratif;
    }

    public Eleve() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomEleve() {
        return nomEleve;
    }

    public void setNomEleve(String nomEleve) {
        this.nomEleve = nomEleve;
    }

    public String getPrenomEleve() {
        return prenomEleve;
    }

    public void setPrenomEleve(String prenomEleve) {
        this.prenomEleve = prenomEleve;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public List<Cours> getCoursSuivis() {
        return coursSuivis;
    }

    public void setCoursSuivis(List<Cours> coursSuivis) {
        this.coursSuivis = coursSuivis;
    }

    public DossierAdministratif getDossierAdministratif() {
        return dossierAdministratif;
    }

    public void setDossierAdministratif(DossierAdministratif dossierAdministratif) {
        this.dossierAdministratif = dossierAdministratif;
    }
}
