import java.util.Scanner;

class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;
    private String pin;

    BankAccount(String name, String accountNumber,
                double balance, String pin) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    String getName() {
        return name;
    }

    double getBalance() {
        return balance;
    }

    boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    void transfer(BankAccount receiver, String enteredPin,
                  double amount) {

        if (!checkPin(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
        }
        else if (amount <= 0) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid Amount");
        }
        else if (balance < amount) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Insufficient Balance");
        }
        else {
            balance = balance - amount;
            receiver.balance = receiver.balance + amount;

            System.out.println("UPI Transaction Successful");
            System.out.println();
            System.out.println("Sender: " + name);
            System.out.println("Receiver: " + receiver.name);
            System.out.println("Transferred Amount: " + amount);
            System.out.println("Sender Balance: " + balance);
            System.out.println("Receiver Balance: " + receiver.balance);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name1 = sc.nextLine();
        String acc1 = sc.nextLine();
        double balance1 = sc.nextDouble();
        sc.nextLine();
        String pin1 = sc.nextLine();

        String name2 = sc.nextLine();
        String acc2 = sc.nextLine();
        double balance2 = sc.nextDouble();
        sc.nextLine();
        String pin2 = sc.nextLine();

        String enteredPin = sc.nextLine();
        double amount = sc.nextDouble();

        BankAccount b1 = new BankAccount(name1, acc1, balance1, pin1);
        BankAccount b2 = new BankAccount(name2, acc2, balance2, pin2);

        b1.transfer(b2, enteredPin, amount);
    }
}