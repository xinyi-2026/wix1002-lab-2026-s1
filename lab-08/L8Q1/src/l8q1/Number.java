package l8q1;

import java.util.Random;

public class Number{
    
    private int[] num;
    private static final Random GENERATOR = new Random();
    
    public Number(){
        randomNum(10, 100);
    }
    
    public Number(int count){
        randomNum(count, 100);
    }
    
    public Number(int count, int max){
        randomNum(count, max);
    }
    
    private void randomNum(int count, int max){
        num = new int[count];
        
        for(int i = 0; i < count; i++){
            num[i] = GENERATOR.nextInt(max+1);
        }
    }
    
    public void displayNumber(){
        System.out.print("All number: ");
        
        for(int i = 0; i < num.length; i++){
            System.out.print(num[i] + " ");
        }
    }
    
    public void displayEven(){
        System.out.print("Even number: ");
        
        for(int i = 0; i < num.length; i++){
            if(num[i] % 2 == 0){
                System.out.print(num[i] + " ");
            }
        }
    }
    
    private boolean isPrime(int n){
        if(n < 2){
            return false;
        }
        
        for(int  i = 2; i*i <= n; i++){
            if(n % i == 0){
                return false;
            }
        }
        
        return true;
    }
    
    
    public void displayPrime(){
        System.out.print("Prime number: ");
        
        for(int i = 0; i < num.length; i++){
            if(isPrime(num[i])){
                System.out.print(num[i] + " ");
            }
        }   
    }
    
    public int getMax(){
        int max = num[0];
        
        for(int i = 1; i < num.length; i++){
            if(num[i] > max){
                max = num[i];
            }
        }
        
        return max;
        
    }
    
    public int getMin(){
        int min = num[0];
        
        for(int i = 1; i < num.length; i++){
            if(num[i] < min){
                min = num[i];
            }
        }
        
        return min;
    }
    
    public double getAverage(){
        int sum = 0;
        
        for(int i = 0; i < num.length; i++){
            sum += num[i];
        }
        
        double avg = (double)sum / num.length;
        return avg;
    }
    
    public void displaySquare(){
        System.out.print("Square numbers: ");
        
        for(int i = 0; i < num.length; i++){
            int root = (int) Math.sqrt(num[i]);
            
            if(root * root == num[i]){
                System.out.print(num[i] + " ");
            }
        }
    }
    
    public void displayAll(){
        displayNumber();
        System.out.println();
        displayEven();
        System.out.println();
        displayPrime();
        System.out.println();
        displaySquare();
        System.out.println();
        System.out.println("Maximum: " + getMax());
        System.out.println("Minimum: " + getMin());
        System.out.printf("Average: %.2f%n", getAverage());
    }
}