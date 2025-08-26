class Student{
    private String name;
    private  int roll_no;
    public void setName(String n){
        name = "Rak";
    }
    public String getName(){
        return name;
    }
    public void setRollNo(int r){
        roll_no = 80;
    }
    public int getRollNo(){
        return roll_no;
    }
}
public class Encapsulationn{
    public static void main(String[] args){
        Student s = new Student();
        s.setName("Rak");
        s.setRollNo(80);
        String s1 = s.getName();
        int s2 = s.getRollNo();
        System.out.println("Name: " + s.getName());
        System.out.println("Roll No: " + s.getRollNo());
    }
}