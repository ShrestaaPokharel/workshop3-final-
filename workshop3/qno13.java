package workshop3;
class BankAccount {
    int accNo;
    double balance;

    BankAccount() {
        accNo = 0;
        balance = 0;
    }

    BankAccount(int a) {
        accNo = a;
        balance = 0;
    }

    BankAccount(int a, double b) {
        accNo = a;
        balance = b;
    }
}
public class qno13 {
	public static void main(String[] args) {

        BankAccount a1 = new BankAccount();
        BankAccount a2 = new BankAccount(101);
        BankAccount a3 = new BankAccount(102, 5000);

        System.out.println("A3 Balance: " + a3.balance);
    }
}
