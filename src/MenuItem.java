public class MenuItem {
    private String name;
    private double price;
    private String category;
    private boolean available;

    public MenuItem(String name, double price,
                    String category, boolean available) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.available = available;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    public void displayInfo() {
        System.out.println("Name:" + name);
        System.out.println("Price:" + price);
        System.out.println("Category:" + category);
        System.out.println("Available:" + available);
    }
}



