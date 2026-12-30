
import java.util.*;
public class Groceryshopping {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> prices = new ArrayList<>();
        int total = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int price = sc.nextInt();
            prices.add(price);
            total += price;
            if (price > max) {
                max = price;
            }
            if (price < min) {
                min = price;
            }
        }
        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + max);
        System.out.println("Lowest Price: " + min);
    }
}
