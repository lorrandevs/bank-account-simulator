package dominio;

public class BankAccount {


    double  bankBalance;

    public String holder;
    public double valueDeposite;
    public double withdraw;


    public void depositValue(double amount){
        if (amount > 0){
            bankBalance = bankBalance + amount;
        }else {
            System.out.println("Value Invalid");
        }

    }

    public boolean withdraw(double amount) {
        if (amount >0 && amount <= bankBalance){
            bankBalance = bankBalance - amount;
            return  true;
        } else {
            return false;
        }

    }

    public void checkBalance(){
        System.out.println("Hello: " +holder);
        System.out.println("You deposited:  " +valueDeposite);
        System.out.println("You withdraw: " +withdraw);
        System.out.println("Now you have: " +bankBalance);


    }
}

