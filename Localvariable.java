class ECU{
    int EcuID;
    int engineSpeed;
}
public class Localvariable {
    public static void main (String[] args){
        ECU e = new ECU();
        e.EcuID = 5;
        e.engineSpeed = 101;
        System.out.println(e.EcuID);
        System.out.println(e.engineSpeed);
    }
    
}
