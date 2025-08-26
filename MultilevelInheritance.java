
class Animal{
    private int a = 2;
    void display(){
        System.out.println("animal: " + a);
    }
}
class Mammal extends Animal{
    protected int b = 4;
    void display(){
        // System.out.println("animal: " + a);
        System.out.println("mammal: " + b);
    }
}
class Dog extends Mammal{
    int c = 6;
    void display(){
        // System.out.println("animal: " + a);
        System.out.println("mammal: " + b);
        System.out.println("dog: " + c);
    }
}
public class MultilevelInheritance{
    public static void main(String[] args) {
        Dog d = new Dog();
        System.out.println("mammal: " + d.b);
        d.display();
    }
}