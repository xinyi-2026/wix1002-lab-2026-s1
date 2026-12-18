package l8q5;

import java.util.Random;

public class Game{
    private static final Random DICE = new Random();
    private String name;
    private int position = 0;
    
    public Game(String name){
        this.name = name;
    }
    
    public int move(){
        int roll = DICE.nextInt(6)+1;
        position += roll;
        return position;
    }
    
    public String getName(){
        return name;
    }
    
    public int getPosition(){
        return position;
    }
    
    public boolean isWin(){
        return position >= 100;
    }
}