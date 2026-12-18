package l8q7;

public class Money{
    
    private static final int[] VALUES = {10000, 5000, 1000, 500, 100, 50, 20, 10, 5};
    private static final String[] NAMES = {"RM100", "RM50", "RM10", "RM5", "RM1","50 sen", "20 sen", "10 sen", "5 sen"};
    private int sen;
    
    public Money(double amount){
        sen = round((int)(amount * 100));
    }
    
    public static int round(int amount){
        int last = amount % 10;
        int base = amount - last;
        
        if(last <= 2){
            return base;
        } else if(last <= 7){
            return base + 5;
        } else {
            return base + 10;
        }
    }
    
    public double getAmount(){
        return (double)sen / 100;
    }
    
    public Money add(Money other){
        return new Money((sen + other.sen) / 100.00);
    }
    
    public Money subtract(Money other){
        return new Money((sen - other.sen) / 100.00);
    }
    
    public void display() {
        System.out.printf("RM %.2f:", getAmount());
        int left = sen;
        for (int i = 0; i < VALUES.length; i++) {
            int count = left / VALUES[i];
            left %= VALUES[i];
            if (count > 0) {
                System.out.print("  " + NAMES[i] + " x " + count);
            }
        }
        System.out.println();
    }
}