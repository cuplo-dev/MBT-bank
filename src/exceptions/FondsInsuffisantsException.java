package exceptions;

public class FondsInsuffisantsException extends Exception {

    // Vous pouvez stocker le solde actuel et le montant demandé dans l'exception
    private double soldeActuel;
    private double montantDemande;

    public FondsInsuffisantsException(String message, double soldeActuel, double montantDemande) {
        super(message);
        this.soldeActuel = soldeActuel;
        this.montantDemande = montantDemande;
    }

    public double getSoldeActuel() {
        return soldeActuel;
    }

    public double getMontantDemande() {
        return montantDemande;
    }
}
