import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc =
                new Scanner(System.in);

        int total = 0;

        System.out.println(
                "Welcome to Pizza Shop");

        System.out.println(
                "Enter Your Name:");

        String name =
                sc.next();

        int orderId =
                (int)
                (Math.random()
                        * 1000);

        System.out.println(
                "Order ID : PZ"
                        + orderId);

        System.out.println(
                "How many pizzas?");

        int qty =
                sc.nextInt();

        for (int i = 1;
             i <= qty;
             i++) {

            System.out.println(
                    "\nPizza "
                            + i);

            System.out.println(
                    "Veg / Nonveg");

            String type =
                    sc.next();

            Pizza pizza =
                    new Pizza(
                            type.equalsIgnoreCase(
                                    "veg"));

            System.out.println(
                    "Add Cheese?");

            if (sc.next()
                    .equalsIgnoreCase(
                            "yes")) {

                pizza.addExtraCheese();
            }

            System.out.println(
                    "Add Toppings?");

            if (sc.next()
                    .equalsIgnoreCase(
                            "yes")) {

                pizza.addExtraToppings();
            }

            total +=
                    pizza.getPrice();
        }

        System.out.println(
                "\nPayment Method");

        System.out.println(
                "1 Cash");

        System.out.println(
                "2 UPI");

        System.out.println(
                "3 Card");

        int pay =
                sc.nextInt();

        String method =
                "";

        if (pay == 1)
            method = "Cash";

        else if (pay == 2)
            method = "UPI";

        else
            method = "Card";

        int mins =
                20 +
                (int)
                (Math.random()
                        * 20);

        System.out.println(
                "\nCustomer : "
                        + name);

        System.out.println(
                "Payment : "
                        + method);

        System.out.println(
                "Delivery Time : "
                        + mins
                        + " mins");

        System.out.println(
                "Total Bill = Rs."
                        + total);

        System.out.println(
                "Points Earned = "
                        + total / 100);

        System.out.println(
                "\nThank You!");

        sc.close();
    }
}