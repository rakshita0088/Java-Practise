class Student{
    private String name;
    int roll_no;
    public void setData(String n){
        name = "Rak";
    }
    public String getData(){
        return name;
    }
}
public class Encapsulation{
    public static void main(String[] args){
        Student s = new Student();
        s.roll_no = 80;
        s.setData("Rak");
        System.out.println("Roll No: " + s.roll_no);
        System.out.println("Name: " + s.getData());
        String s1 = s.getData();
        System.out.println("Name: " + s1);
    }
}