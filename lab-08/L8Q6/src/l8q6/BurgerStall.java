package l8q6;

public class BurgerStall{
    
    private String id;
    private int sales;
    private static int totalSales = 0;
    
    public BurgerStall(String id){
        this.id = null;
        sales = 0;
    }
    
    public void sold(int burger){
        if(burger > 0){
            sales += burger;
            totalSales += burger;
        }
    }
    
    public String getID(){
        return id;
    }
    
    public int getSales(){
        return sales;
    }
    
    public static int getTotalSales(){
        return totalSales;
    }
    
    public void display() {
        System.out.println("Stall " + id + ": " + sales + " burgers");
    }
}