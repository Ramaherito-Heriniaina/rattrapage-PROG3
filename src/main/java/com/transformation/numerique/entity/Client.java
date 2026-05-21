package com.transformation.numerique.entity;

public class Client {
    private int id;
    private String raisonSociale;
    private String nif;
    private String secteurActivite;
    private String adresse;
    private String contactNom;
    private String contactTelephone;
    private String contactEmail;

    public Client() {}

    public Client(int id, String raisonSociale, String nif, String secteurActivite, String adresse, String contactNom, String contactTelephone, String contactEmail) {
        this.id = id;
        this.raisonSociale = raisonSociale;
        this.nif = nif;
        this.secteurActivite = secteurActivite;
        this.adresse = adresse;
        this.contactNom = contactNom;
        this.contactTelephone = contactTelephone;
        this.contactEmail = contactEmail;
    }

    public Client(String s, String bniMadagascar, String banque, String s1) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRaisonSociale() {
        return raisonSociale;
    }

    public void setRaisonSociale(String raisonSociale) {
        this.raisonSociale = raisonSociale;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getSecteurActivite() {
        return secteurActivite;
    }

    public void setSecteurActivite(String secteurActivite) {
        this.secteurActivite = secteurActivite;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getContactNom() {
        return contactNom;
    }

    public void setContactNom(String contactNom) {
        this.contactNom = contactNom;
    }

    public String getContactTelephone() {
        return contactTelephone;
    }

    public void setContactTelephone(String contactTelephone) {
        this.contactTelephone = contactTelephone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
}
