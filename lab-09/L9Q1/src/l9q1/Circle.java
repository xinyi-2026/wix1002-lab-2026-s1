package l9q1;

import java.util.Scanner;

public class Circle extends Shape{
    
    private double diameter;
    
    public Circle(){
        super("Circle");
    }
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Circle diameter: ");
        sc.nextDouble();
    }
    
    public void compute(){
        setPerimeter(2 * Math.PI * (diameter/2));
        setArea(Math.PI * (diameter/2));
    }
}
