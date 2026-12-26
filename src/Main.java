public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant(
                "Pastalab",
                "Astana, Kazakhstan"
        );
        System.out.println("Restaurant name:" + restaurant.getName());
        System.out.println("Restaurant address:" + restaurant.getAddress());

        MenuItem pasta = new FoodItem(
                "Pasta",
                3500,
                "Italian",
                true,
                true

        );
        System.out.println("\n--- toString Test ---");
        System.out.println(pasta);
        MenuItem pizza = new FoodItem(
                "Pizza",
                4000,
                "Italian",
                true,
                false
        );
        FoodItem salad = new FoodItem(
                "Salad",
                2200,
                "Healthy",
                true,
                true
        );
        DrinkItem cola = new DrinkItem(
                "Cola",
                700,
                "Drinks",
                true,
                500
        );
        DrinkItem colaCopy = new DrinkItem(
                "Cola",
                700,
                "Drinks",
                true,
                500
        );
        DrinkItem differentCola = new DrinkItem(
                "Cola",
                700,
                "Drinks",
                true,
                1000
        );
        System.out.println("\n--- Different Drinks Test ---");
        System.out.println(cola.equals(differentCola));
        FoodItem saladCopy = new FoodItem(
                "Salad",
                2200,
                "Healthy",
                true,
                true
        );
        FoodItem differentSalad = new FoodItem(
                "Salad",
                2200,
                "Healthy",
                true,
                false
        );
        System.out.println("\n--- Food Equality Test ---");
        System.out.println(salad.equals(saladCopy));
        System.out.println(salad.equals(differentSalad));
        System.out.println(salad.hashCode()== saladCopy.hashCode());
        Order order1 = new Order(101, "New");
        order1.addItem(pasta);
        order1.addItem(pizza);
        restaurant.addOrder(order1);
        restaurant.addMenuItem(pasta);
        restaurant.addMenuItem(pizza);
        restaurant.addMenuItem(salad);
        restaurant.addMenuItem(cola);
        System.out.println("\n--- Searching Menu ---");
        MenuItem foundItem = restaurant.searchMenuItem("Pasta");
        if (foundItem != null) {
            System.out.println("Item found:");
            foundItem.displayInfo();
        } else {
            System.out.println("Item not found");
        }
        System.out.println("\n--- Filtering Menu ---");
        for (MenuItem item : restaurant.filterMenuByCategory("Italian")) {
            item.displayInfo();
        }
        System.out.println("\n--- Sorting Menu by Price");
        for (MenuItem item : restaurant.sortMenuByPrice()) {
            item.displayInfo();
        }
        System.out.println("\n--- Restaurant Information");
        restaurant.displayInfo();
        System.out.println("\n--- Comparing Menu Items ---");
        if (pasta.getPrice() > pizza.getPrice()) {
            System.out.println("Pasta is more expensive than Pizza");
        } else if (pasta.getPrice() < pizza.getPrice()) {
            System.out.println("Pizza is more expensive than Pasta");
        } else {
            System.out.println("Both items have the same price");
        }
        System.out.println("\n--- Equals Test ---");
        System.out.println(cola.equals(colaCopy));
        System.out.println(cola.hashCode()==colaCopy.hashCode());
    }
}
