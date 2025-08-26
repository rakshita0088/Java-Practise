import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
      
        ArrayList<String> fruits = new ArrayList<>();

      
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        System.out.println("Fruits List: " + fruits);

        
        System.out.println("First fruit: " + fruits.get(0)); // index starts at 0
        System.out.println("Second fruit: " + fruits.get(1));

       
        fruits.remove("Mango"); 
        
        System.out.println("After removing 'Mango': " + fruits);

        
        fruits.set(1, "Grapes");
        System.out.println("After updating second fruit: " + fruits);

      
        System.out.println("Total fruits: " + fruits.size());
    }
}
