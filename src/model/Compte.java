package model;

public class Compte {

    private String numeroCompte;
    private Client titulaire;
    private float solde;

    public Compte(String numeroCompte, Client titulaire, float solde) {
        this.numeroCompte = numeroCompte;
        this.titulaire = titulaire;
        this.solde = solde;

    }

    public float getSolde() {
        return solde;
    }

    public void setSolde(float solde) {
        this.solde = solde;
    }

    public void addSolde(float montant) {
        this.solde += montant;
    }

}
