package l8q6;

public class BurgerStallTest {
    public static void main(String[] args){
        BurgerStall s1 = new BurgerStall("B01");
        BurgerStall s2 = new BurgerStall("B02");
        BurgerStall s3 = new BurgerStall("B03");
        s1.sold(12);
        s2.sold(7);
        s3.sold(20);
        s1.display();
        s2.display();
        s3.display();
        System.out.println("All stalls: " + BurgerStall.getTotalSales() + " burgers");
    }
}
