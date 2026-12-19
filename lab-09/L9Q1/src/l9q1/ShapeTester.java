package l9q1;

public class ShapeTester {
    public static void main(String[] args){

        Rectangle r = new Rectangle();
        r.input();
        r.compute();

        Square s = new Square();
        s.input();
        s.compute();
        
        Circle c = new Circle();
        c.input();
        c.compute();
        
        System.out.println();
        r.display();
        s.display();
        c.display();
    }
}
