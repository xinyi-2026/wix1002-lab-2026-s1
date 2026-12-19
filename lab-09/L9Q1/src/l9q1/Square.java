package l9q1;

import java.util.Scanner;

public class Square extends Shape{
    
    private double length;
    
    public Square(){
        super("Square");
    }
    
    public void input(){
        Scanner sc= new Scanner(System.in);
        
        System.out.print("Square side length: ");
        length = sc.nextDouble();
    }
    
    public void compute(){
        setPerimeter(4 * length);
        setArea(length * length);
    }
    
}
