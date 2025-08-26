public class Interface{
    public static void main(String[] args) {
       Animal a = new Fish();
        a.eat();
        a.move();
       Animal A = new Bird();
       A.eat();
       A.move(); 
    }

}

interface Animal{
    public void eat();
    public void move();
}

class Bird implements Animal{
    public void eat(){
        System.out.println("Bird is eating");
    }
    public void move(){
        System.out.println("Bird is moving");
    }
}

class Fish implements Animal{
    public void eat(){
        System.out.println("Fish is eating");
    }
    public void move(){
        System.out.println("Fish is moving");
    }
}

