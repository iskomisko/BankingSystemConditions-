import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(100);
        CheckingAccount checking = new CheckingAccount(100);

        savings.withdraw(150);
        checking.withdraw(150);

        System.out.println("Savings balance: " + savings.getBalance());
        System.out.println("Checking balance: " + checking.getBalance());

    }
}
