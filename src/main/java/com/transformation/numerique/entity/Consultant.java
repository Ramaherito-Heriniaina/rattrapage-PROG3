package com.transformation.numerique.entity;

import java.time.LocalDate;

public class Consultant {

    private String id;
    private String nom;
    private String grade;
    private LocalDate dateEmbauche;

    public Consultant() {}

    public Consultant(String id, String nom, String grade, LocalDate dateEmbauche) {
        this.id = id;
        this.nom = nom;
        this.grade = grade;
        this.dateEmbauche = dateEmbauche;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public LocalDate getDateEmbauche() { return dateEmbauche; }
    public void setDateEmbauche(LocalDate dateEmbauche) { this.dateEmbauche = dateEmbauche; }


}