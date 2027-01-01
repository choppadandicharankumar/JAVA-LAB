
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class Memory{
    public static void main(String[] args) {

        Student s1 = new Student(101, "Ram");
        Student s2 = new Student(102, "Sam");
        Student s3 = new Student(103, "Raj");

        s1.display();
        s2.display();
        s3.display();
    }
}
 