// Classe mère représentant un compte bancaire
public class BankAccount {

    protected String account; // Numéro ou nom du compte
    protected double balance; // Solde du compte

    // Constructeur par défaut
    public BankAccount() {
    }

    // Constructeur avec paramètres
    public BankAccount(String account, double balance) {
        this.account = account;
        this.balance = balance;
    }
}