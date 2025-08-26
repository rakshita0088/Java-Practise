class Calculator{
    void add(int x, int y){
        int z=x+y;
        System.out.println("x+y: " + z);
    }
    void add(int a, int b, int c){
        int d=a+b+c;
        System.out.println("a+b+c: " + d);
    }
    void add(double p, double q){
        double r=p+q;
        System.out.println("p+q: " + r);
    }
}
public class MethodOverloading{
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(10,20);
        c.add(50,60,70);
        c.add(89.8,99.8);
    }
}