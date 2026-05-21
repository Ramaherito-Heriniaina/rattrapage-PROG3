package com.transformation.numerique.entity;

public class Client {

    private String id;
    private String raisonSociale;
    private String secteur;
    private String emailContact;

    public Client() {}

    public Client(String id, String raisonSociale, String secteur, String emailContact) {
        this.id = id;
        this.raisonSociale = raisonSociale;
        this.secteur = secteur;
        this.emailContact = emailContact;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRaisonSociale() { return raisonSociale; }
    public void setRaisonSociale(String raisonSociale) { this.raisonSociale = raisonSociale; }

    public String getSecteur() { return secteur; }
    public void setSecteur(String secteur) { this.secteur = secteur; }

    public String getEmailContact() { return emailContact; }
    public void setEmailContact(String emailContact) { this.emailContact = emailContact; }
}