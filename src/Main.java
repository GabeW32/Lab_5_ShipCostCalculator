import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        {
            Scanner in = new Scanner(System.in);
            double itemPrice = 0.0;
            final double SHIP_RATE = 0.02;
            double shippingCost = 0.0;
            double totalCost = 0.0;
            String trash = "";

            System.out.print("Enter the item price: ");
            if (in.hasNextDouble()) {

                itemPrice = in.nextDouble();
                in.nextLine();  // Clear newline from the buffer

                if (itemPrice >= 100)
            {
                int shipCost = 0;
                totalCost = itemPrice;
            }
            else
            {
                shippingCost = itemPrice * SHIP_RATE;
                totalCost = itemPrice + shippingCost;
            }
            System.out.printf("Item price: $%.2f\n", itemPrice);
            System.out.printf("Shipping cost: $%.2f\n", shippingCost);
            System.out.printf("Total cost: $%.2f\n", totalCost);
        }
        else
        {
            trash = in.nextLine();
            System.out.println("You entered an invalid price: " + trash);
            System system = null;
            system.out.println("Exiting... Run the program again");
            System.exit(0);
        }


        in.close();
    }
}
}

