package com.example.school.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity(name = "cours")
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String codeCours;

    @Column(nullable = false)
    private String intituleCours;

    @ManyToMany(mappedBy = "coursSuivis")
    private Set<Eleve> eleves = new HashSet<>();

    @ManyToOne
    private Filiere filiere;

    public Cours(Long id, String codeCours, String intituleCours, Set<Eleve> eleves, Filiere filiere) {
        this.id = id;
        this.codeCours = codeCours;
        this.intituleCours = intituleCours;
        this.eleves = eleves;
        this.filiere = filiere;
    }

    public Cours() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodeCours() {
        return codeCours;
    }

    public void setCodeCours(String codeCours) {
        this.codeCours = codeCours;
    }

    public String getIntituleCours() {
        return intituleCours;
    }

    public void setIntituleCours(String intituleCours) {
        this.intituleCours = intituleCours;
    }

    public Set<Eleve> getEleves() {
        return eleves;
    }

    public void setEleves(Set<Eleve> eleves) {
        this.eleves = eleves;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }
}
