
// program that demonstrates the use of local, instance, and static variables.


public class Variable {
    int a = 10;  // Instance Variable
    static int b = 20;  // Static Variable
    
    void display(){
        int c = 30;  // Local Variable

        System.out.println("Instance no: " + a);
        System.out.println("Static no: " + b);
        System.out.println("Local no: " + c);
        System.out.println(" ");
    }
    public static void main (String[] args){
        Variable v = new Variable();
        v.display();
       
        Variable.b = 50; // Update Static Variable
        
        Variable v1 = new Variable();
        v1.a = 15;
        v1.display();
        v.display();
    }
    
}
