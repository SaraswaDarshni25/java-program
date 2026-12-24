import java.util.Scanner;
class SmartMeter {
    static double calculateFare(int age, int distance, int peak) {
        double fare = distance * 10;
        if (age < 12) {
            fare = fare * 0.5;
        }
        else if (age >= 60) {
            fare = fare * 0.7;
        }
        if (peak == 1) {
            fare = fare * 1.1;
        }
        return fare;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        double total = 0;
        for (int i = 1; i <= n; i++) {
            int age = sc.nextInt();
            int distance = sc.nextInt();
            int peak = sc.nextInt();
            if (age < 12 || age >= 60) {
                count++;
            }
            total += calculateFare(age, distance, peak);
        }
        System.out.printf("%.2f%n", total);
        System.out.println(count);
        sc.close();
    }
}
