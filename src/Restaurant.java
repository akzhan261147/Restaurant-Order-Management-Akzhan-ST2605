import java.util.ArrayList;

public class Restaurant {
    private String name;
    private String address;
    private ArrayList<MenuItem> menu;
    private ArrayList<Order> orders;
    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
        this.menu = new ArrayList<>();
        this.orders = new ArrayList<>();
    }
    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }
    public void addOrder(Order order) {
        orders.add(order);
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }
    public ArrayList<MenuItem> getMenu() {
        return menu;
    }
    public ArrayList<Order> getOrders() {
        return orders;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public void setMenu(ArrayList<MenuItem> menu) {
        this.menu = new ArrayList<>(menu);
    }
    public void setOrders(ArrayList<Order> orders) {
        this.orders = new ArrayList<>(orders);
    }
    public void displayInfo() {
        System.out.println("Restaurant:"+name);
        System.out.println("Address:"+address);
        System.out.println("Menu:");
        for(MenuItem item : menu) {
            item.displayInfo();
        }
        System.out.println("Orders:");
        for (Order order : orders) {
            order.displayInfo();
        }
    }
}
