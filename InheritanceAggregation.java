class Engine{
    int transferFuel;

    void display(){
        System.out.println("Fuel Transfered ");
    }
}

 class Car{
    Engine engine;
    int windows;

        Car(int w, Engine engine){
            windows=w;
            this.engine=engine;
        }

        void start(){
            System.out.println("Car Started");
            engine.display();
        }
}

public class InheritanceAggregation{
    public static void main(String[] args) {
        Engine e = new Engine();
        e.transferFuel=150;
        Car c = new Car(4,e);
        c.start();
        System.out.println("Fuel Transfered: "+ e.transferFuel);
        System.out.println("Car has Windows: " + c.windows);
    }
}
