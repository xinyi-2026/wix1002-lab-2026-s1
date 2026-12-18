package l8q2;

public class BankAccountTester {
    public static void main(String[] args){
        BankAccount b = new BankAccount("Nur Aina", "040506-14-1234", 500);
        b.deposit(250.50);
        b.withdraws(250.50);
        b.displayAll();
    }
}
