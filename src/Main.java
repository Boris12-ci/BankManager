//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        // Création d'un compte courant
        CheckingAccount checking = new CheckingAccount(
                "CC-001", 50000, 10000
        );

        // Création d'un compte épargne
        SavingsAccount savings = new SavingsAccount(
                "SA-002", 150000, 0.05
        );

        // Création d'un certificat de dépôt
        COD cod = new COD(
                "CD-003", 200000, 12
        );

        // Accès aux attributs hérités
        System.out.println("Compte courant : " + checking.account +
                " | Solde : " + checking.balance);

        System.out.println("Compte épargne : " + savings.account +
                " | Solde : " + savings.balance);

        System.out.println("Certificat de dépôt : " + cod.account +
                " | Solde : " + cod.balance);
    }
}