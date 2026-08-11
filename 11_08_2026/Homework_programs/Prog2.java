class Person {
    String name;
    int age;
    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
class Employee extends Person {
    int employeeId;
    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
    }
}
public class Prog2 {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.name = "Meghna";
        e.age = 20;
        e.employeeId = 101;
        e.displayPerson();
        e.displayEmployee();
    }
}
