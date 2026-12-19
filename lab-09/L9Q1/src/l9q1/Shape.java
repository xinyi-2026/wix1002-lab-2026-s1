package l9q1;

public class Shape {
    
    private String name;
    private double perimeter;
    private double area;
    
    public Shape(String name){
        this.name = name;
    }
    
    public double getPerimeter(){
        return perimeter;
    }
    
    public double getArea(){
        return area;
    }
    
    public void setPerimeter(double perimeter){
        this.perimeter = perimeter;
    }
    
    public void setArea(double area){
        this.area = area;
    }
    
    public void display(){
        System.out.printf("%s: perimeter %.2f, area %.2f", name, perimeter, area);
        System.out.println();
    }
    
}
