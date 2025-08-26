class Student{
    static String name;
    static int roll_no;
    double marks;

    Student(String name, int roll_no, double marks){
        this.name=name;
        this.roll_no=roll_no;
        this.marks=marks;
    }

    static void display(){
        System.out.println("Display info of Student");
    }
}

class Static{
    public static void main(String[] args) {
        Student s = new Student("Rakshita", 80, 89.7);
        s.display();
        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.roll_no);
        System.out.println("Marks: " + s.marks);

    }
}