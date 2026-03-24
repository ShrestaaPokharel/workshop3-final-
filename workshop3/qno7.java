package workshop3;
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }
}

public class qno7 {
	public static void main(String[] args) {

        BankAccount acc = new BankAccount(101, 5000);

        System.out.println("Account No: " + acc.accountNumber);
        System.out.println("Balance: " + acc.balance);
    }
}
