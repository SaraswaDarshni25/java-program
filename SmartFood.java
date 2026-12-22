class Subscription {
    String name;
    int days;
    double amount;
    Subscription(String name) {
        this.name = name;
        days = 7;
        amount = 7 * 100;
    }
    Subscription(String name, int days) {
        this.name = name;
        this.days = days;
        amount = days * 90;
    }
    Subscription(String name, int days, String plan) {
        this.name = name;
        this.days = days;
        if (plan.equalsIgnoreCase("Basic")) {
            amount = days * 80;
        } else {
            amount = days * 120;
        }
    }
    void calculate() {
        if (days > 15) {
            amount = amount - (amount * 10 / 100);
        }
    }
    void display() {
        calculate();
        System.out.println(name + ": " + (int)amount);
    }
}
public class SmartFood {
    public static void main(String[] args) {
        Subscription s1 = new Subscription("Arun");
        Subscription s2 = new Subscription("Meera", 10);
        Subscription s3 = new Subscription("Ravi", 20, "Premium");
        s1.display();
        s2.display();
        s3.display();
        Subscription max = s1;
        if (s2.amount > max.amount) {
            max = s2;
        }
        if (s3.amount > max.amount) {
            max = s3;
        }
        System.out.println("Highest Payer: " + max.name);
    }
}