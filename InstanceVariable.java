class Sensor{
    int temp;
    float pressure;
}
public class InstanceVariable{
    public static void main(String[] args){
        Sensor s = new Sensor();
        s.temp = 96;
        s.pressure = 101.7f;

        System.out.println("temp is  " + s.temp);
        System.out.println("pressure is  " + s.pressure);
    }
}