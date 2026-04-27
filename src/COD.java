// Certificat de dépôt héritant de BankAccount
public class COD extends BankAccount {

    int duration; // Durée en mois

    public COD(String account, double balance, int duration) {
        this.account = account;
        this.balance = balance;
        this.duration = duration;
    }
}

