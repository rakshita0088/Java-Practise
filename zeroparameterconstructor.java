class Student{
    String name;
    int age;

    Student(){
        name="Rak";
        age=21;
    }
}
public class zeroparameterconstructor{
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("Name is " + s.name);
        System.out.println("Age is " + s.age);
    }
}