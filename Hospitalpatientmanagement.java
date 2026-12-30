
import java.util.*;
class Patient {
    private int id;
    private String name;
    private int age;
    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    int getId() {
        return id;
    }
    int getAge() {
        return age;
    }
    void setAge(int age) {
        this.age = age;
    }
    void display() {
        System.out.println(id + " " + name + " " + age);
    }
}
public class Hospitalpatientmanagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Patient> patients = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            int age = sc.nextInt();
            patients.add(new Patient(id, name, age));
        }
        int search = sc.nextInt();
        int update = sc.nextInt();
        int newAge = sc.nextInt();
        int delete = sc.nextInt();
        boolean found = false;
        for (Patient p : patients) {
            if (p.getId() == search) {
                System.out.print("Patient Found: ");
                p.display();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Patient Not Found: " + search);
        }
        for (Patient p : patients) {
            if (p.getId() == update) {
                p.setAge(newAge);
                System.out.println("Patient Age Updated Successfully");
                break;
            }
        }
        Iterator<Patient> it = patients.iterator();
        while (it.hasNext()) {
            Patient p = it.next();
            if (p.getId() == delete) {
                it.remove();
                System.out.println("Patient Removed Successfully");
                break;
            }
        }
        System.out.println("Final Patient List:");
        for (Patient p : patients) {
            p.display();
        }
    }
}
