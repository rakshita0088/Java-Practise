public class Abstract{
    public static void main(String[] args) {
        Bike b = new Bike();
        b.start();
    }
}

abstract class Vehical{
    public abstract void start();
}

class Car extends Vehical{
    public void start(){
        System.out.println("Car is starting");
    }
}

class Bike extends Vehical{
    public void start(){
        System.out.println("Bike is starting");
    }
}

