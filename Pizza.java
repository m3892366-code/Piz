public class Pizza {

    private int price = 0;

    public Pizza(boolean veg) {

        if (veg) {
            price = 300;
        } else {
            price = 400;
        }
    }

    public void addExtraCheese() {

        price += 100;

        System.out.println(
                "Extra Cheese Added");
    }

    public void addExtraToppings() {

        price += 150;

        System.out.println(
                "Extra Toppings Added");
    }

    public int getPrice() {

        return price;
    }

    public void showBill() {

        System.out.println(
                "\n----- BILL -----");

        System.out.println(
                "Total = Rs."
                        + price);

        int points =
                price / 100;
        System.out.println(
                "Points Earned = "
                        + points);
    }
}