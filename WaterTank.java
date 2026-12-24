import java.util.Scanner;
class WaterTank {
    static int refill(int water, int amount) {
        water = water + amount;
        if (water > 100) {
            water = 100;
        }
        return water;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int water = sc.nextInt();
        int days = sc.nextInt();
        int consume = sc.nextInt();
        int limit = sc.nextInt();
        int amount = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= days; i++) {
            water = water - consume;
            if (water <= limit) {
                water = refill(water, amount);
                count++;
            }
        }
        System.out.println(water);
        System.out.println(count);
        sc.close();
    }
}
