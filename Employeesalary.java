
import java.util.Scanner;
class Employee {
    int id;
    String name;
    double salary;
    double bonus;
    void acceptDetails(int id, String name, double salary, double bonus) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.bonus = bonus;
    }
    double calculateSalary() {
        return salary + bonus;
    }
    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + (int)salary);
        System.out.println("Bonus: " + (int)bonus);
        System.out.println("Total Salary: " + (int)calculateSalary());
    }
}
public class Employeesalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee e = new Employee();
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();
        e.acceptDetails(id, name, salary, bonus);
        e.display();
    }
}
