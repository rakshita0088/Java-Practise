abstract class Shape{
    abstract void calculateArea();
    public void display(){
        System.out.println("Display Area");
    }
}

class Rectangle extends Shape{
    void calculateArea(){
        System.out.println("Display Area of Rectangle");
    }
}


public class Abstraction{
    public static void main(String[] args) {
        Shape s = new Rectangle();
        s.calculateArea();
        s.display();
    }
}