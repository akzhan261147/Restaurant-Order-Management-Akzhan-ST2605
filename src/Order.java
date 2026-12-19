import java.util.ArrayList;

public class Order {

    private int orderId;
    private ArrayList<MenuItem> items;
    private String status;

    public Order(int orderId, String status) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
        this.status = status;
    }
    public void addItem(MenuItem item) {
        items.add(item);
    }
    public double calculateTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
    public int getOrderId() {
        return orderId;
    }
    public ArrayList<MenuItem> getItems() {
        return items;
    }
    public String getStatus() {
        return status;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setItems(ArrayList<MenuItem> items) {
        this.items = new ArrayList<>(items);
    }
    public void displayInfo() {
        System.out.println("Order ID:"+orderId);
        System.out.println("Status:"+status);
        System.out.println("Items:");
        for (MenuItem item : items) {
            item.displayInfo();
        }
        System.out.println("Total:"+calculateTotal());
    }
}
