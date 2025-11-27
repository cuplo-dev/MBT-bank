package model;

import java.util.ArrayList;

/*
Classe représentant un client de la banque
*/

public class Client {

    private String nom;
    private String prenom;
    private ArrayList<Compte> comptes = new ArrayList<Compte>(); // Les comptes du client
    // A ajouter plus tard :

    // Livrets d'épargne , depenses/revenus a venir , etc.

    public Client(String nom, String prenom, float solde) {
        this.nom = nom;
        this.prenom = prenom;
        this.comptes.add(new Compte("0001", this, 0));
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String toString() {

        return this.nom + " " + this.prenom;
    }

}
