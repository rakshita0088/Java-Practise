/* List down 10 Java keywords and write a program using at least 5 of them. 

        abstract, boolean, class, double, final, float, int, new, long, static, this */


class Student{
    String name;
    int roll_no;
    double marks;

    Student(String name, int roll_no, double marks){
        this.name=name;
        this.roll_no=roll_no;
        this.marks=marks;
    }
    void display(){
        System.out.println("Display Student info");
    }
}
public class Keyword {
    public static void main(String[] args) {
        Student s = new Student("Rak", 21, 87.5);
        s.display();
        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.roll_no); 
        System.out.println("Marks: " + s.marks);
    }
}
    

