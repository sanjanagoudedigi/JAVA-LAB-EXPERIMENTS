
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }
}

public class MemoryDemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Ravi");
        Student s2 = new Student(102, "Sagar");
        Student s3 = new Student(103, "Kiran");

        System.out.println("STUDENT DETAILS");
        System.out.println("--------------------");

        s1.display();
        System.out.println("--------------------");

        s2.display();
        System.out.println("--------------------");

        s3.display();
        System.out.println("--------------------");
    }
}
