import java.util.Scanner;
class Food {
    private String foodName;
    private double price;
    private int quantity;
    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getFoodName() {
        return foodName;
    }
    public double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }
    public double calculateTotal() {
        return price * quantity;
    }
}
public class FoodDeliveryApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Food food = new Food();
        
        int choice;

        System.out.println("===== FOOD DELIVERY APP =====");
        System.out.println("1. Pizza - Rs.200");
        System.out.println("2. Burger - Rs.100");
        System.out.println("3. Biryani - Rs.150");
        System.out.println("4. Fried Rice - Rs.120");
        System.out.println("5. Dosa - Rs.50");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                food.setFoodName("Pizza");
                food.setPrice(200);
                break;
            case 2:
                food.setFoodName("Burger");
                food.setPrice(100);
                break;
            case 3:
                food.setFoodName("Biryani");
                food.setPrice(150);
                break;
            case 4:
                food.setFoodName("Fried Rice");
                food.setPrice(120);
                break;
            case 5:
                food.setFoodName("Dosa");
                food.setPrice(50);
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        food.setQuantity(quantity);
        System.out.println("\n===== ORDER DETAILS =====");
        System.out.println("Food Name: " + food.getFoodName());
        System.out.println("Price: Rs." + food.getPrice());
        System.out.println("Quantity: " + food.getQuantity());
        System.out.println("Total Bill: Rs."+ food.calculateTotal());
        System.out.println("Order Placed Successfully!");
        sc.close();
    }
}


    

