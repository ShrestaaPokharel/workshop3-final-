package workshop3;
class BankAccount {
    double balance;

    BankAccount(double b) {
        balance = b;
    }

    double getBalance() {
        return balance;
    }
}

class Customer {
    private int customerId;
    private String name;
    private BankAccount account;

    Customer(int id, String n, BankAccount acc) {
        customerId = id;
        name = n;
        account = acc;
    }
    void display() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + account.getBalance());
    }
}

public class qno12 {
	 public static void main(String[] args) {

	        BankAccount acc1 = new BankAccount(5000);
	        BankAccount acc2 = new BankAccount(8000);

	        Customer c1 = new Customer(1, "Ram", acc1);
	        Customer c2 = new Customer(2, "Sita", acc2);

	        c1.display();
	        c2.display();
	    }
}

