package com.example.school.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@Entity(name = "filiere")
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String codeFiliere;

    @NotBlank
    @Column(nullable = false)
    private String nomFiliere;

    @OneToMany(mappedBy = "filiere")
    private List<Eleve> eleves;

    @OneToMany(mappedBy = "filiere")
    private List<Cours> cours;

    public Filiere(Long id, String codeFiliere, String nomFiliere, List<Eleve> eleves, List<Cours> cours) {
        this.id = id;
        this.codeFiliere = codeFiliere;
        this.nomFiliere = nomFiliere;
        this.eleves = eleves;
        this.cours = cours;
    }

    public Filiere() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeFiliere() {
        return codeFiliere;
    }

    public void setCodeFiliere(String codeFiliere) {
        this.codeFiliere = codeFiliere;
    }

    public String getNomFiliere() {
        return nomFiliere;
    }

    public void setNomFiliere(String nomFiliere) {
        this.nomFiliere = nomFiliere;
    }

    public List<Cours> getCours() {
        return cours;
    }

    public void setCours(List<Cours> cours) {
        this.cours = cours;
    }

    public List<Eleve> getEleves() {
        return eleves;
    }

    public void setEleves(List<Eleve> eleves) {
        this.eleves = eleves;
    }
}
