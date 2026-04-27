// Compte d'épargne héritant de BankAccount
public class SavingsAccount extends BankAccount {

    double interestRate; // Taux d'intérêt

    public SavingsAccount(String account, double balance, double interestRate) {
        this.account = account;
        this.balance = balance;
        this.interestRate = interestRate;
    }
}
