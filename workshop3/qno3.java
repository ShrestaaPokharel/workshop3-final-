package workshop3;
class BankAccount {
    int accountNumber;
    double balance;
    String accountHolderName;
    String accountHolderAddress;
}
public class qno3 {
	public static void main(String[] args) {
        BankAccount obj = new BankAccount();

        obj.accountNumber = 12345;
        obj.balance = 5000;
        obj.accountHolderName = "Arshi";
        obj.accountHolderAddress = "Jorpati";

        System.out.println(obj.accountHolderName);
        System.out.println(obj.balance);
        System.out.println(obj.accountNumber);
        System.out.println(obj.accountHolderAddress);
    }

}
