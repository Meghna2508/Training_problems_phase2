class Person {
    void displayPerson() {
        System.out.println("Person details");
    }
}
class Employee extends Person {
    void displayEmployee() {
        System.out.println("Employee details");
    }
}
class Manager extends Employee {
    void displayManager() {
        System.out.println("Manager details");
    }
}
public class Prog4{
    public static void main(String[] args) {
        Manager m = new Manager();
        m.displayPerson();
        m.displayEmployee();
        m.displayManager();
    }
}
