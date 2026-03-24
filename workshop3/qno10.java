package workshop3;
class BankAccount {
    private double balance;

    public void setBalance(double b) {
        balance = b;
    }

    public double getBalance() {
        return balance;
    }
}

public class qno10 {
	public static void main(String[] args) {

        BankAccount acc = new BankAccount();

        acc.setBalance(5000);

        System.out.println("Balance: " + acc.getBalance());
    }
}

