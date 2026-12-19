public class Main {
    public static void main(String[] args) {
        Restaurant restaurant = new Restaurant(
                "Pastalab",
                "Astana, Kazakhstan"
        );
        System.out.println("Restaurant name:"+restaurant.getName());
        System.out.println("Restaurant address:"+restaurant.getAddress());

        MenuItem pasta = new MenuItem(
                "Pasta",
                3500,
                "Italian",
                true
        );
        MenuItem pizza = new MenuItem(
                "Pizza",
                4000,
                "Italian",
                true
        );
        Order order1 = new Order(101, "New");
        order1.addItem(pasta);
        order1.addItem(pizza);
        restaurant.addOrder(order1);
        restaurant.addMenuItem(pasta);
        restaurant.addMenuItem(pizza);
        System.out.println("\n--- Restaurant Information");
        restaurant.displayInfo();
        System.out.println("\n--- Comparing Menu Items ---");
        if (pasta.getPrice() > pizza.getPrice()) {
            System.out.println("Pasta is more expensive than Pizza");
        } else if (pasta.getPrice() < pizza.getPrice()){
            System.out.println("Pizza is more expensive than Pasta");
        } else {
            System.out.println("Both items have the same price");
        }
    }
}
