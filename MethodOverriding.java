abstract class Parent{
    protected String surname = "Awaradi";

    abstract void display();
}
class Child extends Parent{
    String name = "Rakshita";
       
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Surname: " + surname );
    }
}
public class MethodOverriding{
    public static void main(String[] args) {
        Child c = new Child();
        c.display();
    }
}