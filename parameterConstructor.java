class Person{
    String name;
    int age;

    Person(String n, int a){
        name=n;
        age=a;
    }
    void display(){
        System.out.println("Person info");
        System.out.println("Name :" + name);
        System.out.println("Age :" + age);

    }
}

public class parameterConstructor{
    public static void main(String[] args) {
        
        Person p = new Person("Rak", 21);
        p.display();
    }
}