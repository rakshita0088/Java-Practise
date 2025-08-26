class Addition{
    void add(int x,long y){
      long z= x+y;
        System.out.println("z = " + z);
        System.out.println("First method");
    }
    void add(double x, double y){
        double z= x+y;
        System.out.println("z = " + z);
        System.out.println("second method");
    }
}
public class methodoverloading{
    public static void main(String[] args) {
        Addition a = new Addition();
        a.add(10,50);
    }
}