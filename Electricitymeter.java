
import java.util.Scanner;

public class Electricitymeter {
    static boolean isArmstrong(int number) {
        int original = number;
        int temp = number;
        int digits = 0;
        int sum = 0;
        do {
            digits++;
            temp /= 10;
        } while (temp != 0);
        temp = number;
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int)Math.pow(digit, digits);
            temp /= 10;
        }
        return sum == original;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is Not an Armstrong Number");
        }
    }
}
