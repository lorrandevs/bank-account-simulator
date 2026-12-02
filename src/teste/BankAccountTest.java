package teste;

import dominio.BankAccount;
import java.util.Scanner;

public class BankAccountTest {
    static void main() {
        BankAccount bankAccount = new BankAccount();
        Scanner name = new Scanner(System.in);
        System.out.println("Write your name: ");
        bankAccount.holder = name.nextLine();

        Scanner value = new Scanner(System.in);
        System.out.println("Value deposit: ");
        bankAccount.valueDeposite = value.nextDouble();

        Scanner withdrawValue = new Scanner(System.in);

        boolean withdrew = false;

        bankAccount.depositValue(bankAccount.valueDeposite);

        while (!withdrew){
            System.out.println("Withdraw value: ");
            bankAccount.withdraw = withdrawValue.nextDouble();

            if (bankAccount.withdraw(bankAccount.withdraw)) {
                System.out.println("Withdraw successful!");
                withdrew = true;
            } else {
                System.out.println("Insufficient balance or invalid amount. Try again.");
            }
        }
        bankAccount.checkBalance();


    }
}
