package com.dinarzen.models;

import java.util.Date;

/**
 * Classe de base pour tous les utilisateurs du système DinarZen.
 * Classe commune — partagée par Etudiant et Administrateur.
 */
public abstract class Utilisateur {

    // ===== CHAMPS PRIVÉS =====
    private int id;
    private String nom;
    private String email;
    private String motDePasse;
    private Date dateInscription;

    // ===== CONSTRUCTEUR VIDE =====
    public Utilisateur() {
        this.dateInscription = new Date();
    }

    // ===== CONSTRUCTEUR COMPLET =====
    public Utilisateur(int id, String nom, String email, String motDePasse) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
        this.dateInscription = new Date();
    }

    // ===== MÉTHODES MÉTIER =====

    /**
     * Vérifie les identifiants de connexion.
     * @param email l'email saisi
     * @param motDePasse le mot de passe saisi
     * @return true si les identifiants sont corrects
     */
    public boolean seConnecter(String email, String motDePasse) {
        return this.email.equals(email) && this.motDePasse.equals(motDePasse);
    }

    /**
     * Déconnecte l'utilisateur.
     */
    public void seDeconnecter() {
        System.out.println("Au revoir, " + this.nom + " !");
    }

    /**
     * Affiche les détails de l'utilisateur.
     */
    public void afficherDetails() {
        System.out.println("Utilisateur : " + nom + " | Email : " + email);
    }

    // ===== GETTERS / SETTERS =====
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

    public Date getDateInscription() { return dateInscription; }
    public void setDateInscription(Date dateInscription) { this.dateInscription = dateInscription; }

    @Override
    public String toString() {
        return "Utilisateur{id=" + id + ", nom='" + nom + "', email='" + email + "'}";
    }
}
