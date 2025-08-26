class Car{
    void Start(){
        System.out.println("car started");
    }
    
    void ShiftGear(int g){
        System.out.println("car gear shifted to"  +  g  +  "gear");
        if (g==0){
            Stop();
        }
    }
    void Stop(){
         System.out.println("car stoped");
    }
}
class Driver{
        void Display(){
        System.out.println("driver has the car");
        Car c = new Car();
        c.Start();
        c.ShiftGear(0);
        c.ShiftGear(5);
        c.ShiftGear(0);
        System.out.println("driver had the car with high speed gear");
   }
}
public class method{
    
    public static void main (String[] args){
        Driver d = new Driver();
        d.Display();
    }
}