package workshop3;
class BankAccount {
    double balance;

    void depositMoney(double amount) {
        balance += amount;
        System.out.println("After deposit: " + balance);
    }

    void withdrawMoney(double amount) {
        balance -= amount;
        System.out.println("After withdrawal: " + balance);
    }
}

public class qno5 {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.balance = 5000;

        acc.depositMoney(1000);
        acc.withdrawMoney(500);
    }
}