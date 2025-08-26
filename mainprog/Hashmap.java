import java.util.HashMap;
import java.util.Map;

public class Hashmap {

    public static void main(String[] args) {
        
        HashMap<Integer, String> studentMap = new HashMap<>();

        
        studentMap.put(101, "Rakshita");
        studentMap.put(102, "Shreyash");
        studentMap.put(103, "Aditi");

        
        System.out.println("Student Details:");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + ", Name: " + entry.getValue());
        }

        
        System.out.println("Student with Roll No 102: " + studentMap.get(102));

       
        studentMap.remove(103);
        System.out.println("After removing Roll No 103:");
        System.out.println(studentMap);

        if (studentMap.containsKey(101)) {
            System.out.println("Roll No 101 exists in the record.");
        }

        
        if (studentMap.containsValue("Aditi")) {
            System.out.println("Student Aditi exists.");
        } else {
            System.out.println("Student Aditi does not exist.");
        }
    }
}
