package l8q7;

public class MoneyTest {
    public static void main(String[] args) {
        Money a = new Money(188.88);
        Money b = new Money(57.32);
        a.display();
        b.display();
        a.add(b).display();
        a.subtract(b).display();
    }
}