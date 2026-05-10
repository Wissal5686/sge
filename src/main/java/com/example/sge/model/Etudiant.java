package com.example.sge.model;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String cin;
    private LocalDate dateNaissance;

    @ManyToOne
    private Filiere filiere;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;

    public Etudiant() {}

    public Etudiant(Long id, String nom, String prenom,
                    String email, String cin,
                    LocalDate dateNaissance,
                    Filiere filiere) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.cin = cin;
        this.dateNaissance = dateNaissance;
        this.filiere = filiere;
    }

    public Long getId()                      { return id; }
    public void setId(Long id)               { this.id = id; }
    public String getNom()                   { return nom; }
    public void setNom(String nom)           { this.nom = nom; }
    public String getPrenom()                { return prenom; }
    public void setPrenom(String prenom)     { this.prenom = prenom; }
    public String getEmail()                 { return email; }
    public void setEmail(String email)       { this.email = email; }
    public String getCin()                   { return cin; }
    public void setCin(String cin)           { this.cin = cin; }
    public LocalDate getDateNaissance()      { return dateNaissance; }
    public void setDateNaissance(LocalDate d){ this.dateNaissance = d; }
    public Filiere getFiliere()              { return filiere; }
    public void setFiliere(Filiere filiere)  { this.filiere = filiere; }
}