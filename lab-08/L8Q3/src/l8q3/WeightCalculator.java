package l8q3;

import java.util.Scanner;

public class WeightCalculator{
    private int age;
    private double height;
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Age: ");
        age = sc.nextInt();
        System.out.print("Height (cm): ");
        height = sc.nextDouble();
    }
    
    public double recommendWeight(int age, double height){
        return (height - 100 + age / 10.0)* 0.9;
    }
    
    public void display(){
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " cm");
        System.out.println("Recommend Height: " + recommendWeight(age, height));
    }
}