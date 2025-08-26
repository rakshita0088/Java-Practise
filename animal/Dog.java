// File: animals/Animal.java
package animal;

class Animal {
    int age = 5;
    public String species = "Dog";
}

class Mammal extends Animal{
    public int b = 4;
    void display(){
        // System.out.println("animal: " + a);
        System.out.println("mammal: " + b);
    }
}
public class Dog extends Mammal{
    int c = 6;
    public void display(){
        // System.out.println("animal: " + a);
        System.out.println("mammal: " + b);
        System.out.println("dog: " + c);
        System.out.println("age: " + age);
    }
}
