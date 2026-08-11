class Person {
    String name;
    int age;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNo;

    void displayStudent() {

        super.display();

        System.out.println("Roll No: " + rollNo);
    }
}

public class Prog8{
    public static void main(String[] args) {

        Student s = new Student();

        s.name = "Meghna";
        s.age = 20;
        s.rollNo = 101;

        s.displayStudent();
    }
}
