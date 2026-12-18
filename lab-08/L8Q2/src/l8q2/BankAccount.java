package l8q2;

public class BankAccount {
    
    private String name;
    private String idNumber;
    private double balance;
    
    public BankAccount(String name, String idNumber, double deposit){
        this.name = name;
        this.idNumber = idNumber;
        balance = deposit > 0? deposit:0;
    }
    
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Invalid amount");
        } else {
            balance += amount;
            System.out.printf("Deposited RM %.2f%n", amount);
        }
    }
    
    public void withdraws(double amount){
        if(amount < 0){
            System.out.println("Invalid amount");
        } else if(amount > balance){
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.printf("Withdrew RM %.2f%n", amount);
        }
    }
    
    public void displayAll(){
        System.out.printf("%s (%s): current balance RM %.2f%n", name, idNumber, balance);
    }
}
