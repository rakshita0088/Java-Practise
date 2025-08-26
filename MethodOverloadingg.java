class Abc{
    void print(int a){
        System.out.println("Display a ");
    }

    void print(double b, double c){
        System.out.println("Display b and c");
    }

    void print(int p, int q){
        System.out.println("Display p and q");
        
    }
}

public class MethodOverloadingg{
    public static void main(String[] args) {
        Abc D = new Abc();
        D.print(50);
        D.print(89.9, 77.9);
        D.print(25, 30);
    }
}