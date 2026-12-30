
import java.util.Scanner;
class Payment {
    double processPayment(double amount) {
        return amount;
    }
}
class UPIPayment extends Payment {
    double processPayment(double amount) {
        return amount * 0.01;
    }
}
class CardPayment extends Payment {
    double processPayment(double amount) {
        return amount * 0.02;
    }
}
public class Onlinepayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine();
        double amount = sc.nextDouble();
        Payment p;
        if (type.equalsIgnoreCase("UPI")) {
            p = new UPIPayment();
        } else {
            p = new CardPayment();
        }
        double charge = p.processPayment(amount);
        System.out.println("Payment Method: " + type);
        System.out.println("Transaction Amount: " + amount);
        System.out.println("Additional Charge: " + charge);
        System.out.println("Final Amount: " + (amount + charge));
    }
}
