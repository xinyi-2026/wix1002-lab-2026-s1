package l8q4;

import java.util.Scanner;

public class Fraction {
    
    private int numerator;
    private int denominator = 1;
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Numerator: ");
        numerator = sc.nextInt();
        System.out.print("Denominator: ");
        denominator = sc.nextInt();
        
        while(denominator == 0){
            System.out.println("The denominator cannot be 0. Enter it again: ");
            denominator = sc.nextInt();
        }
        
        setDenominator(denominator);
    }
    
    public void setNumerator(int numerator){
        this.numerator = numerator;
    }
    
    public void setDenominator(int denominator){
        if(denominator != 0){
            this.denominator = denominator;
        }
    }
    
    public int getNumerator(){
        return numerator;
    }
    
    public int getDenominator(){
        return denominator;
    }
    
    private static int gcd(int a, int b){
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
    
    public void displayReduced(){
        int lowest = gcd(getNumerator(), getDenominator());
        int n = getNumerator() / lowest;
        int d = getDenominator() / lowest;
        if (d < 0) { 
            n = -n;
            d = -d;
        }
        System.out.println(getNumerator() + "/" + getDenominator() + " in lowest terms: " + n + "/" + d);
    }
    
}
