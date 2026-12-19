package l9q1;

import java.util.Scanner;

public class Rectangle extends Shape{
    
    private double width;
    private double length;
    
    public Rectangle(){
        super("Rectangle");
    }
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Rectangle width: ");
        width = sc.nextDouble();
        
        System.out.print("Rectangle length: ");
        length = sc.nextDouble();
    }
    
    public void compute(){
        setPerimeter((2 * width) + (2 * length));
        setArea(width * length);
    }
}
