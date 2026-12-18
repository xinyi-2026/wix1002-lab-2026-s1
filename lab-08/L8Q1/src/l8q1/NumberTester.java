package l8q1;

public class NumberTester {
    public static void main(String[] args){
        Number a = new Number();          // 10 random integers from 0 to 100
        Number b = new Number(5);         // 5 random integers from 0 to 100
        Number c = new Number(4, 50); 
        
        System.out.println("------ a ------");
        a.displayAll();
        System.out.println("------ b ------");
        b.displayAll();
        System.out.println("------ c ------");
        c.displayAll();
    }
}
