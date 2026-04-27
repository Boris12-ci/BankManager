// Compte courant qui hérite de BankAccount
public class CheckingAccount extends BankAccount {

    double limit; // Découvert autorisé

    public CheckingAccount(String account, double balance, double limit) {
        this.account = account;
        this.balance = balance;
        this.limit = limit;
    }
}
