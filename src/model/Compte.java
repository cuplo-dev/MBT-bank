package model;

import exceptions.FondsInsuffisantsException;

public class Compte {

    private String numeroCompte;
    private Client titulaire;
    private double solde;

    public Compte(String numeroCompte, Client titulaire, double solde) {
        this.numeroCompte = numeroCompte;
        this.titulaire = titulaire;
        this.solde = solde;

    }

    public double getSolde() {
        return solde;
    }

    /**
     * Effectue un dépôt sur le compte.
     * 
     * @param montant le montant à déposer (doit être positif).
     */
    public void depot(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            throw new IllegalArgumentException("Le montant du dépôt doit être positif.");
        }
    }

    /**
     * Effectue un retrait sur le compte.
     * 
     * @param montant le montant à retirer (doit être positif et inférieur ou égal
     *                au solde).
     */
    public void retrait(double montant) throws FondsInsuffisantsException {
        if (montant > 0 && montant <= solde) {
            solde -= montant;
        } else {
            throw new IllegalArgumentException(
                    "Le montant du retrait doit être positif et inférieur ou égal au solde.");
        }
    }

}
