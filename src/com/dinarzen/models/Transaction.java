package com.dinarzen.models;

import java.util.Date;

/**
 * Classe abstraite représentant une transaction financière.
 * Classe commune — partagée par Depense et Revenu.
 * Responsable : Yahyaoui Mohamed Bilel
 */
public abstract class Transaction {

    // ===== CHAMPS PRIVÉS =====
    private int id;
    private double montant;
    private Date date;
    private String description;

    // ===== CONSTRUCTEUR VIDE =====
    public Transaction() {
        this.date = new Date();
    }

    // ===== CONSTRUCTEUR COMPLET =====
    public Transaction(int id, double montant, Date date, String description) {
        this.id = id;
        this.montant = montant;
        this.date = date;
        this.description = description;
    }

    // ===== MÉTHODES MÉTIER =====

    /**
     * Affiche les détails de la transaction.
     */
    public void afficherDetails() {
        System.out.println("Transaction #" + id
            + " | Montant : " + montant + " DT"
            + " | Description : " + description
            + " | Date : " + date);
    }

    // ===== GETTERS / SETTERS =====
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Transaction{id=" + id + ", montant=" + montant + " DT, description='" + description + "'}";
    }
}
