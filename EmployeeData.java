import java.util.Scanner;

class Employee {
    private String name;
    private String id;
    private double basicSalary;
    private double allowance;
    private double bonus;
    private String role;
    private String skill;

    Employee(String name, String id, double basicSalary,
             double allowance, double bonus,
             String role, String skill) {

        this.name = name;
        this.id = id;
        this.basicSalary = basicSalary;
        this.allowance = allowance;
        this.bonus = bonus;
        this.role = role;
        this.skill = skill;
    }

    double calculateSalary() {
        return basicSalary + allowance + bonus;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Role: " + role);
        System.out.println("Basic Salary: " + basicSalary);

        if (role.equals("Java Developer")) {
            System.out.println("Technical Allowance: " + allowance);
            System.out.println("Skill Level: " + skill);
            System.out.println("Java Bonus: " + bonus);
        }
        else if (role.equals("Python Developer")) {
            System.out.println("Technical Allowance: " + allowance);
            System.out.println("Skill Level: " + skill);
            System.out.println("Python Bonus: " + bonus);
        }
        else if (role.equals("Developer")) {
            System.out.println("Technical Allowance: " + allowance);
        }
        else if (role.equals("Manager")) {
            System.out.println("Management Allowance: " + allowance);
        }

        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class EmployeeDate{
    public static void main(String[] args) {

        Employee e1 = new Employee(
            "Saran", "EMP101", 30000,
            5000, 3000, "Java Developer", "Advanced"
        );

        Employee e2 = new Employee(
            "Arun", "EMP102", 40000,
            10000, 0, "Manager", ""
        );

        e1.display();

        System.out.println();

        e2.display();
    }
}