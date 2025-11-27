package model;

import exceptions.FondsInsuffisantsException; // Correction du package

public class CompteCourant extends Compte {

    private String numeroCompte;
    private Client titulaire;
    private double solde;
    private double decouvertAutorise;

    public CompteCourant(String numeroCompte, Client titulaire, double solde, double decouvertAutorise) {
        super(numeroCompte, titulaire, solde);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    public void retrait(double montant) throws FondsInsuffisantsException {

        if (montant <= 0) {
            // IllegalArgumentException est très bien pour les données invalides
            throw new IllegalArgumentException("Le montant du retrait doit être supérieur à zéro.");
        }

        // Le calcul est correct
        double limiteRetrait = this.solde + this.decouvertAutorise;

        if (montant <= limiteRetrait) {
            this.solde -= montant;
            // Conseil : Retirez le System.out.println() et laissez la méthode appelante gérer l'affichage.
            // C'est mieux de séparer la logique métier (le retrait) de l'interface utilisateur (l'affichage).
            // Pour l'instant, c'est acceptable si vous n'avez pas d'interface.
            System.out.println("Retrait de " + montant + "€ effectué. Solde restant : " + this.solde + "€");

        } else {
            String messageErreur = "Opération refusée. Le retrait de "+ montant +"€ dépasse la limite de découvert ("+limiteRetrait+"€).";
                throw new FondsInsuffisantsException(messageErreur, this.solde, montant);
        }
    }
}