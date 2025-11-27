package model;

public class CompteEpargne extends Compte {

    private String numeroCompte;
    private Client titulaire;
    private double solde;
    private double tauxInteret;

    public CompteEpargne(String numeroCompte, Client titulaire, double solde, double tauxInteret) {
        super(numeroCompte, titulaire, solde);
        this.tauxInteret = tauxInteret;
    }

    /**
     * Applique les intérêts au solde du compte épargne.
     */
    public void appliquerInterets() {
        double interets = getSolde() * tauxInteret / 100;
        depot(interets);
        System.out.println("Intérêts de " + interets + "€ appliqués. Nouveau solde : " + getSolde() + "€");
    }

}
