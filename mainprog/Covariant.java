class Animal {
    Animal Sound() {
        System.out.println("Display Animal Sound");
        return this;
    }
}

class Dog extends Animal {
    @Override
    Dog Sound() {
        System.out.println("Display Dog Sound");
        return this;
    }
}

public class Covariant {
    public static void main(String[] args) {
        Animal a = new Dog();   
        Animal b = a.Sound();   
    }
}
