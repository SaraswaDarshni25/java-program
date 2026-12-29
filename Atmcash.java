
import java.util.Scanner;
public class Atmcash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = sc.nextInt();
        int withdraw = sc.nextInt();
        if (withdraw <= 0) {
            System.out.println("Invalid Amount");
        } else if (withdraw % 100 != 0) {
            System.out.println("Amount Must Be Divisible By 100");
        } else if (withdraw > balance) {
            System.out.println("Insufficient Balance");
        } else {
            balance = balance - withdraw;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
    }
}
