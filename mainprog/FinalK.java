
public class FinalK{
    public static void main(String[] args) {
        Plane p  = new Jet();
        p.fly();
        p = new Plane();
        p.fly();
    }
}

class Plane{
    final void fly(){
        System.out.println("Plane is flying");

    }
}
class Jet extends Plane{  // if we use final keyword we cannot override
    // void fly(){
    //     System.out.println("Jet is flying");
    // }
}

