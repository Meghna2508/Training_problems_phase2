class Employee {
    String employeeName;
    double basicSalary;

    void displayEmployee() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonus;

    void displaySalary() {
        double totalSalary = basicSalary + bonus;

        displayEmployee();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + totalSalary);
    }
}

public class Prog6 {
    public static void main(String[] args) {

        Manager m = new Manager();

        m.employeeName = "Meghna";
        m.basicSalary = 30000;
        m.bonus = 5000;

        m.displaySalary();
    }
}