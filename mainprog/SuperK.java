class Parent{
    String name;
    int age;

    Parent(String name, int age) {
        this.name=name;
        this.age=age;
    }

    void display(){
        System.out.println("Display Parent Info");
    }
}
class Child extends Parent{
    String name1;
    int age1;
    
    Child(String namee,int agee){
        super(namee, agee); 
        name1=namee;
        age1=agee;
    }

     void display(){
        super.display();
       System.out.println("Display Child Info");
    }
}

public class SuperK{
    public static void main(String[] args) {
        Child c= new Child("Shreyash",5);
        c.display();
        System.out.println("Name: "+ c.name);
        System.out.println("Age: "+ c.age);

    }

}
