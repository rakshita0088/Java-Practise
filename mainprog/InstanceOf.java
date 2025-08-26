public class InstanceOf{
    public static void main(String[] args) {
        Parent p = new Child();

        if (p instanceof Child){
        System.out.println("p is an instance of Child");
            
            Child s = (Child) p;
            s.display();
        } else {
            System.out.println("p is NOT an instance of Child");
        }

        // Check base class
        if (p instanceof Parent) {
            System.out.println("p is also an instance of Parent");
        }
    }
}

class Parent{
    void display(){
        System.out.println("Display parent");
    }
}

class Child extends Parent{
    void display(){
        System.out.println("Display child");
    }
}

